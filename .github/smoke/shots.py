"""Opens the debug app on an emulator, moves it with the virtual sensors and takes a picture of every screen."""
import glob, os, re, subprocess, sys, time
apk, out = glob.glob(sys.argv[1] + "/*.apk")[0], sys.argv[2]
os.makedirs(out, exist_ok=True)
def adb(*a): return subprocess.run(["adb", *a], capture_output=True, encoding="utf-8", errors="replace").stdout
APP = [m for m in (re.search(r"package: name='([^']+)'", subprocess.run("$(ls -d $ANDROID_HOME/build-tools/* | tail -1)/aapt dump badging " + apk, shell=True, capture_output=True, text=True).stdout),) if m][0][1]
def shot(name): open(f"{out}/{name}.png", "wb").write(subprocess.run(["adb", "exec-out", "screencap", "-p"], capture_output=True).stdout)
def nodes():
    adb("shell", "uiautomator", "dump", "/sdcard/ui.xml")
    return re.findall(r"<node [^>]*>", adb("shell", "cat", "/sdcard/ui.xml"))
def tap(text, last=False):
    for _ in range(6):
        hit = [n for n in nodes() if text in (re.search(r' text="([^"]*)"', n)[1] + "|" + re.search(r'content-desc="([^"]*)"', n)[1])]
        if hit:
            x1, y1, x2, y2 = map(int, re.search(r'bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', hit[-1 if last else 0]).groups())
            adb("shell", "input", "tap", str((x1 + x2) // 2), str((y1 + y2) // 2)); time.sleep(2)
            return True
        time.sleep(1)
    print("not found:", text, flush=True)
    return False
def move(*g):
    for v in g: adb("emu", "sensor", "set", "acceleration", f"{v}:9.8:0.8"); time.sleep(.05)
adb("install", "-r", "-g", apk)
adb("shell", "cmd", "locale", "set-app-locales", APP, "--locales", "uk")
adb("shell", "monkey", "-p", APP, "-c", "android.intent.category.LAUNCHER", "1"); time.sleep(12)
shot("1-first")
tap("Language") and tap("Українська"); time.sleep(3)
tap("Почати"); shot("2-paused")
tap("Жести на паузі", True); time.sleep(2); shot("3-permission")
tap("Увімкнути"); time.sleep(4); move(3, 0, 6, -4, 0, 2, 0); time.sleep(1); shot("4-running")
move(26, 0, -28, 0, 27, 0); shot("5-shaken"); time.sleep(2); shot("6-after")
tap("Додати жест"); shot("7-add")
tap("Рубальний"); shot("8-editor")
adb("shell", "input", "swipe", "500", "1800", "500", "500", "300"); time.sleep(1); shot("9-editor2")
adb("shell", "input", "keyevent", "4"); time.sleep(2); shot("10-list")
tap("Налаштування", True); shot("11-settings")
adb("shell", "input", "swipe", "500", "1900", "500", "300", "300"); adb("shell", "input", "swipe", "500", "1900", "500", "300", "300"); time.sleep(1)
tap("Перевірити оновлення"); time.sleep(5); shot("11b-updates")
adb("shell", "input", "swipe", "500", "300", "500", "1900", "300"); adb("shell", "input", "swipe", "500", "300", "500", "1900", "300"); time.sleep(1)
tap("Світла"); shot("12-light-settings")
tap("Головна", True); shot("13-light")
log = adb("logcat", "-d", "-b", "crash")
open(out + "/crash.txt", "w").write(log)
sys.exit(1 if APP in log else 0)

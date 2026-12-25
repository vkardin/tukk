<!-- header:start -->
<p align="center"><img src=".github/assets/banner-uk.png" alt="Tukk: Струснув телефон, засвітився ліхтарик" width="100%"></p>

<p align="center">
<a href="https://github.com/vkardin/tukk/releases/latest"><img src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/button-tukk-download-uk.svg" height="46" alt="Завантажити"></a>
<a href="https://vkardin.github.io/tukk/uk/"><img src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/button-tukk-site-uk.svg" height="46" alt="Сайт"></a>
</p>

<p align="center">Android 8 і новіші · безкоштовно · MIT<br>
<a href="README.md">English</a> · <a href="README.ru.md">Русский</a> · <b>Українська</b></p>
<!-- header:end -->

**Tukk** перетворює жести телефона на щоденні дії: струсніть телефон, і засвітиться ліхтарик, покладіть екраном донизу, і він замовкне, постукайте по кришці, і музика стане на паузу. Без акаунтів і збору даних.

## Встановлення

Завантажте APK з [останнього релізу](https://github.com/vkardin/tukk/releases/latest) і відкрийте його на телефоні. Першого разу Android попросить дозволити встановлення з браузера чи файлового менеджера. Публікація в Google Play запланована. Далі застосунок оновлюється сам, коли закритий: Android один раз попросить дозвіл.

Якщо Play Захист блокує встановлення, натисніть **OK** і дозвольте його для цього застосунку або призупиніть перевірку на час встановлення. Якщо перемикач спеціального доступу сірий («Доступ заборонено»), відкрийте **Налаштування → Застосунки → Tukk → ⋮ → Дозволити обмежені налаштування** й увімкніть його знову. Так Android робить з усіма застосунками, встановленими з файлу.

Після першого запуску відкрийте **Налаштування → Робота у фоні** й виконайте кроки для свого телефона, інакше деякі прошивки зупиняють жести у фоні.

## Чим добрий Tukk

- **Миттєвий.** Жести розпізнаються на самому телефоні, дія спрацьовує одразу.
- **Береже батарею.** Увімкнені лише датчики, потрібні вашим жестам, а з вимкненим екраном вони читаються пачками.
- **Без випадкових спрацьовувань.** Розуміє, що телефон у кишені, витримує паузу між жестами, може мовчати під час дзвінка й заряджання. Кожен жест можна перевірити наживо.
- **Приватний.** Немає акаунтів та аналітики, налаштування лишаються на телефоні. Інтернет потрібен лише для пошуку нової версії на GitHub, нічого не надсилається.

## Жести

| Жест | Як |
| --- | --- |
| Струшування | Двічі різко струсніть телефон |
| Рубальний жест | Два швидкі рубальні рухи, як на Motorola |
| Постукування | Два або три удари по кришці, з калібруванням під ваш телефон і чохол |
| Екраном донизу | Переверніть телефон на екран |
| Кнопки гучності | Натисніть кнопку двічі або вгору й униз (потрібен спеціальний доступ, за бажанням) |

## Дії

Ліхтарик із регулюванням яскравості, сигнал SOS, режим без звуку й вібрація (повторіть жест, щоб повернути назад), увімкнення звуку, пауза та відтворення, наступний і попередній трек, будь-який застосунок, камера, диктофон і знімок екрана.

У кожного жесту своя дія, чутливість, пауза й умови: з увімкненим чи вимкненим екраном, не спрацьовувати в кишені, пауза під час дзвінка чи заряджання, вібрація трьох рівнів.

## Ще

- Плитка в шторці та сповіщення з кнопками «Пауза» й «Налаштування».
- Запускається знову після перезавантаження та оновлення.
- Підказки для роботи у фоні на Xiaomi, Samsung, Huawei, OnePlus та інших телефонах.
- Темна, світла й системна тема, кольори шпалер на Android 12 і новіших.
- Українською, англійською та російською.

## Дозволи

| Дозвіл | Навіщо |
| --- | --- |
| Сповіщення | Показати, що жести активні, з кнопками «Пауза» й «Налаштування» |
| Доступ до режиму «Не турбувати» | Лише для дій із режимом без звуку, вібрацією та звуком |
| Спеціальний доступ (за бажанням) | Жести кнопками гучності, знімки екрана й прямий запуск застосунків; вмісту екрана Tukk не читає |

## Збирання

Потрібні JDK 21 та Android SDK (API 37).

```sh
git clone https://github.com/vkardin/tukk
cd tukk
./gradlew test :app:assembleDebug
```

APK з’явиться в `app/build/outputs/apk/debug`, версія є в імені файлу.

### Будова проєкту

| Модуль | Що всередині |
| --- | --- |
| `app` | Activity, навігація та значки |
| `core:model` | Моделі жестів, дій і налаштувань на чистому Kotlin |
| `core:data` | Сховище на DataStore з перенесенням зі старих версій |
| `core:ui` | Тема, спільні компоненти й рядки трьома мовами |
| `detection` | Розпізнавання жестів на чистому Kotlin, перевірене на записах датчиків |
| `actions` | Ліхтарик, SOS, звук, музика, запуск застосунків і знімок екрана |
| `service` | Фонова служба, служба спеціального доступу, плитка в шторці |
| `feature:*` | Головний екран, редактор жесту та налаштування |

Новий жест реалізує `GestureDetector`, нова дія реалізує `Action` і під’єднується через `@ActionKey`. Саму службу змінювати не треба.

### Записи датчиків

Налагоджувальна збірка вміє записувати сирі дані датчиків для тестів: утримуйте вогник на головному екрані, потім натисніть кнопку запису в налаштуваннях. Записи зберігаються як `motion.csv` (акселерометр) і `rotation.csv` (гіроскоп) з колонками `timestampNs,x,y,z`. Додайте їх у `detection/src/test/resources/recordings`, і справжній жест стане тестом.

## Долучитися

Повідомлення про помилки та ідеї пишіть в [Issues](https://github.com/vkardin/tukk/issues). Як зібрати, перевірити й надіслати виправлення, описано в [CONTRIBUTING.md](CONTRIBUTING.md).

## Зворотний зв’язок і підтримка

- Помилки та ідеї: [GitHub Issues](https://github.com/vkardin/tukk/issues)
- Програма безкоштовна. Якщо вона вам допомагає, її можна підтримати на [Ko-fi](https://ko-fi.com/vkardin) або [Donatello](https://donatello.to/vkardin). Зірка тут теж допомагає.

## Ліцензія

[MIT](LICENSE) © vkardin

У Tukk вбудовано шрифти [Geologica](https://github.com/googlefonts/geologica) та [Onest](https://github.com/simpals/onest) за ліцензією SIL Open Font License.

<!-- project-family:start -->
## Інші програми

<p><a href="https://vkardin.github.io/video-glow/uk/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-video-glow-uk.svg" alt="Video Glow: М’яке світло навколо відео в колір кадру"></a><a href="https://vkardin.github.io/leveler/uk/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-leveler-uk.svg" alt="Leveler: Діалоги чути, вибухи не глушать"></a><a href="https://vkardin.github.io/snapt/uk/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-snapt-uk.svg" alt="Snapt: Скриншот однією клавішею, стрілки одразу поверх"></a><a href="https://vkardin.github.io/video-drift/uk/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-video-drift-uk.svg" alt="Video Drift: Відео у віконці поверх усього іншого"></a><a href="https://vkardin.github.io/koly/uk/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-koly-uk.svg" alt="Коли Є: Коли вимкнуть і коли ввімкнуть світло"></a><a href="https://vkardin.github.io/porih/uk/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-porih-uk.svg" alt="Поріг: Маршрут кур’єра до самих дверей, з кодом домофона"></a><a href="https://vkardin.github.io/blackoutmode/uk/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-blackoutmode-uk.svg" alt="BlackoutMode: Ноутбук доживає до кінця відключення"></a><a href="https://vkardin.github.io/klokko/uk/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-klokko-uk.svg" alt="Klokko: Спокійний годинник, поки телефон заряджається"></a><a href="https://vkardin.github.io/uni-homebot/uk/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-uni-homebot-uk.svg" alt="UNI: Домашній сервер відповідає в Telegram"></a></p>

<p align="center"><a href="https://vkardin.github.io/uk/">Усі програми</a> · <a href="https://github.com/vkardin">github.com/vkardin</a></p>
<!-- project-family:end -->

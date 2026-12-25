<!-- header:start -->
<p align="center"><img src=".github/assets/banner-ru.png" alt="Tukk: Встряхнул телефон, загорелся фонарик" width="100%"></p>

<p align="center">
<a href="https://github.com/vkardin/tukk/releases/latest"><img src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/button-tukk-download-ru.svg" height="46" alt="Скачать"></a>
<a href="https://vkardin.github.io/tukk/ru/"><img src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/button-tukk-site-ru.svg" height="46" alt="Сайт"></a>
</p>

<p align="center">Android 8 и новее · бесплатно · MIT<br>
<a href="README.md">English</a> · <b>Русский</b> · <a href="README.uk.md">Українська</a></p>
<!-- header:end -->

**Tukk** превращает жесты телефона в повседневные действия: встряхните телефон, и загорится фонарик, положите экраном вниз, и он замолчит, постучите по крышке, и музыка встанет на паузу. Без аккаунтов и сбора данных.

## Установка

Скачайте APK из [последнего релиза](https://github.com/vkardin/tukk/releases/latest) и откройте его на телефоне. В первый раз Android попросит разрешить установку из браузера или файлового менеджера. Публикация в Google Play запланирована. Дальше приложение обновляется само, пока закрыто: Android один раз попросит разрешение.

Если Play Защита блокирует установку, нажмите **ОК** и разрешите её для этого приложения или приостановите проверку на время установки. Если переключатель специального доступа серый («Доступ запрещён»), откройте **Настройки → Приложения → Tukk → ⋮ → Разрешить ограниченные настройки** и включите его снова. Так Android поступает со всеми приложениями, установленными из файла.

После первого запуска откройте **Настройки → Работа в фоне** и выполните шаги для своего телефона, иначе некоторые прошивки останавливают жесты в фоне.

## Чем хорош Tukk

- **Мгновенный.** Жесты распознаются на самом телефоне, действие срабатывает сразу.
- **Бережёт батарею.** Включены только датчики, нужные вашим жестам, а при выключенном экране они читаются пачками.
- **Без случайных срабатываний.** Понимает, что телефон в кармане, выдерживает паузу между жестами, может молчать во время звонка и зарядки. Каждый жест можно проверить вживую.
- **Приватный.** Нет аккаунтов и аналитики, настройки остаются на телефоне. Интернет нужен только для поиска новой версии на GitHub, ничего не отправляется.

## Жесты

| Жест | Как |
| --- | --- |
| Встряхивание | Дважды резко встряхните телефон |
| Рубящий жест | Два быстрых рубящих движения, как на Motorola |
| Постукивание | Два или три удара по крышке, с калибровкой под ваш телефон и чехол |
| Экраном вниз | Переверните телефон на экран |
| Кнопки громкости | Нажмите кнопку дважды или вверх и вниз (нужен специальный доступ, по желанию) |

## Действия

Фонарик с регулировкой яркости, сигнал SOS, беззвучный режим и вибрация (повторите жест, чтобы вернуть обратно), включение звука, пауза и воспроизведение, следующий и предыдущий трек, любое приложение, камера, диктофон и снимок экрана.

У каждого жеста своё действие, чувствительность, пауза и условия: с включённым или выключенным экраном, не срабатывать в кармане, пауза во время звонка или зарядки, вибрация трёх уровней.

## Ещё

- Плитка в шторке и уведомление с кнопками «Пауза» и «Настройки».
- Запускается снова после перезагрузки и обновления.
- Подсказки для работы в фоне на Xiaomi, Samsung, Huawei, OnePlus и других телефонах.
- Тёмная, светлая и системная тема, цвета обоев на Android 12 и новее.
- На русском, украинском и английском.

## Разрешения

| Разрешение | Зачем |
| --- | --- |
| Уведомления | Показать, что жесты активны, с кнопками «Пауза» и «Настройки» |
| Доступ к режиму «Не беспокоить» | Только для действий с беззвучным режимом, вибрацией и звуком |
| Специальный доступ (по желанию) | Жесты кнопками громкости, снимки экрана и прямой запуск приложений; содержимое экрана Tukk не читает |

## Сборка

Нужны JDK 21 и Android SDK (API 37).

```sh
git clone https://github.com/vkardin/tukk
cd tukk
./gradlew test :app:assembleDebug
```

APK появится в `app/build/outputs/apk/debug`, версия есть в имени файла.

### Устройство проекта

| Модуль | Что внутри |
| --- | --- |
| `app` | Activity, навигация и значки |
| `core:model` | Модели жестов, действий и настроек на чистом Kotlin |
| `core:data` | Хранилище на DataStore с переносом из старых версий |
| `core:ui` | Тема, общие компоненты и строки на трёх языках |
| `detection` | Распознавание жестов на чистом Kotlin, проверено на записях датчиков |
| `actions` | Фонарик, SOS, звук, музыка, запуск приложений и снимок экрана |
| `service` | Фоновая служба, служба специального доступа, плитка в шторке |
| `feature:*` | Главный экран, редактор жеста и настройки |

Новый жест реализует `GestureDetector`, новое действие реализует `Action` и подключается через `@ActionKey`. Саму службу менять не нужно.

### Записи датчиков

Отладочная сборка умеет записывать сырые данные датчиков для тестов: удерживайте огонёк на главном экране, затем нажмите кнопку записи в настройках. Записи сохраняются как `motion.csv` (акселерометр) и `rotation.csv` (гироскоп) с колонками `timestampNs,x,y,z`. Добавьте их в `detection/src/test/resources/recordings`, и настоящий жест станет тестом.

## Участие

Сообщения об ошибках и идеи пишите в [Issues](https://github.com/vkardin/tukk/issues). Как собрать, проверить и прислать исправление, описано в [CONTRIBUTING.md](CONTRIBUTING.md).

## Обратная связь и поддержка

- Ошибки и идеи: [GitHub Issues](https://github.com/vkardin/tukk/issues)
- Программа бесплатная. Если она вам помогает, её можно поддержать на [Ko-fi](https://ko-fi.com/vkardin) или [Donatello](https://donatello.to/vkardin). Звезда здесь тоже помогает.

## Лицензия

[MIT](LICENSE) © vkardin

В Tukk встроены шрифты [Geologica](https://github.com/googlefonts/geologica) и [Onest](https://github.com/simpals/onest) по лицензии SIL Open Font License.

<!-- project-family:start -->
## Другие программы

<p><a href="https://vkardin.github.io/video-glow/ru/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-video-glow-ru.svg" alt="Video Glow: Мягкий свет вокруг видео в цвет кадра"></a><a href="https://vkardin.github.io/leveler/ru/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-leveler-ru.svg" alt="Leveler: Диалоги слышно, взрывы не оглушают"></a><a href="https://vkardin.github.io/snapt/ru/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-snapt-ru.svg" alt="Snapt: Скриншот одной клавишей, стрелки сразу поверх"></a><a href="https://vkardin.github.io/video-drift/ru/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-video-drift-ru.svg" alt="Video Drift: Видео в окошке поверх всего остального"></a><a href="https://vkardin.github.io/koly/ru/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-koly-ru.svg" alt="Коли Є: Когда выключат и когда включат свет"></a><a href="https://vkardin.github.io/porih/ru/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-porih-ru.svg" alt="Поріг: Маршрут курьера до самой двери, с кодом домофона"></a><a href="https://vkardin.github.io/blackoutmode/ru/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-blackoutmode-ru.svg" alt="BlackoutMode: Ноутбук доживает до конца отключения"></a><a href="https://vkardin.github.io/klokko/ru/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-klokko-ru.svg" alt="Klokko: Спокойные часы, пока телефон заряжается"></a><a href="https://vkardin.github.io/uni-homebot/ru/"><img align="top" width="33.33%" src="https://raw.githubusercontent.com/vkardin/vkardin/main/assets/readme/tile-uni-homebot-ru.svg" alt="UNI: Домашний сервер отвечает в Telegram"></a></p>

<p align="center"><a href="https://vkardin.github.io/ru/">Все программы</a> · <a href="https://github.com/vkardin">github.com/vkardin</a></p>
<!-- project-family:end -->

# Android Template with Navigation (Java)

## 🌙 Автоматична темна тема

Додаток автоматично слідує за системною темою Android.

```
res/values/colors.xml        ← світла тема (білий фон, сірий текст)
res/values-night/colors.xml  ← темна тема (темний фон, світлий текст)
```

| Колір | Світла | Темна |
|-------|--------|-------|
| background | #FFFFFF | #121212 |
| textPrimary | #555555 | #BBBBBB |
| textActive | #FF0000 | #FF5555 |

**Як працює:** Android автоматично вибирає `values/` або `values-night/` залежно від системних налаштувань.

## 📐 Fullscreen на всіх екранах

```xml
<uses-sdk android:minSdkVersion="21" android:targetSdkVersion="34"/>
<application
    android:theme="@android:style/Theme.DeviceDefault.Light.NoActionBar"
    android:resizeableActivity="true"
    android:maxAspectRatio="2.5">
```

## 🔄 DRY архітектура

```
BaseActivity.java (45 рядків) — вся логіка меню + кольори
├── MainActivity.java (8 рядків)
├── Other1Activity.java (10 рядків)
├── Other2Activity.java (10 рядків)
└── Other3Activity.java (10 рядків)
```

## 📁 Структура
```
├── res/
│   ├── layout/
│   │   ├── main.xml
│   │   ├── other.xml
│   │   └── menu_bar.xml
│   ├── values/
│   │   ├── colors.xml      ← світла тема
│   │   ├── strings.xml
│   │   └── styles.xml
│   └── values-night/
│       └── colors.xml      ← темна тема
└── Properties/
    └── AndroidManifest.xml
```

## 🎨 Як змінити кольори

Редагуй обидва файли `colors.xml`:
- `res/values/colors.xml` — для світлої теми
- `res/values-night/colors.xml` — для темної теми

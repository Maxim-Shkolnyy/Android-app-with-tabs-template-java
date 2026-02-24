# Android Tabs Application Template (Java)

## Dark Theme Support

The application automatically follows the Android system theme.

```
res/values/colors.xml        ← light theme (white background, gray text)
res/values-night/colors.xml  ← dark theme (dark background, light text)
```

| Color | Light | Dark |
|-------|-------|------|
| background | #FFFFFF | #121212 |
| textPrimary | #555555 | #BBBBBB |
| textActive | #FF0000 | #FF5555 |

Android automatically selects `values/` or `values-night/` based on system settings.

## Fullscreen on All Screens

```xml
<uses-sdk android:minSdkVersion="21" android:targetSdkVersion="34"/>
<application
    android:theme="@android:style/Theme.DeviceDefault.Light.NoActionBar"
    android:resizeableActivity="true"
    android:maxAspectRatio="2.5">
```

## DRY Architecture

```
BaseActivity.java — all menu logic + color handling
├── MainActivity.java
├── Tab1Activity.java
├── Tab2Activity.java
└── Tab3Activity.java
```

## Project Structure

```
├── res/
│   ├── layout/
│   │   ├── main.xml
│   │   ├── tab.xml
│   │   └── menu_bar.xml
│   ├── values/
│   │   ├── colors.xml      ← light theme
│   │   ├── strings.xml
│   │   └── styles.xml
│   └── values-night/
│       └── colors.xml      ← dark theme
└── Properties/
    └── AndroidManifest.xml
```

## Customizing Colors

Edit both `colors.xml` files:
- `res/values/colors.xml` — for light theme
- `res/values-night/colors.xml` — for dark theme

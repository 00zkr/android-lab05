# Pocket Converter

A small Android converter with two swipeable tabs for quick temperature and distance calculations. The app keeps the lab structure simple while giving the interface a clean, personal finish.

<p>
  
  <img width="300" alt="temperature" src="https://github.com/user-attachments/assets/c46d0eb5-1c8f-4155-b869-1b4d32c14ea0" />
<img width="300" alt="distance" src="https://github.com/user-attachments/assets/ff225fe9-fef1-45fe-a9c3-6cdeb52d90a3" />

</p>

## Overview

Pocket Converter is built with Java, XML layouts, fragments, `TabLayout`, and `ViewPager2`. It separates the temperature and distance tools into their own fragments, then lets the main activity handle tab navigation and the quit confirmation flow.

## Features

- Convert Celsius to Fahrenheit.
- Convert Fahrenheit to Celsius.
- Convert kilometers to miles.
- Convert miles to kilometers.
- Switch between converters with two fixed tabs.
- Show a `Quitter` menu item in the app bar.
- Ask for confirmation before closing from the menu or back button.

## Tech Stack

- Java
- Android SDK
- XML layouts
- AppCompat
- Material Components
- ViewPager2
- Gradle

## App Screens

### Temperature

The temperature tab contains a value field, two conversion choices, a convert button, and a result panel.

### Distance

The distance tab follows the same beginner-friendly layout for kilometer and mile conversions.

## Project Structure

```text
app/src/main/
  java/com/example/lab05/
    MainActivity.java
    ViewPagerAdapter.java
    TempFragment.java
    DistanceFragment.java
  res/layout/
    activity_main.xml
    fragment_temp.xml
    fragment_distance.xml
  res/values/
    strings.xml
    themes.xml
```

## Implementation

`MainActivity` connects `TabLayout` with `ViewPager2`, creates the `Quitter` menu, and shows a confirmation dialog before the app closes.

`ViewPagerAdapter` returns either `TempFragment` or `DistanceFragment`. Each fragment reads the selected radio option, validates the input, calculates the converted value, and displays a formatted result.

## Build

```powershell
.\gradlew.bat assembleDebug
```

# CalcVerse

A modern, feature-rich Android calculator application with unit conversion capabilities and calculation history.

## Features

### 🧮 Calculator
- Basic arithmetic operations (addition, subtraction, multiplication, division)
- Percentage calculations
- Clear and backspace functionality
- **Calculation History**: Store and view previous calculations via the history dialog
- **Smart Input Validation**: Prevents multiple consecutive operators
- **Enhanced Display**: Current operation above result, flowing bottom-to-top
- **Responsive Button Layout**: Custom-styled buttons with proper backgrounds for light/dark modes
- **Improved Text Sizing**: Optimized for readability with scroll limits
- Scientific notation support for large numbers
- Expression evaluation with left-to-right processing

### 🔄 Unit Converters
- **Length Conversion**: Meters, kilometers, centimeters, millimeters, miles, inches, feet, yards
- **Temperature Conversion**: Celsius, Fahrenheit, Kelvin, Rankine, Reaumur
- **Mass Conversion**: Kilograms, grams, tons, pounds, ounces, stones, milligrams
- **Area Conversion**: Square meters, square centimeters, square kilometers, acres, hectares, square feet, square inches, square yards
- **Date Difference Calculator**: Calculate days between dates
- **BMI Calculator**: Body Mass Index calculation with health categories

## Screenshots

The app features a clean, modern Material Design interface with:
- Tabbed navigation between Calculator and Converter
- Dark/Light theme support
- Intuitive card-based converter selection
- Real-time conversion as you type

## Technical Details

### Architecture
- **Language**: Java
- **Platform**: Android (API Level 21+)
- **Architecture Pattern**: Fragment-based with base activity inheritance
- **UI Framework**: Material Design Components

### Key Components
- `MainActivity`: Main activity with ViewPager for tab navigation
- `CalculatorFragment`: Core calculator functionality
- `ConverterFragment`: Unit converter selection interface
- `ConversionBaseActivity`: Abstract base class for all conversion activities
- Individual conversion activities for each unit type

### Project Structure
```
app/
├── src/main/
│   ├── java/com/example/calculator/
│   │   ├── MainActivity.java
│   │   ├── CalculatorFragment.java
│   │   ├── ConverterFragment.java
│   │   ├── ConversionBaseActivity.java
│   │   ├── LengthConversionActivity.java
│   │   ├── TemperatureConversionActivity.java
│   │   ├── MassConversionActivity.java
│   │   ├── AreaConversionActivity.java
│   │   ├── DateDiffConversionActivity.java
│   │   ├── BMIConversionActivity.java
│   │   ├── ViewPagerAdapter.java
│   │   └── HistoryAdapter.java
│   └── res/
│       ├── layout/
│       │   ├── activity_main.xml
│       │   ├── fragment_calculator.xml
│       │   ├── fragment_converter.xml
│       │   ├── activity_conversion_base.xml
│       │   └── buttons_layout.xml
│       ├── values/
│       │   ├── colors.xml
│       │   ├── strings.xml
│       │   └── themes.xml
│       └── drawable/
│           └── ic_calculator_logo.xml
```

## Installation

1. Clone the repository
2. Open the project in Android Studio
3. Build and run on an Android device or emulator

## Requirements

- Android Studio Arctic Fox or later
- Android SDK API Level 21 (Android 5.0) or higher
- Java 8 or higher

## Building

```bash
./gradlew assembleDebug
```

## Features in Detail

### Calculator
- **Display**: Shows current input at bottom, results at top
- **Operations**: Supports all basic arithmetic with proper order of operations
- **Error Handling**: Prevents division by zero and handles invalid inputs
- **Formatting**: Automatic number formatting with decimal precision

### Unit Converters
- **Comprehensive Units**: Support for 8+ units in each converter category
- **Real-time Conversion**: Updates automatically as you type
- **Bidirectional**: Convert in both directions seamlessly
- **High-precision Calculations**: Accurate conversion factors with proper rounding
- **Enhanced Coverage**: Imperial and metric units for global usability
- **User-friendly**: Clean interface with spinner selectors

### Design Highlights
- **Dual Theme Support**: Automatic light/dark mode button styling
- **Enhanced Button Design**: Custom backgrounds with pressed states for all button types
- **Improved Contrast**: Optimized orange color scheme for better visibility
- **Centered Icons**: Properly aligned symbols (back arrow, operators)
- **Material Design**: Modern Android design principles with rounded corners
- **Responsive Layout**: Adapts to different screen sizes
- **Accessibility**: Proper content descriptions and touch targets
- **History Management**: Accessible via toolbar with clear functionality

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is open source and available under the [MIT License](LICENSE).

## Version History

- **v1.0**: Initial release with basic calculator and converter functionality
- **v1.1**: Added orange theme and improved UI
- **v1.2**: Enhanced converter interface and added app icon
- **v1.3**: Major calculator improvements:
  - Added calculation history with dialog interface
  - Enhanced button styling for light/dark modes
  - Improved input validation and expression handling
  - Better text sizing and display layout
  - Centered button icons and improved contrast
- **v1.4**: Comprehensive unit converter expansion:
  - Added 3+ new units to length converter (inches, feet, yards)
  - Added 2 new temperature units (Rankine, Reaumur)
  - Added 4+ new mass units (ounces, stones, milligrams)
  - Added 4 new area units (hectares, sq feet, sq inches, sq yards)
  - Refactored conversion logic for better accuracy and maintainability

## Support

For issues and feature requests, please create an issue in the repository.

---

**Built with ❤️ for Android**

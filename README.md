# 🤖 Robo Face Emotion - Android Internship Task

## 📱 Project Overview

This is **Task 2: Native Vector Robo Face with Emotion Animation** - a futuristic robot face created entirely using code (no image assets) with programmatic emotion animations for Android.

## ✨ Features

### Robo Face Components (100% Code-Drawn)

#### 👁️ Eyes
- **Multiple concentric circular layers:**
  - Inner bright white core (energy source)
  - Inner blue ring (processing layer)
  - Cyan neon outer ring (identity layer)
- Thin circuit-like radial lines and dots inside the rings
- Glow effect using gradients
- Pulsing animation at idle
- State-driven color tinting

#### 👃 Nose
- Minimalistic, geometric inverted V/triangular outline
- Small glowing dot below center (sensor node)
- Subtle pulsing synchronized with eyes

#### 👄 Mouth
- Horizontal row of 5 rectangular glowing bars
- Bars resemble digital equalizer blocks
- Animate individually (height/brightness)
- Used to simulate speech, mood, and sound

### 🎭 Emotion System (State-Driven)

All emotions are driven by **state parameters**, not hardcoded visuals:

1. **😊 Happy**
   - Eyes glow brighter
   - Mouth bars bounce smoothly
   - Cyan color scheme

2. **😠 Angry**
   - Red tint
   - Sharp eye pulse
   - Faster animations
   - Aggressive bar movement

3. **😢 Sad**
   - Dim glow
   - Slow movement
   - Reduced brightness
   - Blue-tinted colors

4. **😴 Sleep**
   - Eyes fade/close
   - Mouth inactive
   - Minimal glow
   - Very slow pulse

5. **🤔 Curious**
   - Eyes rotate slightly
   - Glow oscillates
   - Moderate animation speed
   - Bright cyan colors

## 🛠️ Technical Implementation

### Technology Stack
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **Drawing:** Canvas API with shapes, paths, and gradients
- **Animations:** Compose Animation APIs (infiniteRepeatable, animateFloat)
- **Architecture:** State-driven rendering

### Key Technical Highlights
✅ **Vector math & graphics** - Custom drawing with trigonometry for circuit patterns  
✅ **UI animation mastery** - Multiple synchronized infinite animations  
✅ **State-driven rendering** - Emotion enum controls all visual parameters  
✅ **Creativity + engineering balance** - Beautiful design with clean code  

## 🚀 How to Run

### Prerequisites
- Android Studio (latest version)
- Android SDK 24+ (supports Android 7.0+)
- Physical Android device or emulator

### Steps

1. **Open the project in Android Studio:**
   ```
   File > Open > Select "Ai Face emotion" folder
   ```

2. **Sync Gradle:**
   - Android Studio will automatically sync Gradle files
   - Wait for dependencies to download

3. **Connect your device:**
   - Enable USB debugging on your Android phone
   - Connect via USB
   - OR use an Android emulator

4. **Run the app:**
   - Click the green "Run" button (▶️)
   - Select your device
   - Wait for build and installation

5. **Test emotions:**
   - Tap emotion buttons at the bottom
   - Watch the robo face animate with different emotions

## 📁 Project Structure

```
Ai Face emotion/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/internship/robofaceemotion/
│   │       │   ├── Emotion.kt           # Emotion state enum
│   │       │   ├── RoboFace.kt          # Main drawing composable
│   │       │   ├── MainActivity.kt       # App entry point
│   │       │   └── ui/theme/
│   │       │       └── Theme.kt         # Material3 theme
│   │       ├── res/                     # Resources (XML configs)
│   │       └── AndroidManifest.xml      # App manifest
│   └── build.gradle.kts                 # App-level build config
├── build.gradle.kts                     # Project-level build config
├── settings.gradle.kts                  # Gradle settings
└── gradle.properties                    # Gradle properties
```

## 🎨 Code Highlights

### State-Driven Design
Each emotion is defined by parameters, not separate implementations:
```kotlin
enum class Emotion(
    val eyeGlowIntensity: Float,
    val eyePulseSpeed: Float,
    val eyeTint: Color,
    val mouthAnimationSpeed: Float,
    // ... more parameters
)
```

### Programmatic Animations
All animations use Compose's animation APIs:
```kotlin
val pulseAlpha by infiniteTransition.animateFloat(
    initialValue = 0.6f,
    targetValue = 1f,
    animationSpec = infiniteRepeatable(...)
)
```

### Pure Code Drawing
Everything is drawn using Canvas API:
```kotlin
drawCircle(...)
drawPath(...)
drawRect(...)
```

## 📝 What This Demonstrates

✅ **Vector math & graphics** - Concentric circles, radial patterns, trigonometry  
✅ **UI animation mastery** - Infinite animations, state transitions, timing  
✅ **State-driven rendering** - Single source of truth for visual behavior  
✅ **Creativity + engineering balance** - Beautiful aesthetics with maintainable code  

## 🎯 Task Requirements Met

- ✅ Recreate futuristic robo face **entirely using code**
- ✅ No image assets used
- ✅ Animate to express emotions
- ✅ Canvas/Jetpack Compose for drawing
- ✅ Shapes, paths, gradients
- ✅ All animations are programmatic
- ✅ Emotion driven by state, not hardcoded visuals

## 👨‍💻 Author

Created for Android Internship Selection Task

**Domain:** Android • Kotlin • Sensors • Graphics • AI Interaction  
**Deployment:** Must run on physical Android device

---

**Note:** This app is designed to showcase technical skills in Android graphics, animations, and state management. All visual elements are procedurally generated using code.

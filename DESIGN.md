# 🎨 Robo Face Emotion - Visual Design Specification

## App Screen Layout

```
┌─────────────────────────────────────────┐
│                                         │
│      ROBO EMOTION SYSTEM                │
│      Current: Happy                     │
│                                         │
│         ╔═══════════════╗               │
│         ║               ║               │
│         ║   ◉     ◉    ║               │
│         ║   👁️     👁️    ║               │
│         ║               ║               │
│         ║      △        ║               │
│         ║      •        ║               │
│         ║               ║               │
│         ║   ▮ ▮ ▮ ▮ ▮  ║               │
│         ║               ║               │
│         ╚═══════════════╝               │
│                                         │
│      SELECT EMOTION                     │
│   ┌─────┐ ┌─────┐ ┌─────┐              │
│   │Happy│ │Angry│ │ Sad │              │
│   └─────┘ └─────┘ └─────┘              │
│   ┌─────┐ ┌─────┐                      │
│   │Sleep│ │Curio│                      │
│   └─────┘ └─────┘                      │
│                                         │
└─────────────────────────────────────────┘
```

## Eye Design (Detailed)

```
        Outer Glow (Radial Gradient)
              ↓
    ╔═══════════════════════╗
    ║   ┌───────────────┐   ║
    ║   │  ┌─────────┐  │   ║  ← Cyan Outer Ring
    ║   │  │ ┌─────┐ │  │   ║
    ║   │  │ │ ◉ • │ │  │   ║  ← Blue Middle Ring
    ║   │  │ │ • ◉ │ │  │   ║
    ║   │  │ └─────┘ │  │   ║  ← White Core (Glow)
    ║   │  └─────────┘  │   ║
    ║   └───────────────┘   ║
    ╚═══════════════════════╝
         ↑
    Circuit Lines & Dots
```

### Eye Components:
1. **White Core** - Bright center with radial gradient
2. **Blue Ring** - Middle processing layer
3. **Cyan Ring** - Outer identity layer
4. **Radial Lines** - 8 circuit-like lines from center
5. **Circuit Dots** - 12 dots around the middle ring
6. **Outer Glow** - Radial gradient extending beyond

## Mouth Design

```
    Equalizer-style bars with glow:
    
    ▮  ▮  ▮  ▮  ▮
    █  █  █  █  █  ← Animated height
    █  █  █  █  █
    █  █  █  █  █
    
    Each bar:
    - Glows with emotion color
    - Animates independently
    - Vertical gradient
    - Surrounding glow effect
```

## Nose Design

```
      △  ← Inverted V outline
      •  ← Glowing sensor dot
```

## Color Schemes by Emotion

### 😊 Happy
- **Primary:** Cyan (#00E5FF)
- **Glow:** Bright, 100% intensity
- **Animation:** Smooth, medium speed
- **Mood:** Energetic, welcoming

### 😠 Angry
- **Primary:** Red (#FF0000)
- **Glow:** Sharp, 120% intensity
- **Animation:** Fast, aggressive
- **Mood:** Intense, warning

### 😢 Sad
- **Primary:** Dim Blue (#4080BF)
- **Glow:** Low, 40% intensity
- **Animation:** Slow, gentle
- **Mood:** Subdued, melancholic

### 😴 Sleep
- **Primary:** Dark Blue (#204060)
- **Glow:** Minimal, 10% intensity
- **Animation:** Very slow
- **Eyes:** Closing effect
- **Mood:** Dormant, resting

### 🤔 Curious
- **Primary:** Bright Cyan (#00E5FF)
- **Glow:** Oscillating, 80% intensity
- **Animation:** Moderate with rotation
- **Eyes:** Slight rotation
- **Mood:** Inquisitive, alert

## Background

```
Vertical Gradient:
  Top:    #0A0E27 (Dark Navy)
  Middle: #1A1F3A (Navy Blue)
  Bottom: #0A0E27 (Dark Navy)
```

## Animation Behaviors

### Pulsing (All Emotions)
- **Duration:** 1000ms / emotion.eyePulseSpeed
- **Range:** 60% → 100% alpha
- **Easing:** FastOutSlowInEasing
- **Repeat:** Infinite reverse

### Mouth Bars (Happy, Angry, Sad, Curious)
- **Duration:** 800ms / emotion.mouthAnimationSpeed
- **Delay:** Staggered by 100ms per bar
- **Range:** 0 → emotion.mouthBounceHeight
- **Easing:** FastOutSlowInEasing

### Eye Rotation (Curious Only)
- **Duration:** 2000ms
- **Range:** -5° → +5°
- **Easing:** Linear
- **Repeat:** Infinite reverse

### Eye Closing (Sleep)
- **Duration:** 1000ms
- **Range:** 100% → 20% openness
- **Easing:** Tween

## Technical Drawing Details

### Canvas Coordinates
- **Eye Radius:** 15% of min dimension
- **Eye Spacing:** 25% of width
- **Eye Y Position:** -10% from center
- **Nose Y Position:** +5% from center
- **Mouth Y Position:** +20% from center

### Stroke Widths
- Outer eye ring: 8px
- Middle eye ring: 6px
- Circuit lines: 2px
- Nose outline: 3px

### Gradients
- **Radial:** Used for glows and eye core
- **Vertical:** Used for mouth bars and background

## State Management

```kotlin
Emotion Enum Properties:
├── displayName: String
├── eyeGlowIntensity: Float (0.1 - 1.2)
├── eyePulseSpeed: Float (0.3 - 2.0)
├── eyeTint: Color
├── mouthAnimationSpeed: Float (0.0 - 1.8)
├── mouthBounceHeight: Float (0 - 20)
├── eyeRotationEnabled: Boolean
└── eyesOpen: Boolean
```

All visual behaviors are derived from these state properties, ensuring consistent and maintainable emotion rendering.

---

**Note:** This design creates a futuristic, sci-fi aesthetic while remaining clean and functional. The programmatic approach allows for smooth transitions and infinite customization possibilities.

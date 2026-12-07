# IQ app - Developer Quick Start Guide

## Project Structure

```
InterviewQuestionGenerator/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/interviewquestiongenerator/
│   │   │   ├── MainActivity.java          # Main UI Activity
│   │   │   ├── data/
│   │   │   │   ├── Question.kt            # Data class for questions
│   │   │   │   ├── QuestionRepository.kt  # Question data source
│   │   │   │   └── QuestionStats.kt       # Statistics tracking
│   │   │   └── utils/
│   │   │       └── DifficultyLevel.kt     # Difficulty utilities
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   └── activity_main.xml      # Main UI layout
│   │   │   ├── drawable/
│   │   │   │   ├── card_bg.xml            # Card styling
│   │   │   │   ├── question_card_bg.xml   # Question card style
│   │   │   │   └── answer_card_bg.xml     # Answer card style
│   │   │   ├── values/
│   │   │   │   ├── colors.xml             # Light mode colors
│   │   │   │   ├── strings.xml            # String resources
│   │   │   │   └── themes.xml             # Theme configuration
│   │   │   └── values-night/
│   │   │       ├── colors.xml             # Night mode colors
│   │   │       └── themes.xml             # Night theme config
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── README.md                              # Full documentation
├── CHANGELOG.md                           # Version history
└── DEVELOPER_GUIDE.md                     # This file
```

## Adding New Questions

### Step 1: Open QuestionRepository.kt
```kotlin
// Navigate to: app/src/main/java/com/example/interviewquestiongenerator/data/QuestionRepository.kt
```

### Step 2: Add Question to the List
```kotlin
Question(
    "Category",                    // Category name (Java, Android, DSA, SQL, System Design, HR)
    "Your question here?",         // The actual question
    "Your answer here...",         // Detailed answer
    "Easy",                        // Difficulty: Easy, Medium, or Hard
    listOf("tag1", "tag2")         // Tags for organization
)
```

### Step 3: Example
```kotlin
Question(
    "Java",
    "What is a Lambda Expression?",
    "A lambda expression is a short block of code which takes in parameters and returns a value. It's similar to methods, but without a name.",
    "Easy",
    listOf("Java 8", "Functional Programming", "Basics")
)
```

## Customizing Colors

### Light Mode (Daytime)
Edit: `app/src/main/res/values/colors.xml`

```xml
<color name="primary">#1E3A5F</color>           <!-- Main color -->
<color name="secondary">#FF9800</color>         <!-- Accent color -->
<color name="category_java">#FF6B6B</color>    <!-- Java category color -->
```

### Night Mode (Automatic)
Edit: `app/src/main/res/values-night/colors.xml`

Same structure as light mode - changes apply automatically when device is in night mode.

## Modifying the Layout

Main layout file: `app/src/main/res/layout/activity_main.xml`

### Important IDs (referenced in MainActivity.java)
- `categoryContainer` - LinearLayout for category buttons
- `txtQuestion` - Question display
- `txtAnswer` - Answer display
- `txtDifficulty` - Difficulty level badge
- `txtCategory` - Current category name
- `txtQuestionCount` - Progress indicator
- `btnShowAnswer` - Toggle answer button
- `btnNext` - Next question button
- `btnPrevious` - Previous question button
- `answerCard` - Answer container

## Updating Styles

### Card Backgrounds
- `card_bg.xml` - Standard card (Info cards)
- `question_card_bg.xml` - Question card (Blue accent)
- `answer_card_bg.xml` - Answer card (Cyan accent)

Edit these files to change card appearance.

## Understanding the Code

### Question.kt
```kotlin
data class Question(
    val category: String,           // Category classification
    val question: String,           // Question text
    val answer: String,             // Answer text
    val difficulty: String = "Medium", // Difficulty level
    val tags: List<String> = emptyList() // Organizational tags
)
```

### QuestionRepository.kt
Main methods:
- `getRandomQuestion(category)` - Random question from category
- `getQuestionsByDifficulty(category, difficulty)` - Filter by difficulty
- `getCategories()` - Get all available categories
- `getQuestionsByCategory(category)` - Get all questions in category
- `getTotalQuestions()` - Total question count
- `getQuestionStats(category)` - Category statistics

### MainActivity.java
Key methods:
- `onCreate()` - App initialization
- `initializeViews()` - UI component setup
- `setupCategoryButtons()` - Dynamic button generation
- `loadQuestion()` - Load and display question
- `toggleAnswer()` - Show/hide answer
- `nextQuestion()` - Load next question
- `previousQuestion()` - Load previous question
- `getDifficultyColor()` - Get color for difficulty

## Building and Running

### Using Android Studio
1. Open project in Android Studio
2. Sync Gradle files
3. Run on device/emulator (Shift + F10)

### Using Command Line
```bash
cd InterviewQuestionGenerator
./gradlew assembleDebug     # Build debug APK
./gradlew installDebug      # Install to device
```

## Debugging Tips

### View Log Output
```bash
adb logcat | grep "InterviewQuestion"
```

### Check Question Loading
Add to MainActivity.onCreate():
```java
Log.d("IQapp", "Questions loaded: " + repository.getTotalQuestions());
```

### Test Layout
- Use Android Studio Preview
- Test on multiple screen sizes
- Check both light and night modes

## Performance Optimization

### Question Loading
- Random selection uses `.random()` - O(n) complexity
- Consider caching frequently used questions
- Lazy load categories if needed

### Memory Management
- Questions are stored as immutable data classes
- No resource leaks in animations (animations complete properly)
- Proper view cleanup in Fragment lifecycle

## Best Practices

### Code Style
- Follow Kotlin conventions for Kotlin files
- Follow Java conventions for Java files
- Use meaningful variable names
- Add comments for complex logic

### Adding Features
1. Plan the feature
2. Create necessary data classes
3. Add methods to Repository
4. Update UI in MainActivity
5. Add layout elements in XML
6. Test thoroughly

### Testing New Questions
1. Add question to repository
2. Build and run
3. Navigate to that category
4. Verify question displays correctly
5. Check answer formatting

## Common Issues & Solutions

### Issue: Questions not appearing
**Solution**: Check category name matches exactly (case-sensitive)

### Issue: Animation not smooth
**Solution**: Check animation duration (300-500ms is optimal)

### Issue: Layout looks broken
**Solution**: Verify all drawable resources exist

### Issue: Colors not applying
**Solution**: Check both values/colors.xml and values-night/colors.xml

## Resources & Dependencies

- **AndroidX**: AndroidX Core, AppCompat, Material3
- **Kotlin**: Kotlin Standard Library
- **Gradle**: Gradle 8.x with Kotlin DSL

### Add Dependencies
Edit: `app/build.gradle.kts`

```kotlin
dependencies {
    implementation("com.example:library:1.0.0")
}
```

## Publishing Guidelines

### Before Release
- [ ] Test on multiple devices
- [ ] Check performance
- [ ] Verify all strings in strings.xml
- [ ] Test night mode
- [ ] Check landscape orientation
- [ ] Update version number

### Version Format
- Major.Minor.Patch (e.g., 2.0.0)
- Update in `app/build.gradle.kts`

## Support & Contributions

- Report issues with specific steps to reproduce
- Include device information and Android version
- Test changes thoroughly before submitting
- Follow existing code patterns and style

## Useful Links
- [Android Developer Documentation](https://developer.android.com/)
- [Material Design Guidelines](https://material.io/design/)
- [Kotlin Documentation](https://kotlinlang.org/docs/)

---

**Last Updated**: June 2026
**Android SDK**: 36 (Compile), 24 (Min), 35 (Target)




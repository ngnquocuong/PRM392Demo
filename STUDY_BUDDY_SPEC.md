# StudyBuddy - Smart Learning Companion App Specification

## 📚 App Overview

**StudyBuddy** is a comprehensive learning companion app that combines note-taking, flashcards, grade tracking, and study tools. It helps students organize their academic life, track progress, and study more effectively through interactive features and smart study techniques.

**Target Users**: Students (high school, college, university)

**Core Value Proposition**: All-in-one study management with interactive learning tools, grade tracking, and productivity features

---

## 🎓 Core Features

### 1. Subject Management (Chapters 1, 2, 8)
**Subject Organization:**
- ✅ Create subjects/courses
- ✅ Set subject color and icon
- ✅ Track credit hours
- ✅ Add professor/instructor info
- ✅ Set class schedule
- ✅ Subject notes count
- ✅ Archive completed subjects

**Subject Properties:**
- Name (e.g., "Mobile Development", "Calculus II")
- Code (e.g., "PRM392", "MATH201")
- Color (for visual identification)
- Icon
- Semester/Term
- Credit hours
- Professor name
- Class schedule (days/times)
- Room number

### 2. Note Taking System (Chapters 2, 7, 8)
**Note Features:**
- ✅ Rich text notes with formatting
- ✅ Organize by subject
- ✅ Tags for easy searching
- ✅ Folders/sections within subjects
- ✅ Handwritten notes with stylus
- ✅ Draw diagrams and sketches
- ✅ Attach images
- ✅ Code snippet support
- ✅ Mathematical formulas
- ✅ Voice notes (optional)

**Drawing/Sketching:**
- Freehand drawing for diagrams
- Multiple colors
- Highlighter tool
- Eraser
- Shapes (circle, square, arrow)
- Text annotations on drawings
- Export as image

**Note Organization:**
- Create folders (e.g., "Week 1", "Midterm Review")
- Search notes by title, content, tags
- Filter by subject, date, tags
- Pin important notes
- Favorite notes

### 3. Flashcard System (Chapter 5, 8)
**Flashcard Features:**
- ✅ Create flashcard decks by subject
- ✅ Front/back card format
- ✅ Multiple choice format
- ✅ True/False format
- ✅ Image support on cards
- ✅ Audio pronunciation (optional)
- ✅ Import/export decks
- ✅ Share decks with classmates

**Study Modes:**
- **Study Mode**: Flip through cards sequentially
- **Quiz Mode**: Random order, track correct/incorrect
- **Spaced Repetition**: Smart algorithm shows cards you struggle with more often
- **Timed Challenge**: Answer as many as possible in set time
- **Memory Game**: Match pairs (good for vocabulary)

**Spaced Repetition Algorithm:**
```
Review intervals:
- New card: Review today
- Easy: Review in 4 days
- Good: Review in 2 days
- Hard: Review tomorrow
- Again: Review in 10 minutes

Each correct answer increases interval
Each wrong answer resets to day 1
```

**Quiz Mechanics:**
- Shuffle cards
- Track score
- Show results with breakdown
- Mark difficult cards for review
- Timer for each card (optional)
- Streak counter

### 4. Grade Tracking & GPA Calculator (Chapter 3, 8)
**Grade Management:**
- ✅ Add assignments/exams by subject
- ✅ Record grades with weights
- ✅ Calculate current grade per subject
- ✅ Calculate overall GPA
- ✅ Track grade trends
- ✅ Set target grades
- ✅ What-if calculator
- ✅ Grade prediction

**Assignment Properties:**
- Name
- Subject
- Type (Homework, Quiz, Exam, Project, Lab)
- Max points
- Points earned
- Weight (%)
- Due date
- Submission status
- Grade received date

**GPA Calculation:**
```kotlin
// Weighted average per subject
subjectGrade = Σ(grade × weight) / Σ(weight)

// GPA (4.0 scale)
A (90-100) = 4.0
B (80-89)  = 3.0
C (70-79)  = 2.0
D (60-69)  = 1.0
F (<60)    = 0.0

// Overall GPA
GPA = Σ(subjectGrade × creditHours) / Σ(creditHours)
```

**What-If Calculator:**
- "What grade do I need on the final to get an A?"
- "If I get 85 on the next exam, what will my grade be?"
- Real-time recalculation

**Grade Statistics:**
- Current grade per subject
- Overall GPA
- Grade distribution chart
- Trend graph (grades over time)
- Best/worst subjects
- Improvement percentage

### 5. Study Session Timer (Chapter 3, 6)
**Pomodoro Timer:**
- Customizable work intervals (default 25 min)
- Short break (5 min)
- Long break (15 min)
- Session counter
- Total study time tracker
- Subject-specific time tracking

**Study Session Tracking:**
- Log study sessions by subject
- Track total study time per day/week/month
- View study history
- Study streaks
- Most studied subjects
- Study time goals

**Timer Display:**
```
┌─────────────────────┐
│   Pomodoro Timer    │
│                     │
│      25:00          │
│   ⏸️  ⏹️  ⏭️       │
│                     │
│  Session 1 of 4     │
│  Subject: PRM392    │
└─────────────────────┘
```

### 6. Study Quiz Generator (Chapter 5)
**Quiz Features:**
- Auto-generate quiz from notes (AI-based - optional)
- Create custom quizzes manually
- Multiple question types:
  - Multiple choice
  - True/False
  - Fill in the blank
  - Short answer
- Timed or untimed
- Show answers immediately or at end
- Score and performance tracking

**Quiz Results:**
- Score percentage
- Time taken
- Correct/incorrect breakdown
- Review wrong answers
- Save quiz attempts
- Retake option

### 7. Calendar & Schedule (Chapter 2, 8)
**Academic Calendar:**
- Class schedule view
- Assignment due dates
- Exam dates
- Study session blocks
- Color-coded by subject
- Week/Month view
- Reminders and notifications

**Quick Add Events:**
- Assignment with due date
- Exam with date and time
- Study session
- Class meeting

### 8. Statistics Dashboard (Chapter 3, 6)
**Study Analytics:**
- Total study time (today, week, month)
- Study time by subject (pie chart)
- Study streak calendar
- Most productive time of day
- Flashcard mastery progress
- Grade trends over time
- Notes created per week
- Assignment completion rate

**Visualizations:**
- Bar charts for study time
- Line graphs for grade trends
- Pie charts for subject distribution
- Heat map for study sessions
- Progress bars for goals

---

## 🗄️ Database Schema (Room)

### Entity: Subject
```kotlin
@Entity(tableName = "subjects")
data class Subject(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val code: String,
    val color: String,
    val icon: String,
    val semester: String,
    val creditHours: Int,
    val professorName: String = "",
    val roomNumber: String = "",
    val schedule: String = "", // JSON: {"Mon": "9:00-11:00", ...}
    val isArchived: Boolean = false,
    val createdDate: Long = System.currentTimeMillis()
)
```

### Entity: Note
```kotlin
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String, // Rich text or markdown
    val subjectId: Int,
    val folderId: Int? = null,
    val tags: String = "", // Comma-separated
    val sketchPath: String? = null,
    val isPinned: Boolean = false,
    val isFavorite: Boolean = false,
    val createdDate: Long = System.currentTimeMillis(),
    val modifiedDate: Long = System.currentTimeMillis()
)
```

### Entity: Folder
```kotlin
@Entity(tableName = "folders")
data class Folder(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val subjectId: Int,
    val createdDate: Long = System.currentTimeMillis()
)
```

### Entity: FlashcardDeck
```kotlin
@Entity(tableName = "flashcard_decks")
data class FlashcardDeck(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val subjectId: Int,
    val description: String = "",
    val cardCount: Int = 0,
    val lastStudied: Long? = null,
    val createdDate: Long = System.currentTimeMillis()
)
```

### Entity: Flashcard
```kotlin
@Entity(tableName = "flashcards")
data class Flashcard(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val deckId: Int,
    val front: String,
    val back: String,
    val imageUrl: String? = null,
    val difficulty: Difficulty = Difficulty.NEW,
    val nextReviewDate: Long = System.currentTimeMillis(),
    val reviewCount: Int = 0,
    val correctCount: Int = 0,
    val createdDate: Long = System.currentTimeMillis()
)

enum class Difficulty { NEW, LEARNING, REVIEW, MASTERED }
```

### Entity: Assignment
```kotlin
@Entity(tableName = "assignments")
data class Assignment(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val subjectId: Int,
    val type: AssignmentType,
    val maxPoints: Double,
    val pointsEarned: Double? = null,
    val weight: Double, // Percentage
    val dueDate: Long,
    val submittedDate: Long? = null,
    val gradeReceivedDate: Long? = null,
    val isCompleted: Boolean = false,
    val notes: String = ""
)

enum class AssignmentType {
    HOMEWORK, QUIZ, EXAM, PROJECT, LAB, PARTICIPATION
}
```

### Entity: StudySession
```kotlin
@Entity(tableName = "study_sessions")
data class StudySession(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val subjectId: Int,
    val startTime: Long,
    val endTime: Long,
    val durationMinutes: Int,
    val sessionType: SessionType,
    val notes: String = ""
)

enum class SessionType { POMODORO, REGULAR, FLASHCARD, QUIZ }
```

### Entity: Quiz
```kotlin
@Entity(tableName = "quizzes")
data class Quiz(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val subjectId: Int,
    val questionCount: Int,
    val createdDate: Long = System.currentTimeMillis()
)
```

### Entity: QuizQuestion
```kotlin
@Entity(tableName = "quiz_questions")
data class QuizQuestion(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val quizId: Int,
    val question: String,
    val questionType: QuestionType,
    val options: String, // JSON array for multiple choice
    val correctAnswer: String,
    val points: Int = 1
)

enum class QuestionType {
    MULTIPLE_CHOICE, TRUE_FALSE, FILL_BLANK, SHORT_ANSWER
}
```

### Entity: QuizAttempt
```kotlin
@Entity(tableName = "quiz_attempts")
data class QuizAttempt(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val quizId: Int,
    val score: Double,
    val totalPoints: Int,
    val timeTakenMinutes: Int,
    val date: Long = System.currentTimeMillis()
)
```

### Entity: UserSettings
```kotlin
@Entity(tableName = "user_settings")
data class UserSettings(
    @PrimaryKey
    val id: Int = 1,
    val userName: String = "",
    val targetGPA: Double = 3.5,
    val pomodoroWorkMinutes: Int = 25,
    val pomodoroBreakMinutes: Int = 5,
    val pomodoroLongBreakMinutes: Int = 15,
    val dailyStudyGoalMinutes: Int = 120,
    val notificationsEnabled: Boolean = true,
    val darkModeEnabled: Boolean = false
)
```

---

## 📱 Screen Designs

### 1. Home/Dashboard Screen
```
┌─────────────────────────────┐
│  📚 StudyBuddy   [🔔] [⚙️]   │
├─────────────────────────────┤
│ Hello, [Name] 👋            │
│                             │
│ Today's Summary             │
│ ┌───────────────────────┐   │
│ │ 📖 3 Study Sessions   │   │
│ │ ⏱️ 2h 15m studied     │   │
│ │ 📝 2 Assignments Due  │   │
│ │ 📊 GPA: 3.65          │   │
│ └───────────────────────┘   │
│                             │
│ Quick Actions               │
│ [📝 Notes] [📇 Cards]       │
│ [⏱️ Timer] [📊 Grades]      │
│                             │
│ Upcoming                    │
│ ┌───────────────────────┐   │
│ │ 🔴 Math Exam          │   │
│ │    Tomorrow 10:00 AM  │   │
│ └───────────────────────┘   │
│ ┌───────────────────────┐   │
│ │ 🟡 PRM392 Assignment  │   │
│ │    Due: 2 days        │   │
│ └───────────────────────┘   │
│                             │
│ [Home] [Subjects] [Study] [More]
└─────────────────────────────┘
```

### 2. Subjects Screen
**Grid/List View:**
```
┌─────────────────────────────┐
│  📚 My Subjects       [+]   │
├─────────────────────────────┤
│                             │
│ ┌───────────┬───────────┐   │
│ │ PRM392    │ MATH201   │   │
│ │ Mobile Dev│ Calculus  │   │
│ │ 🔵 3 notes│ 🔴 5 notes│   │
│ │ Grade: A  │ Grade: B+ │   │
│ └───────────┴───────────┘   │
│ ┌───────────┬───────────┐   │
│ │ ENG301    │ PHYS105   │   │
│ │ Writing   │ Physics   │   │
│ │ 🟢 2 notes│ 🟡 4 notes│   │
│ │ Grade: A- │ Grade: B  │   │
│ └───────────┴───────────┘   │
│                             │
│ Overall GPA: 3.65           │
└─────────────────────────────┘
```

### 3. Subject Detail Screen
```
┌─────────────────────────────┐
│  [←] PRM392               [⋮]│
│  Mobile Development         │
├─────────────────────────────┤
│ ┌───────────────────────┐   │
│ │ Current Grade: 92% (A)│   │
│ │ Credit Hours: 3       │   │
│ │ Prof. John Smith      │   │
│ └───────────────────────┘   │
│                             │
│ [📝 Notes] [📇 Flashcards]  │
│ [📊 Grades] [⏱️ Study Time] │
│                             │
│ Recent Notes                │
│ • Week 7: Activity Lifecycle│
│ • Week 6: Jetpack Compose   │
│ • Midterm Review Notes      │
│                             │
│ Upcoming Assignments        │
│ • Lab 5 - Due: Tomorrow     │
│ • Quiz 3 - Due: 3 days      │
└─────────────────────────────┘
```

### 4. Notes Screen
**Layout:**
```
┌─────────────────────────────┐
│  [←] Notes          [🔍] [+]│
│                             │
│  📁 Folders                 │
│  ▼ Week 1-4                 │
│    📄 Intro to Android      │
│    📄 Activities & Intents  │
│  ▼ Midterm Prep             │
│    📄 Review Sheet          │
│    ✏️ Practice Problems     │
│  ▼ Final Exam               │
│                             │
│  ⭐ Favorites               │
│  📌 Pinned Notes            │
│                             │
│  🏷️ Tags                    │
│  #important #review #exam   │
└─────────────────────────────┘
```

### 5. Note Editor Screen
**Rich Text Editor:**
```
┌─────────────────────────────┐
│  [←] New Note        [✓ Save]│
├─────────────────────────────┤
│  Title: Activity Lifecycle  │
│  Subject: PRM392            │
│  Tags: #android #lifecycle  │
├─────────────────────────────┤
│ [B] [I] [U] [🎨] [🖼️] [✏️]  │
├─────────────────────────────┤
│                             │
│  Activity Lifecycle         │
│                             │
│  The activity lifecycle has │
│  several states:            │
│                             │
│  1. onCreate() - Initialize │
│  2. onStart() - Visible     │
│  3. onResume() - Interactive│
│                             │
│  [Sketch diagram here]      │
│  ┌─────────────────┐        │
│  │   [Drawing]     │        │
│  └─────────────────┘        │
│                             │
└─────────────────────────────┘
```

### 6. Flashcard Study Screen
```
┌─────────────────────────────┐
│  [←] Android Basics (1/20)  │
├─────────────────────────────┤
│                             │
│  ┌───────────────────────┐  │
│  │                       │  │
│  │   What is an         │  │
│  │   Activity in        │  │
│  │   Android?           │  │
│  │                       │  │
│  │   [Tap to flip]      │  │
│  │                       │  │
│  └───────────────────────┘  │
│                             │
│  ━━━━━━━━━━━━━░░░░░░  5%    │
│                             │
│  [Again] [Hard] [Good] [Easy]│
└─────────────────────────────┘
```

### 7. Grade Calculator Screen
```
┌─────────────────────────────┐
│  [←] PRM392 Grades          │
├─────────────────────────────┤
│  Current Grade: 92.5% (A)   │
│  ━━━━━━━━━━━━━━━━━━━━  92%  │
│                             │
│  Assignments        [+]     │
│  ┌───────────────────────┐  │
│  │ ✓ Lab 1    20/20  10% │  │
│  │ ✓ Quiz 1   18/20  15% │  │
│  │ ✓ Midterm  85/100 25% │  │
│  │ ⏳ Lab 5    -/20   10% │  │
│  │ ⏳ Final    -/100  40% │  │
│  └───────────────────────┘  │
│                             │
│  📊 Grade Breakdown         │
│  [Pie Chart]                │
│                             │
│  🎯 What-if Calculator      │
│  Need 85 on Final for A     │
└─────────────────────────────┘
```

### 8. Pomodoro Timer Screen
```
┌─────────────────────────────┐
│  [←] Study Timer            │
├─────────────────────────────┤
│                             │
│     Subject: PRM392         │
│                             │
│        ⏱️                   │
│       25:00                 │
│                             │
│   [▶️ Start] [⏹️ Stop]      │
│                             │
│  ━━━━━━━━━━░░░░░░░░  1/4    │
│                             │
│  Today's Sessions           │
│  ┌───────────────────────┐  │
│  │ ✓ 25 min - PRM392    │  │
│  │ ✓ 25 min - MATH201   │  │
│  │ ✓ 5 min break        │  │
│  └───────────────────────┘  │
│                             │
│  Total: 55 minutes          │
└─────────────────────────────┘
```

### 9. Statistics Screen
```
┌─────────────────────────────┐
│  📊 Statistics       [Filter]│
├─────────────────────────────┤
│  This Week                  │
│  ┌───────────────────────┐  │
│  │ ⏱️ 12h 30m studied   │  │
│  │ 📝 8 notes created   │  │
│  │ 📇 150 cards reviewed│  │
│  │ 🔥 7 day streak      │  │
│  └───────────────────────┘  │
│                             │
│  Study Time by Subject      │
│  [Pie Chart]                │
│                             │
│  Study Streak               │
│  [Heat Map Calendar]        │
│                             │
│  Grade Trends               │
│  [Line Graph]               │
│                             │
│  Most Studied: PRM392       │
│  Needs Attention: MATH201   │
└─────────────────────────────┘
```

---

## 🎯 Implementation Phases

### Phase 1: Foundation (Week 1)
- ✅ Project setup with dependencies
- ✅ Database entities and DAOs
- ✅ Navigation structure
- ✅ Subject management (CRUD)
- ✅ Home screen UI

### Phase 2: Notes System (Week 2)
- ✅ Note editor (rich text)
- ✅ Note list with search/filter
- ✅ Folders and organization
- ✅ Tags system
- ✅ Pin/favorite functionality

### Phase 3: Flashcards (Week 3)
- ✅ Deck management
- ✅ Card creation
- ✅ Study mode UI
- ✅ Quiz mode with scoring
- ✅ Spaced repetition algorithm

### Phase 4: Grade Tracking (Week 4)
- ✅ Assignment management
- ✅ Grade calculator
- ✅ GPA calculation
- ✅ What-if calculator
- ✅ Grade statistics

### Phase 5: Study Timer (Week 5)
- ✅ Pomodoro timer implementation
- ✅ Study session tracking
- ✅ Time statistics
- ✅ Subject-based time tracking

### Phase 6: Drawing & Sketching (Week 6)
- ✅ Drawing canvas in notes
- ✅ Annotation tools
- ✅ Save/load sketches
- ✅ Image export

### Phase 7: Quiz System (Week 7)
- ✅ Quiz creation
- ✅ Question types (multiple choice, T/F)
- ✅ Quiz taking UI
- ✅ Results and review
- ✅ Quiz history

### Phase 8: Statistics & Polish (Week 8)
- ✅ Statistics dashboard
- ✅ Charts and graphs
- ✅ Calendar integration
- ✅ Notifications
- ✅ Dark mode
- ✅ Performance optimization

---

## 🔧 Technical Requirements

### Dependencies
```kotlin
// Core
implementation("androidx.core:core-ktx:1.17.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.4")
implementation("androidx.activity:activity-compose:1.11.0")

// Compose
implementation(platform("androidx.compose:compose-bom:2024.09.00"))
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")
implementation("androidx.compose.material:material-icons-extended")

// Navigation
implementation("androidx.navigation:navigation-compose:2.8.5")

// Room Database
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
ksp("androidx.room:room-compiler:2.6.1")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")

// Rich Text Editor (optional)
implementation("com.mohamedrejeb.richeditor:richeditor-compose:1.0.0-rc05")

// Charts
implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

// Date/Time
implementation("com.jakewharton.threetenabp:threetenabp:1.4.6")

// Work Manager (notifications)
implementation("androidx.work:work-runtime-ktx:2.9.0")
```

---

## 🎨 Design Guidelines

### Color Scheme
```kotlin
// Subject Colors
val subjectColors = listOf(
    Color(0xFF6366F1), // Indigo
    Color(0xFFEC4899), // Pink
    Color(0xFF10B981), // Green
    Color(0xFFF59E0B), // Amber
    Color(0xFF8B5CF6), // Purple
    Color(0xFF14B8A6), // Teal
    Color(0xFFEF4444), // Red
    Color(0xFF3B82F6)  // Blue
)

// Grade Colors
val gradeColors = mapOf(
    "A" to Color(0xFF10B981),
    "B" to Color(0xFF3B82F6),
    "C" to Color(0xFFF59E0B),
    "D" to Color(0xFFEF4444),
    "F" to Color(0xFF991B1B)
)
```

---

## 🌟 Advanced Features (Optional)

### 1. Collaboration
- Share notes with classmates
- Collaborative flashcard decks
- Study group scheduling
- Group quiz competitions

### 2. Cloud Sync
- Firebase integration
- Cross-device sync
- Backup and restore
- Web portal access

### 3. AI Features
- Auto-generate flashcards from notes
- Smart quiz generation
- Study recommendation engine
- Predictive grading

### 4. Integrations
- Import from Google Classroom
- Calendar sync
- File attachments (PDF, DOCX)
- LaTeX support for math

### 5. Gamification
- Study streaks with rewards
- Achievement badges
- Leaderboard with friends
- Level up system

---

## 📝 Notes

### Key Concepts from Each Chapter

**Chapter 1**: Android basics, app structure
**Chapter 2**: Event handling, forms, input validation
**Chapter 3**: GPA calculator, grade calculator, timer
**Chapter 5**: Flashcard quiz system, random selection
**Chapter 6**: Timer animation, statistics charts
**Chapter 7**: Note sketching, diagram drawing
**Chapter 8**: Complex database with multiple tables and relationships

---

## ✅ Success Criteria

1. ✅ Store subjects, notes, flashcards, grades persistently
2. ✅ Calculate GPA and grades correctly
3. ✅ Implement spaced repetition algorithm
4. ✅ Track study time accurately
5. ✅ Display meaningful statistics
6. ✅ Support drawing in notes
7. ✅ Generate and grade quizzes
8. ✅ Be useful for real studying
9. ✅ Intuitive and organized UI
10. ✅ Demonstrate all chapter concepts

---

**Good luck building your study companion! 📚✨**

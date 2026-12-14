# 🎓 Uni Attendance Tracker

![Kotlin](https://img.shields.io/badge/KOTLIN-Android-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/ANDROID-API%2024%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Room](https://img.shields.io/badge/ROOM-LOCAL%20DATABASE-4285F4?style=for-the-badge&logo=sqlite&logoColor=white)
![Architecture](https://img.shields.io/badge/ARCHITECTURE-MVVM-6C3CE9?style=for-the-badge)

An Android application designed to help university students **track attendance and monitor eligibility** for each subject. Students can record classes as present or absent, view attendance history, and see their progress toward the 80% attendance requirement.

---

## 🌟 Key Features

- **Subject management** — Add subjects and remove them when no longer needed.
- **Attendance tracking** — Mark each class as present or absent.
- **Attendance overview** — View attended classes, total classes, percentages, and progress for each subject.
- **Eligibility status** — Check whether attendance meets the 80% requirement.
- **Attendance guidance** — See how many consecutive classes you need to attend to reach 80%.
- **Attendance history** — Review records for an individual subject or all subjects.
- **Local storage** — Keep attendance data on the device using Room.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Android application development |
| XML layouts | User interface design |
| View Binding | Accessing views in the interface |
| RecyclerView | Displaying subjects and attendance records |
| Room | Local database |
| ViewModel and LiveData | Managing and observing UI data |
| Coroutines and Flow | Asynchronous operations and data updates |

---

## 🚀 Getting Started

### Prerequisites

- Android Studio
- Android SDK Platform 34
- JDK 17
- An Android device or emulator running **Android 7.0 / API 24** or later
- Internet access for the initial dependency downloads

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/Kavindu379/Uni_Attendance_Tracker.git
   ```

2. Open the project folder in Android Studio.
3. Allow Gradle to sync and download the required dependencies.
4. Select a device or emulator.
5. Run the **app** configuration.

### Build from the command line

On macOS or Linux:

```bash
./gradlew assembleDebug
```

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

---

## 📱 How to Use

1. Tap the **add button** and enter a subject name.
2. Mark each class using the **present** or **absent** button.
3. View your attendance percentage and eligibility on the subject card.
4. Tap a subject to view its attendance history.
5. Use the history button to view records for all subjects.
6. Long-press a subject to delete it and its attendance history.

---

## 📊 Attendance Eligibility

The app uses a fixed **80% attendance threshold**.

- **Eligible:** Attendance is at least 80%.
- **Eligible at risk:** Attendance is at least 80%, but missing the next class would bring it below 80%.
- **Not eligible:** Attendance is below 80%. The app shows how many consecutive classes are needed to reach the threshold.

---

## 📁 Project Structure

```text
Uni_Attendance_Tracker/
├── app/
│   ├── src/main/
│   │   ├── java/com/kavindu/attendance/  # Kotlin source code
│   │   ├── res/                         # Layouts and resources
│   │   └── AndroidManifest.xml          # App configuration
│   └── build.gradle.kts                 # App build configuration
├── gradle/                              # Gradle wrapper and version catalog
├── build.gradle.kts                     # Project build configuration
└── README.md
```

---

## ⚠️ Current Limitations

- Undo changes subject totals but does not remove the corresponding history entry, so totals and history can differ.
- Subject totals and history records are saved separately and can become inconsistent if an operation fails.
- Database upgrades without an explicit migration may delete existing data.
- The attendance requirement is fixed at 80%.
- The included tests are example tests and do not yet cover attendance behavior.

---

## 👤 Author

**Kavindu**

GitHub: [@Kavindu379](https://github.com/Kavindu379)

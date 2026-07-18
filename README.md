# 📊 Custom Dice Grid Application

A comprehensive Android layout demonstration utilizing an advanced, custom-designed `GridView` component. This architecture couples a parent grid framework with individual component row layouts to cleanly display adaptive matrix structures.

## 📱 Features
* **Custom BaseAdapter Layout**: Pairs a main structural layout with a localized child template (`ImageView` + `TextView`) to deliver custom grid mapping.
* **Dual Column Multi-View**: Leverages `android:numColumns="2"` mapped alongside explicit horizontal and vertical layout cell spacing (`16dp`).
* **Optimized Image Scaling**: Features an internal center-scale asset viewport (`android:scaleType="center"`) configured explicitly at `80dp` dimensions for standardized component scaling.

## 🛠 Tech Stack
* **UI Layout Framework**: Android XML (Nested Vertical LinearLayout Structures)
* **View Adapters**: Custom Native GridView Ecosystem
* **Core Languages**: Java / Kotlin (Android Framework API)

## 🏗 Modular Architecture Breakdown
The user interface is broken up into separate, structural layout definitions:

1. **Main Matrix Container (`activity_main.xml`)**:
   * **Title Holder**: A centralized, bold navigation label tracking the functional view space ("Dice Grid View").
   * **Grid View Core (`gridView`)**: Uses a strict `columnWidth` stretch calculation setup to populate structural row items dynamically over matching columns.

2. **Custom Grid Cell Template (`grid_item.xml`)**:
   * **Image Placeholder (`grid_view`)**: An item viewport tracking custom graphics (`@drawable/dice1`) nested explicitly above custom margins.
   * **Label Controller (`grid_text`)**: A typography element mapped at `22dp` scale size tracking semantic text strings ("item 1").

## 🚀 Quick Setup & Deployment
1. Verify that your machine has the necessary Android SDK dependencies active.
2. Clone this specific transformed repository architecture onto your local folder layout.
3. Open or cleanly import the codebase workspace inside your preferred IDE platform.
4. Target execution cycles cleanly toward an available Android Emulator runtime environment.
# LazyColumn – Jetpack Compose

An Android project demonstrating different ways to build and customize dynamic lists using **Kotlin and Jetpack Compose**.

The project explores `LazyColumn` through practical examples, including custom list items, indexed lists, and animated list items.

## ✨ Examples

### 1. CustomList

Demonstrates how to create a customized list using `LazyColumn` and reusable composable items.

- Custom list item layouts.
- Reusable UI components.
- Dynamic list content.
- Custom styling and item arrangements.

### 2. CustomListWithIndex

Demonstrates how to access and display item positions using the indexed `itemsIndexed()` API.

- Access item indices inside list content.
- Display item positions.
- Customize items based on their index.
- Work with indexed collections.

### 3. AnimateCustomList

Demonstrates how to add animations to custom list items using Jetpack Compose animation APIs.

- Animated list item appearance.
- Smooth UI transitions.
- Improved visual feedback.
- Animation integration with custom list components.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Primary programming language |
| Jetpack Compose | Declarative UI development |
| Material 3 | UI components and styling |
| Compose Animation | UI animations and transitions |
| Gradle Kotlin DSL | Build configuration |

## 📚 Key Concepts

### LazyColumn

`LazyColumn` is a vertically scrolling list component that composes and lays out items as needed.

```kotlin
LazyColumn {
    items(itemsList) { item ->
        CustomListItem(item)
    }
}
```

### itemsIndexed()

Use `itemsIndexed()` when you need both the item and its position.

```kotlin
LazyColumn {
    itemsIndexed(itemsList) { index, item ->
        CustomListItem(
            item = item,
            index = index
        )
    }
}
```

### Animated List Items

Jetpack Compose provides animation APIs that can be used to create smoother list interactions and transitions.

For example, `animateItem()` can animate item appearance, disappearance, and movement when supported by the list's item changes.

## 🚀 Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/MagdyDeveloper007/LazyColumn.git
   ```

2. Open the project in Android Studio.
3. Sync the Gradle project.
4. Run the application on an Android device or emulator.
5. Explore the three examples to understand different LazyColumn implementations.

## 🎯 Learning Objectives

- Understanding lazy layouts in Jetpack Compose.
- Creating custom list item components.
- Using `items()` and `itemsIndexed()`.
- Accessing item indices within lazy lists.
- Implementing list item animations.
- Building reusable and maintainable UI components.

## 👨‍💻 Author

**Magdy Mohamed**

Android Developer | Kotlin | Java | Jetpack Compose

- GitHub: [MagdyDeveloper007](https://github.com/MagdyDeveloper007)
- LinkedIn: [Magdy Mohamed](https://www.linkedin.com/in/magdy-mohamed-140060111/)

---

*An educational Android project exploring custom lists, indexed items, and animations using Jetpack Compose.*

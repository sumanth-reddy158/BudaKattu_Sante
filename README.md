# Buda Kattu Sante - Rural Artisan Products App

A beautiful Android application showcasing traditional handcrafted products from rural artisans and tribes. This app connects consumers with authentic, eco-friendly, and culturally significant products.

## 📸 App Screenshots

### Homepage - Product Listing
![Homepage](screenshots/Homepage.jpg)
The main interface showcasing a curated collection of rural artisan products organized by categories (All, Crafts, Jewelry, Food, Music, etc.). Features include:
- Product cards with images and pricing
- MSP (Maximum Selling Price) and discount information
- Quick "View" buttons for product details
- Category filtering for easy navigation

### Product Details Screen
![Product Details](screenshots/photo_2026-05-13_11-50-36.jpg)
Detailed product information page showing:
- Large product image
- Full product specifications
- Pricing information (Selling Price and MSP)
- Category and supplier details
- Comprehensive product description
- "Add to Cart" functionality with easy checkout

### Order Confirmation Screen
![Order Confirmation](screenshots/photo_2026-05-13_11-50-40.jpg)
Success confirmation after placing an order:
- Order placed successfully notification
- Verification checkmark
- Supportive message for tribal artisans
- "Continue Shopping" button to browse more products

## 📱 App Features

- **Product Listing:** Browse through a curated collection of rural artisan products
- **Product Details:** View detailed information about each product including price, description, and seller
- **Category Filtering:** Filter products by category (Crafts, Jewelry, Food, etc.)
- **Seasonal Availability:** Track products by seasonal availability
- **Local Image Support:** Beautiful high-quality product images
- **Shopping Integration:** Direct integration with product sources

## 🏗️ Technical Stack

- **Language:** Kotlin
- **Framework:** Android with Jetpack Compose
- **Architecture:** MVVM Pattern
- **Build System:** Gradle
- **Minimum API Level:** Android 8.0 (API 26)

## 📦 Project Structure

```
rural-apkproject/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/budakattusante/
│   │       │   ├── ProductListing.kt
│   │       │   ├── Screens.kt
│   │       │   ├── MainActivity.kt
│   │       │   └── ...
│   │       └── res/
│   │           ├── drawable/
│   │           ├── values/
│   │           └── ...
│   └── build.gradle.kts
├── gradle/
├── settings.gradle.kts
└── build.gradle.kts
```

## 🚀 Building the Project

### Prerequisites
- Android Studio (Latest Version)
- JDK 11 or higher
- Gradle 8.0+

### Build Steps

1. **Clone/Extract the project:**
   ```bash
   cd rural-apkproject
   ```

2. **Build the APK:**
   ```bash
   ./gradlew clean assembleDebug
   ```

3. **Build Release APK:**
   ```bash
   ./gradlew clean assembleRelease
   ```

4. **Run on emulator/device:**
   ```bash
   ./gradlew installDebug
   ```

## 📱 Installation

### From APK File
The generated APK file can be found at:
- **Debug APK:** `app/build/outputs/apk/debug/app-debug.apk`
- **Release APK:** `app/build/outputs/apk/release/app-release.apk`

To install:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 🎯 Categories Supported

- **Crafts:** Handwoven items, pottery, masks
- **Jewelry:** Necklaces, bracelets, bangles
- **Food:** Organic products, forest harvest items
- **Clothing:** Traditional wear
- **Home:** Household items
- **Kitchen:** Cooking utensils
- **Eco:** Eco-friendly products
- **Music:** Musical instruments
- **Wellness:** Health and wellness products
- **Personal Care:** Self-care items
- **Art:** Paintings and artistic creations
- **Accessories:** Fashion accessories

## 💡 Supporting Rural Artisans

This app is designed to:
- ✨ Preserve traditional craftsmanship
- 🌍 Support sustainable living practices
- 👥 Empower rural communities
- 🎨 Celebrate cultural heritage
- 📈 Provide fair income to artisans

## 📄 License

This project is open source and available under the MIT License.

## 👥 Contributors

- Rural Artisans Community
- Tribal Craft Collective
- Sustainability Advocates

---

**Buda Kattu Sante** - *Celebrating Rural Craftsmanship* 🌾

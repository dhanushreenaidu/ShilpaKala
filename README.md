# 🏛️ Shilpa-Kala Showcase
### *Digital Custodians of Indian Sculptural Heritage*

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-blue.svg?style=flat&logo=kotlin)](https://kotlinlang.org/)
[![Android](https://img.shields.io/badge/Platform-Android%20(API%2026%2B)-green.svg?style=flat&logo=android)](https://developer.android.com/)
[![Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-orange.svg?style=flat&logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
[![Supabase](https://img.shields.io/badge/Backend-Supabase-3ECF8E.svg?style=flat&logo=supabase)](https://supabase.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg?style=flat)](https://opensource.org/licenses/MIT)

---

## 📖 Introduction
**Shilpa-Kala Showcase** is a production-grade mobile ecosystem designed to preserve, promote, and digitize the heritage of traditional Indian sculptors. By bridging the gap between ancient craftsmanship and modern commerce, the platform empowers master artisans (Shilpis) to reach a global audience through a cinematic, high-fidelity digital gallery.

### 🎯 The Challenge
Traditional artisans often lack a professional digital presence, leading to a disconnect between their physical masterpieces and the global art market. Heritage techniques are often undocumented, making it difficult for collectors to appreciate the labor-intensive process of stone, wood, and bronze carving.

### 💡 The Solution
A luxury-themed mobile application that combines:
*   **Proof of Craftsmanship**: Documenting the "Genesis" of each work via WIP timelines.
*   **Direct Access**: WhatsApp-integrated inquiry systems to eliminate intermediaries.
*   **Premium Presentation**: A minimalist, high-end UI that treats every sculpture as a masterpiece.

---

## 🚀 Key Features

### 💎 Masterpiece Gallery
*   **Cinematic Experience**: High-resolution image carousels with immersive detail views.
*   **Intelligent Filtering**: Sort by Material (Stone, Bronze, Wood), Heritage Style, or Region.
*   **Dynamic Search**: Rapid discovery of specific artisans or categories.

### 👨‍🎨 Artisan Studio
*   **Professional Portfolios**: Verified profiles for master artisans showcasing biography and stats.
*   **Genesis Timelines**: A "Story of Creation" tracking sculptures from raw materials to final polish.
*   **Portfolio Management**: Secure artisan dashboard for managing works and tracking inquiries.

### 🔐 Enterprise-Grade Security
*   **Role-Based Access Control (RBAC)**: Distinct permissions for Visitors, Artisans, and Administrators.
*   **Secure Auth**: Multi-factor ready authentication powered by Supabase.
*   **Data Integrity**: Offline-first synchronization using Room and StateFlow.

---

## 📱 Interface Preview

<table style="width: 100%">
  <tr>
    <td align="center" width="33%">
      <img src="https://via.placeholder.com/300x600.png?text=Cinematic+Landing" width="100%"/><br/>
      <b>Cinematic Landing</b>
    </td>
    <td align="center" width="33%">
      <img src="https://via.placeholder.com/300x600.png?text=Heritage+Gallery" width="100%"/><br/>
      <b>Heritage Gallery</b>
    </td>
    <td align="center" width="33%">
      <img src="https://via.placeholder.com/300x600.png?text=Sculpture+Detail" width="100%"/><br/>
      <b>Sculpture Detail</b>
    </td>
  </tr>
  <tr>
    <td align="center" width="33%">
      <img src="https://via.placeholder.com/300x600.png?text=Genesis+Timeline" width="100%"/><br/>
      <b>Genesis Timeline</b>
    </td>
    <td align="center" width="33%">
      <img src="https://via.placeholder.com/300x600.png?text=Artisan+Dashboard" width="100%"/><br/>
      <b>Artisan Dashboard</b>
    </td>
    <td align="center" width="33%">
      <img src="https://via.placeholder.com/300x600.png?text=Premium+Upload" width="100%"/><br/>
      <b>Premium Upload</b>
    </td>
  </tr>
</table>

---

## 🛠️ Technical Architecture

The project adheres to **SOLID** principles and follows the **Clean Architecture** pattern to ensure scalability and maintainability.

### Tech Stack
*   **UI**: Jetpack Compose (Material 3 + MotionLayout)
*   **DI**: Dagger Hilt (Dependency Injection)
*   **Backend**: Supabase (PostgreSQL + GoTrue Auth + Storage)
*   **Local Persistence**: Room Database (Offline-first approach)
*   **Networking**: Ktor / Coil (Image loading)
*   **Async**: Kotlin Coroutines & Flow API

### Package Structure
```text
com.shilpakala.showcase
├── data/
│   ├── local/        # Room entities, DAOs, and Migrations
│   ├── remote/       # Supabase client and API services
│   └── repository/   # Repository implementations (Source of Truth)
├── domain/
│   ├── model/        # Pure Kotlin entities (POJOs)
│   └── repository/   # Abstract repository interfaces
├── ui/
│   ├── components/   # Reusable Atomic UI elements
│   ├── navigation/   # Type-safe navigation logic
│   ├── screens/      # Feature-specific Composables
│   └── theme/        # Design system tokens (Colors, Typography)
└── utils/            # Extension functions and helper classes
```

---

## ⚙️ Configuration & Setup

### 1. Prerequisite
*   Android Studio Hedgehog (2023.1.1) or newer.
*   JDK 17.
*   A Supabase project instance.

### 2. Supabase Integration
Create the following schema in your SQL Editor:

```sql
-- Artisan Profiles
create table artists (
  id uuid primary key default uuid_generate_v4(),
  user_id uuid references auth.users(id),
  name text not null,
  bio text,
  experience_years int,
  photo_url text,
  is_featured boolean default false
);

-- Sculpture Inventory
create table sculptures (
  id uuid primary key default uuid_generate_v4(),
  artist_id uuid references artists(id),
  title text not null,
  price decimal,
  category text,
  images text[], -- Array of URLs
  timeline_stages jsonb, -- WIP stages
  created_at timestamptz default now()
);
```

### 3. Environment Variables
Add your credentials to `local.properties`:
```properties
SUPABASE_URL="https://your-project.supabase.co"
SUPABASE_ANON_KEY="your-anon-key-here"
```

---

## 🔮 Roadmap & Future Scope
- [ ] **Augmented Reality (AR)**: Project 3D scanned sculptures into your living space.
- [ ] **Artisan Education**: Integrated training modules for young apprentices.
- [ ] **Global Marketplace**: Secure cross-border shipping and escrow payments.
- [ ] **AI Search**: Image-based search for identifying sculpture styles.

---

## 🤝 Contribution & License
This project is open for collaboration. Whether you are a developer, designer, or heritage enthusiast, your input is welcome.

**License**: Distributed under the **MIT License**. See `LICENSE` for more information.

---
**Shilpa-Kala Showcase** — *Preserving India's timeless sculptural heritage through modern mobile technology.*

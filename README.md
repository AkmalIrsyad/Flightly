# ✈️ Flightly - Flight Search Android App

**Flightly** adalah aplikasi Android modern untuk pencarian tiket pesawat secara real-time yang terhubung dengan **SerpApi (Google Flights Engine)**. Aplikasi ini dirancang menggunakan **Jetpack Compose (Material 3)**, **Clean Architecture**, **Dagger Hilt**, dan tampilan kartu berbasis **Boarding Pass Ticket**.

---

## 📱 Screenshots

> **Petunjuk Peletakan Screenshot:**
> 1. Buat folder bernama `docs/screenshots/` di dalam direktori utama proyek (`D:/Flightly/docs/screenshots/`).
> 2. Simpan gambar screenshot aplikasi Anda di dalam folder tersebut dengan nama file:
>    - `home_screen.png` (Tampilan utama pencarian bandara)
>    - `airport_sheet.png` (Tampilan modal pencarian bandara)
>    - `flight_results.png` (Tampilan daftar tiket pesawat)

|                  Tampilan Utama                  |                    Pilih Bandara                     |                 Hasil Pencarian Tiket                  |
|:------------------------------------------------:|:----------------------------------------------------:|:------------------------------------------------------:|
| ![Home Screen](docs/screenshots/home_screen.jpg) | ![Airport Sheet](docs/screenshots/airport_sheet.jpg) | ![Flight Results](docs/screenshots/flight_results.jpg) |

---

## ✨ Fitur Utama

- 🛫 **Pencarian Bandara Interaktif**: Pilih bandara asal dan tujuan dengan cepat melalui bottom sheet pencarian bandara.
- 🔄 **Tukar Bandara (Quick Swap)**: Tukar posisi bandara asal dan tujuan dalam satu ketukan tombol.
- 📅 **Tanggal Keberangkatan Fleksibel**: Pilih tanggal penerbangan sesuai rencana perjalanan Anda.
- 🎫 **Tampilan Tiket Boarding Pass**: Desain kartu hasil penerbangan berbentuk tiket pesawat fisik lengkap dengan lekukan *notch perforation*, garis robekan putus-putus, logo maskapai, rute penerbangan, dan rincian harga.
- 🔒 **Aman & Terstruktur**: Penyimpanan SerpAPI Key yang aman di `local.properties` (terenkapsulasi dari git repository).

---

## 🛠️ Tech Stack & Arsitektur

Aplikasi ini menggunakan standar pengembangan Android modern (*Modern Android Development / MAD*):

- **Bahasa**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
- **Arsitektur**: Clean Architecture (Data, Domain, Presentation) + MVVM
- **Dependency Injection**: [Dagger Hilt](https://dagger.dev/hilt/)
- **Networking**: [Retrofit 2](https://square.github.io/retrofit/) & [OkHttp 3](https://square.github.io/okhttp/) (dengan Automatic Interceptor untuk API Key)
- **Asynchronous**: Kotlin Coroutines & `StateFlow` / `UIState`
- **Image Loading**: [Coil Compose](https://coil-kt.github.io/coil/compose/)

---

## 📁 Struktur Proyek

```text
com.hexalomix.flightly/
├── data/
│   ├── local/          # Data lokal bandara (AirportDataSource)
│   ├── remote/         # Retrofit API Service & DTOs (SerpApi Google Flights)
│   └── repository/     # Implementasi FlightRepository
├── di/                 # Dagger Hilt NetworkModule (OkHttp & Retrofit Setup)
├── domain/
│   ├── model/          # Domain Models (Airport, FlightOption)
│   ├── repository/     # FlightRepository Interface
│   └── usecase/        # SearchFlightsUseCase
└── presentation/
    ├── component/      # UI Components (FlightCard Ticket, AirportSearchSheet)
    ├── FlightHomeScreen.kt # Screen Utama
    ├── FlightViewModel.kt  # State Management
    └── FlightUiState.kt    # State UI
```

---

## 🚀 Cara Menjalankan Proyek

### 1. Prasyarat
- **Android Studio** (Ladybug / Jellyfish / Meerkat atau yang lebih baru)
- **JDK 11** atau **JDK 17**
- **SerpApi Key** (Dapatkan gratis di [serpapi.com](https://serpapi.com/))

### 2. Langkah Instalasi

1. **Clone Repository**:
   ```bash
   git clone https://github.com/username/Flightly.git
   cd Flightly
   ```

2. **Tambahkan API Key ke `local.properties`**:
   Buka file `local.properties` di akar proyek dan tambahkan baris berikut:
   ```properties
   SERP_API_KEY=MASUKKAN_API_KEY_SERPAPI_ANDA
   ```

3. **Build & Sync Proyek**:
   - Buka proyek di Android Studio.
   - Jalankan **Sync Project with Gradle Files**.
   - Klik **Run 'app'** untuk menjalankan aplikasi di Emulator atau Perangkat Android.

---

## 📄 Lisensi

Distributed under the MIT License. See `LICENSE` for more information.

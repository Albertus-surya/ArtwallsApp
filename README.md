# ArtWalls - Premium Wallpaper App 

ArtWalls adalah aplikasi Android native yang menyediakan koleksi wallpaper berkualitas tinggi dengan berbagai fitur. Aplikasi ini dibangun menggunakan **Java** dan terintegrasi dengan **Firebase Realtime Database**.

## Fitur 

* **Online Gallery:** Mengambil data wallpaper secara realtime dari Firebase.
* **Wallpaper & Icons:** Mendukung kategori Wallpaper dan Icon packs (Coming Soon).
* **Search & Filter:** Pencarian pintar dan filter kategori (Natural, Aesthetic, Black, dll) yang aman dari crash.
* **Set Wallpaper:** Mengatur gambar langsung ke Home Screen, Lock Screen, atau keduanya.
* **Favorites:** Menyimpan wallpaper kesukaan ke database lokal (SQLite) agar mudah diakses.
* **Deep Link Sharing:** Bagikan wallpaper ke teman via WhatsApp, dan link akan langsung membuka aplikasi ArtWalls di halaman detail gambar tersebut (menggunakan Custom Scheme `artwalls://`).
* **Internet Check:** Deteksi otomatis jika koneksi internet mati.
* **Splash Screen:** Tampilan pembuka yang elegan.

## Teknologi yang Digunakan

* **Bahasa:** Java
* **UI Komponen:** RecyclerView, CardView, BottomNavigationView, ConstraintLayout.
* **Backend:** Firebase Realtime Database.
* **Image Loading:** Glide Library.
* **Local Storage:** SQLite (untuk fitur Favorit).
* **Arsitektur:** MVC Pattern sederhana.

## Screenshots
![Artwalls1](https://github.com/user-attachments/assets/ac2a5d41-3f69-4a38-9f96-56383f10aa3c)
![Artwalls3](https://github.com/user-attachments/assets/79a569cc-2a24-4791-9d6a-911343c58e84)
![Artwalls5](https://github.com/user-attachments/assets/38dc2c19-54b7-48ee-87c3-02aff91792d5)

## Cara Menjalankan Project

1.  **Clone repository ini:**
    ```bash
    git clone [https://github.com/Albertus-surya/ArtwallsApp.git](https://github.com/Albertus-surya/ArtwallsApp.git)
    ```
2.  **Buka di Android Studio.**
3.  **Setup Firebase:**
    * Buat project baru di [Firebase Console](https://console.firebase.google.com/).
    * Tambahkan aplikasi Android dengan package name `com.example.123`.
    * Download `google-services.json` dan letakkan di dalam folder `app/`.
    * Aktifkan **Realtime Database**.
4.  **Isi Database Firebase:**
    Import file JSON atau buat struktur manual seperti di bawah ini.
5.  **Run Aplikasi** di Emulator atau HP fisik.

## Struktur Database (Firebase)

Agar aplikasi berjalan lancar, pastikan struktur JSON di Firebase Realtime Database seperti ini:

```json
{
  "Wallpapers": {
    "01": {
      "title": "Natural Bridge",
      "category": "Natural",
      "image": "[https://link-gambar-anda.com/image1.jpg](https://link-gambar-anda.com/image1.jpg)"
    },
    "02": {
      "title": "Dark Aesthetic",
      "category": "Black",
      "image": "[https://link-gambar-anda.com/image2.jpg](https://link-gambar-anda.com/image2.jpg)"
    }
  },
  "Icons": {
     ...
  }
}

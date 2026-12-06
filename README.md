# Character Manager FX v0.7 — Kelompok 04

Aplikasi **Character Manager** merupakan pengembangan dari versi Swing (v0.6) menjadi aplikasi berbasis **JavaFX dan FXML (v0.7)** dengan menerapkan pola arsitektur **Model-View-Controller (MVC)**.

Proyek ini dikembangkan untuk memenuhi tugas mata kuliah **Java Visual (SIH-6406)**, Program Studi Sistem Informasi, Universitas Prima Indonesia (UNPRI).

## Anggota Kelompok dan Pembagian Peran

| Nama | NIM | Peran | Username GitHub | Branch |
|---|---|---|---|---|
| Rachel Silaban | 253303621203 | Model Manager | [@rachellsilaban](https://github.com/rachellsilaban) | `feature/model` |
| Putri Sumbayak | 253303621223 | View Manager | [@delima210125-max](https://github.com/delima210125-max) | `feature/view` |
| Sola Surbakti | 253303621205 | Controller Manager | [@solavide05](https://github.com/solavide05) | `feature/controller` |

## Teknologi yang Digunakan

- Java 17 (kompatibilitas kompilasi)
- JavaFX 21
- FXML
- Maven
- Visual Studio Code
- Git dan GitHub

## Fitur Aplikasi

- Menambahkan karakter baru.
- Memilih tipe karakter: WARRIOR, MAGE, ARCHER, dan HEALER.
- Mengatur level karakter dalam rentang 1–99.
- Melakukan validasi input karakter.
- Mencegah penambahan nama karakter duplikat.
- Menampilkan daftar karakter dalam bentuk kartu.
- Menampilkan jumlah karakter.
- Menghitung rata-rata level karakter.
- Mengosongkan kembali formulir melalui tombol Reset.

## Persyaratan Sistem

Pastikan perangkat telah memiliki:

1. JDK 17 atau versi lebih baru yang kompatibel.
2. Apache Maven.
3. Koneksi internet saat Maven perlu mengunduh dependensi.

## Cara Menjalankan Aplikasi

**1. Clone repository**

```bash
git clone https://github.com/rachellsilaban/CharacterManager-FX-04.git
```

**2. Masuk ke direktori proyek**

```bash
cd CharacterManager-FX-04
```

**3. Kompilasi proyek**

```bash
mvn clean compile
```

**4. Jalankan aplikasi**

```bash
mvn javafx:run
```

Jika berhasil, jendela aplikasi Character Manager v0.7 akan ditampilkan.

## Struktur Proyek

```text
CharacterManager-FX-04/
│
├── .github/
│   └── pull_request_template.md
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/unpri/charactermanager/
│   │   │       ├── CharacterManagerApp.java
│   │   │       │
│   │   │       ├── model/
│   │   │       │   ├── Character.java
│   │   │       │   ├── CharacterType.java
│   │   │       │   └── CharacterManager.java
│   │   │       │
│   │   │       └── view/
│   │   │           └── CharacterController.java
│   │   │
│   │   └── resources/
│   │       └── com/unpri/charactermanager/view/
│   │           └── CharacterView.fxml
│   │
│   └── test/
│       └── java/
│           └── com/unpri/charactermanager/
│               └── ModelCheck.java
│
├── CONTRACT.md
├── pom.xml
└── README.md
```

## Penerapan Arsitektur MVC

Proyek ini menerapkan tiga lapisan utama:

| Lapisan | Class/File | Tanggung Jawab |
|---|---|---|
| Model | `Character.java` | Merepresentasikan data karakter dan validasi |
| Model | `CharacterType.java` | Mendefinisikan tipe karakter |
| Model | `CharacterManager.java` | Mengelola koleksi dan statistik karakter |
| View | `CharacterView.fxml` | Menampilkan antarmuka aplikasi |
| Controller | `CharacterController.java` | Menghubungkan interaksi pengguna dengan Model |
| Application | `CharacterManagerApp.java` | Menjalankan aplikasi dan menghubungkan FXML dengan Controller |

### Alur Proses Tombol Simpan

```text
Pengguna menekan tombol Simpan
              |
              v
Controller.handleSave()
              |
              v
Membuat objek Character
              |
              v
Model.addCharacter()
              |
              v
Controller.refreshList()
              |
              v
View memperbarui kartu karakter
dan statistik aplikasi
```

## Pengujian Aplikasi

### A. Pengujian Model

Pengujian dilakukan menggunakan `ModelCheck.java`.

Perintah pengujian manual:

```bash
mkdir -p out

javac -d out src/main/java/com/unpri/charactermanager/model/*.java src/test/java/com/unpri/charactermanager/ModelCheck.java

java -cp out com.unpri.charactermanager.ModelCheck
```

Hasil pengujian Model:
- Jumlah pengujian: 8
- Pengujian berhasil: 8
- Pengujian gagal: 0

### B. Pengujian Kompilasi

```bash
mvn clean compile
```

Hasil: `BUILD SUCCESS`.

### C. Tabel Pengujian Aplikasi

| No. | Skenario Pengujian | Hasil yang Diharapkan | Hasil Aktual |
|---|---|---|---|
| 1 | Menambahkan karakter dengan data valid | Karakter berhasil ditambahkan | [Isi hasil] |
| 2 | Nama karakter kosong | Muncul pesan validasi | [Isi hasil] |
| 3 | Tipe karakter belum dipilih | Input ditolak | [Isi hasil] |
| 4 | Level di bawah 1 | Input ditolak | [Isi hasil] |
| 5 | Level di atas 99 | Input ditolak | [Isi hasil] |
| 6 | Menambahkan nama duplikat | Karakter ditolak | [Isi hasil] |
| 7 | Menekan tombol Reset | Formulir dikosongkan | [Isi hasil] |
| 8 | Menambahkan beberapa karakter | Daftar karakter diperbarui | [Isi hasil] |
| 9 | Memeriksa jumlah karakter | Jumlah ditampilkan dengan benar | [Isi hasil] |
| 10 | Memeriksa rata-rata level | Rata-rata ditampilkan dengan benar | [Isi hasil] |

### D. Bukti Independensi Model

Model tidak boleh bergantung pada JavaFX maupun Swing.

Pemeriksaan menggunakan Git Bash:

```bash
grep -rnE "javafx|javax.swing" src/main/java/com/unpri/charactermanager/model
```

Hasil yang diharapkan: tidak ada keluaran yang menunjukkan ketergantungan terhadap JavaFX atau Swing.

## Screenshot Aplikasi

Tambahkan screenshot aktual aplikasi pada folder `docs/` dengan nama berikut:

| Screenshot | Keterangan |
|---|---|
| `docs/01-kosong.png` | Tampilan awal aplikasi tanpa karakter |
| `docs/02-data.png` | Tampilan aplikasi setelah karakter ditambahkan |
| `docs/03-error.png` | Tampilan pesan validasi input |
| `docs/04-scene-builder.png` | Tampilan desain FXML di Scene Builder |

### Tampilan Awal

![Aplikasi kosong](docs/01-kosong.png)

### Tampilan Setelah Data Ditambahkan

![Aplikasi berisi data](docs/02-data.png)

### Validasi Input

![Pesan error validasi](docs/03-error.png)

### Desain FXML

![Scene Builder](docs/04-scene-builder.png)

## Kolaborasi Git

Pengembangan proyek dilakukan secara kolaboratif menggunakan Git dan GitHub.

Setiap anggota mengerjakan lapisan sesuai pembagian tanggung jawab melalui branch masing-masing.

- `feature/model` — Implementasi Model.
- `feature/view` — Implementasi tampilan FXML.
- `feature/controller` — Implementasi Controller dan integrasi aplikasi.

Perubahan digabungkan ke branch `main` melalui Pull Request setelah dilakukan pemeriksaan oleh anggota kelompok.

### Pull Request

| PR | Judul | Tautan |
|---|---|---|
| PR #1 | [Isi judul PR Model] | [Tambahkan URL PR] |
| PR #2 | [Isi judul PR View] | [Tambahkan URL PR] |
| PR #3 | [Isi judul PR Controller] | [Tambahkan URL PR] |

Strategi merge yang digunakan: [Isi strategi merge yang benar-benar digunakan].

## Pembagian Tugas Kelompok

**1. Rachel Silaban — Model Manager**

Bertanggung jawab atas implementasi lapisan Model, meliputi pengelolaan data karakter, tipe karakter, validasi, koleksi karakter, statistik, dan pengujian Model.

**2. Putri Sumbayak — View Manager**

Bertanggung jawab atas pembuatan dan pengelolaan antarmuka aplikasi menggunakan JavaFX FXML, termasuk tata letak, komponen formulir, kartu karakter, dan tampilan statistik.

**3. Sola Surbakti — Controller Manager**

Bertanggung jawab atas implementasi Controller yang menghubungkan interaksi pengguna dengan Model, menangani proses penyimpanan dan reset, serta memperbarui tampilan aplikasi.

## Analisis Individu

Dokumen analisis individu setiap anggota kelompok disimpan dalam Google Docs sesuai ketentuan tugas AP22.

- Rachel Silaban: [Tambahkan link Google Docs]
- Putri Sumbayak: [Tambahkan link Google Docs]
- Sola Surbakti: [Tambahkan link Google Docs]

---

**Universitas Prima Indonesia (UNPRI)**  
Program Studi Sistem Informasi  
Mata Kuliah Java Visual (SIH-6406)  
Character Manager FX v0.7 — Kelompok 04
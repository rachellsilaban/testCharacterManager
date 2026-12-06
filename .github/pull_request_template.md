## Ringkasan

Pull Request ini berisi implementasi Model pada proyek CharacterManager JavaFX v0.7 sebagai bagian dari migrasi aplikasi dari Swing ke JavaFX dengan menerapkan pola arsitektur Model-View-Controller (MVC).

Perubahan yang dilakukan meliputi:

1. **Character.java**
   - Merepresentasikan objek karakter.
   - Mengelola atribut nama, tipe karakter, dan level.
   - Menyediakan getter untuk mengakses informasi karakter.
   - Menerapkan validasi input, termasuk nama kosong, tipe karakter null, dan rentang level 1–99.

2. **CharacterType.java**
   - Menyediakan enum untuk tipe karakter.
   - Mendefinisikan tipe WARRIOR, MAGE, ARCHER, dan HEALER.

3. **CharacterManager.java**
   - Mengelola kumpulan objek Character menggunakan ArrayList.
   - Menambahkan karakter dengan pemeriksaan nama duplikat.
   - Menyediakan pencarian karakter berdasarkan nama.
   - Menyediakan pengambilan seluruh karakter melalui defensive copy.
   - Menghitung jumlah karakter.
   - Memeriksa ketersediaan nama karakter.
   - Menghitung rata-rata level karakter.

4. **ModelCheck.java**
   - Menambahkan pengujian untuk fungsi utama Model.
   - Menguji penambahan karakter, penghitungan jumlah karakter, pencarian, penolakan nama duplikat, perbedaan huruf besar dan kecil, defensive copy, rata-rata level, dan pemeriksaan nama.
   - Seluruh 8 pengujian berhasil dijalankan.

5. **Konsistensi Model**
   - Memastikan pemeriksaan nama menggunakan aturan case-sensitive.
   - Memastikan nama `Arjuna` dan `arjuna` diperlakukan sebagai dua nama berbeda.
   - Memisahkan logika pengelolaan data dari lapisan View dan Controller.

## Peran

**Model Manager**

Bertanggung jawab atas implementasi dan pengelolaan lapisan Model, meliputi:
- `Character.java`
- `CharacterType.java`
- `CharacterManager.java`
- Pengujian Model melalui `ModelCheck.java`

## Cara Menguji

**A. Pengujian kompilasi menggunakan Maven**

Jalankan dari direktori utama proyek:

```bash
mvn compile
```

Hasil yang diharapkan:

```text
BUILD SUCCESS
```

**B. Pengujian Model secara manual**

Kompilasi kelas Model dan pengujian:

```bash
mkdir -p out
javac -d out src/main/java/com/unpri/charactermanager/model/*.java src/test/java/com/unpri/charactermanager/ModelCheck.java
```

Jalankan pengujian:

```bash
java -cp out com.unpri.charactermanager.ModelCheck
```

Hasil yang diharapkan:
- 8 pengujian berhasil.
- 0 pengujian gagal.

## Checklist

- [x] Implementasi kelas Model sesuai tanggung jawab masing-masing.
- [x] Struktur package mengikuti ketentuan proyek.
- [x] Validasi data karakter diterapkan.
- [x] Pengelolaan karakter menggunakan ArrayList.
- [x] Pemeriksaan nama duplikat menggunakan aturan case-sensitive.
- [x] Defensive copy diterapkan pada pengambilan daftar karakter.
- [x] Fungsi pencarian dan statistik Model tersedia.
- [x] Pengujian Model telah dibuat dan berhasil dijalankan.
- [x] Tidak terdapat ketergantungan Model terhadap JavaFX maupun Swing.
- [x] Tidak menempatkan logika bisnis pada lapisan View atau Controller.
- [x] Pesan commit menggunakan format Conventional Commits.
- [x] Perubahan telah ditinjau dan disetujui oleh anggota kelompok.
- [ ] Pull Request siap di-merge ke branch `main`.

## Catatan untuk Reviewer

Mohon melakukan pemeriksaan terhadap implementasi Model, kesesuaian method dengan `CONTRACT.md`, validasi data, serta hasil pengujian sebelum Pull Request disetujui.

Perubahan pada kontrak bersama tidak dilakukan dalam Pull Request ini.
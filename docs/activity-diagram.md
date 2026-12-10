# Activity Diagram - Flow Aplikasi (Soal 3)

Salin blok di bawah ke https://mermaid.live (atau draw.io) untuk diekspor menjadi gambar.

```mermaid
flowchart TD
    A([Start]) --> B[Tampilkan halaman Login]
    B --> C{Klik tombol?}

    C -- Register --> R1[Tampilkan halaman Register]
    R1 --> R2[Isi Fullname, Email, Phone, Gender, Citizenship]
    R2 --> R3[Klik Submit]
    R3 --> R4{Data lengkap?}
    R4 -- Tidak --> R5[Dialog peringatan] --> R2
    R4 -- Ya --> R6["Dialog 'Berhasil ditambahkan' + data user"]
    R6 --> R7[Klik OK] --> B

    C -- Login --> L1[Isi Email dan Password]
    L1 --> L2{Email & password benar?}
    L2 -- Tidak --> L3["Dialog 'Login gagal'"] --> B
    L2 -- Ya --> L4["Dialog 'Data ditemukan' - Selamat datang Asisten Dosen PBO"]
    L4 --> L5[Klik OK]
    L5 --> F1[Tampilkan Form Penilaian Matakuliah PBO]

    F1 --> F2{Pilih aksi}
    F2 -- Save --> F3[Validasi NPM, Nama, Nilai] --> F4[Tambah / update baris tabel] --> F2
    F2 -- Delete --> F5[Hapus baris terpilih] --> F2
    F2 -- "Clear / New" --> F6[Kosongkan form] --> F2
    F2 -- Exit --> Z([End])
```

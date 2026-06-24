-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 21 Jun 2026 pada 13.35
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_counterhp_231011402568`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `produk`
--

CREATE TABLE `produk` (
  `id_produk` int(11) NOT NULL,
  `kode_produk` varchar(20) NOT NULL,
  `nama_produk` varchar(100) NOT NULL,
  `kategori` varchar(50) NOT NULL,
  `stok` int(11) NOT NULL,
  `harga` double NOT NULL,
  `status` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `produk`
--

INSERT INTO `produk` (`id_produk`, `kode_produk`, `nama_produk`, `kategori`, `stok`, `harga`, `status`) VALUES
(1, 'PR001', 'Charger Fast Charging', 'Charger', 10, 85000, 'Tersedia'),
(2, 'PR002', 'Kabel Type C', 'Kabel', 20, 25000, 'Tersedia'),
(3, 'PR003', 'Headset Bluetooth', 'Headset', 8, 150000, 'Tersedia'),
(4, 'PR004', 'LCD Samsung A12', 'LCD', 3, 350000, 'Tersedia'),
(5, 'PR005', 'Baterai Oppo A5', 'Baterai', 5, 120000, 'Tersedia'),
(9, 'PR006', 'Tempered Glass Samsung A15', 'Aksesoris', 10, 25000, 'Tersedia'),
(10, 'PR007', 'Baterai Redmi Note 10', 'Baterai', 5, 180000, 'Tersedia'),
(11, 'PR008', 'Softcase iPhone 15', 'Aksesoris', 12, 50000, 'Tersedia'),
(12, 'PR009', 'Holder HP Motor', 'Aksesoris', 7, 55000, 'Tersedia'),
(13, 'PR010', 'Softcase iPhone 17', 'Aksesoris', 10, 85000, 'Tersedia');

-- --------------------------------------------------------

--
-- Struktur dari tabel `servis`
--

CREATE TABLE `servis` (
  `id_servis` int(11) NOT NULL,
  `kode_servis` varchar(20) NOT NULL,
  `nama_pelanggan` varchar(100) NOT NULL,
  `no_hp` varchar(20) NOT NULL,
  `keluhan` text NOT NULL,
  `biaya` double NOT NULL,
  `status` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `servis`
--

INSERT INTO `servis` (`id_servis`, `kode_servis`, `nama_pelanggan`, `no_hp`, `keluhan`, `biaya`, `status`) VALUES
(8, 'SV001', 'Rafisha', '081287549021', 'Baterai Drop', 150000, 'Selesai'),
(10, 'SV002', 'Rafkha', '089876543245', 'Ganti LCD', 250000, 'Diambil'),
(12, 'SV003', 'Sehun', '081285679032', 'Ganti lensa kamera hp', 200000, 'Batal'),
(14, 'SV004', 'DO', '084567892034', 'HP Mati Total', 300000, 'Diproses'),
(16, 'SV005', 'Suho', '081245789620', 'Baterai Drop', 150000, 'Diambil'),
(17, 'SV006', 'Joshua', '0878654321', 'Ganti LCD', 300000, 'Diproses'),
(18, 'SV007', 'Siti Nur Azizah - 231011402568', '089619732100', 'Baterai Drop', 150000, 'Diambil'),
(19, 'SV008', 'Kai', '089619732122', 'HP Mati Total', 500000, 'Diproses'),
(20, 'SV009', 'Jennie', '089619732123', 'Ganti LCD', 600000, 'Diambil'),
(21, 'SV010', 'Ahyeon', '089619732124', 'Baterai Drop', 200000, 'Selesai');

-- --------------------------------------------------------

--
-- Struktur dari tabel `user`
--

CREATE TABLE `user` (
  `id_user` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `nama_user` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `user`
--

INSERT INTO `user` (`id_user`, `username`, `password`, `nama_user`) VALUES
(1, 'admin', 'admin123', 'Siti Nur Azizah - 231011402568');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `produk`
--
ALTER TABLE `produk`
  ADD PRIMARY KEY (`id_produk`);

--
-- Indeks untuk tabel `servis`
--
ALTER TABLE `servis`
  ADD PRIMARY KEY (`id_servis`);

--
-- Indeks untuk tabel `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`id_user`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `produk`
--
ALTER TABLE `produk`
  MODIFY `id_produk` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT untuk tabel `servis`
--
ALTER TABLE `servis`
  MODIFY `id_servis` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT untuk tabel `user`
--
ALTER TABLE `user`
  MODIFY `id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

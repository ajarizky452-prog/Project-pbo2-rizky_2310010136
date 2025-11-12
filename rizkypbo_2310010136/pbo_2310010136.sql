-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 12 Nov 2025 pada 09.52
-- Versi server: 10.4.28-MariaDB
-- Versi PHP: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pbo_2310010136`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_klien`
--

CREATE TABLE `data_klien` (
  `IDklien` int(11) NOT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `telp` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `alamat` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `data_klien`
--

INSERT INTO `data_klien` (`IDklien`, `nama`, `telp`, `email`, `alamat`) VALUES
(1, 'putu', '08123456789', 'putu@gmail.com', 'new city');

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_order`
--

CREATE TABLE `data_order` (
  `IDorder` varchar(10) NOT NULL,
  `IDklien` varchar(10) DEFAULT NULL,
  `NamaKlien` varchar(100) DEFAULT NULL,
  `IDrumah` varchar(10) DEFAULT NULL,
  `TipeInterior` varchar(50) DEFAULT NULL,
  `HargaDesain` bigint(20) DEFAULT NULL,
  `MetodePembayaran` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `data_order`
--

INSERT INTO `data_order` (`IDorder`, `IDklien`, `NamaKlien`, `IDrumah`, `TipeInterior`, `HargaDesain`, `MetodePembayaran`) VALUES
('001', '001', 'rizky', '001', 'marmer', 50000, 'transfer');

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_portofolio`
--

CREATE TABLE `data_portofolio` (
  `IDportofolio` int(11) NOT NULL,
  `TipeInterior` varchar(50) DEFAULT NULL,
  `WarnaUtama` varchar(30) DEFAULT NULL,
  `desainer` varchar(100) DEFAULT NULL,
  `EmailDesainer` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `data_portofolio`
--

INSERT INTO `data_portofolio` (`IDportofolio`, `TipeInterior`, `WarnaUtama`, `desainer`, `EmailDesainer`) VALUES
(1, 'marmer', 'hitam', 'asbi', 'asbi@gmail.com');

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_rumah`
--

CREATE TABLE `data_rumah` (
  `IDrumah` int(11) NOT NULL,
  `JenisRumah` varchar(50) DEFAULT NULL,
  `JumlahTingkat` int(11) DEFAULT NULL,
  `JumlahRuangan` int(11) DEFAULT NULL,
  `LuasRumah` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `data_rumah`
--

INSERT INTO `data_rumah` (`IDrumah`, `JenisRumah`, `JumlahTingkat`, `JumlahRuangan`, `LuasRumah`) VALUES
(1, 'KPR', 1, 5, 4);

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `data_klien`
--
ALTER TABLE `data_klien`
  ADD PRIMARY KEY (`IDklien`);

--
-- Indeks untuk tabel `data_order`
--
ALTER TABLE `data_order`
  ADD PRIMARY KEY (`IDorder`);

--
-- Indeks untuk tabel `data_portofolio`
--
ALTER TABLE `data_portofolio`
  ADD PRIMARY KEY (`IDportofolio`);

--
-- Indeks untuk tabel `data_rumah`
--
ALTER TABLE `data_rumah`
  ADD PRIMARY KEY (`IDrumah`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `data_klien`
--
ALTER TABLE `data_klien`
  MODIFY `IDklien` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT untuk tabel `data_portofolio`
--
ALTER TABLE `data_portofolio`
  MODIFY `IDportofolio` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT untuk tabel `data_rumah`
--
ALTER TABLE `data_rumah`
  MODIFY `IDrumah` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

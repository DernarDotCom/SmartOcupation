-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 08-01-2026 a las 15:10:56
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `smartocupationdb`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `alquiler`
--

CREATE TABLE `alquiler` (
  `id_alquiler` int(11) NOT NULL,
  `num_exp` int(11) NOT NULL,
  `fecha_ent` date NOT NULL,
  `tiempo_est` date NOT NULL,
  `estado_cobro` varchar(10) NOT NULL,
  `nombre_cliente` varchar(50) NOT NULL,
  `dni_cliente` varchar(9) NOT NULL,
  `tlf_cliente` int(9) NOT NULL,
  `facturacion` double NOT NULL,
  `id_vivienda` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `alquiler`
--

INSERT INTO `alquiler` (`id_alquiler`, `num_exp`, `fecha_ent`, `tiempo_est`, `estado_cobro`, `nombre_cliente`, `dni_cliente`, `tlf_cliente`, `facturacion`, `id_vivienda`) VALUES
(101, 3500, '2025-04-25', '2026-04-26', 'Pagado', 'Carlos García López', '95978942S', 658789456, 6000, 1),
(102, 3501, '2025-03-06', '2026-03-06', 'Pagado', 'María Fernández Sánchez', '95316458F', 632597885, 6240, 2),
(103, 3502, '2025-04-19', '2026-04-19', 'No pagado', 'Javier Martínez Pérez', '93657845D', 653268954, 7200, 3),
(104, 3503, '2025-09-09', '2026-09-09', 'No pagado', 'Laura López Gómez', '95412356C', 611245698, 6720, 4),
(105, 3504, '2025-09-18', '2026-09-18', 'Pagado', 'David Rodríguez Ruiz', '96325412C', 689555245, 6900, 5),
(106, 3505, '2025-01-22', '2026-01-22', 'No pagado', 'Ana González Martín', '98563245S', 639865333, 8400, 6),
(107, 3506, '2025-08-02', '2026-08-02', 'Pagado', 'Sergio Sánchez Díaz', '98546784C', 654875123, 6840, 7),
(108, 3507, '2025-07-23', '2026-07-23', 'Pagado', 'Paula Morales Castro', '92349754C', 659888754, 6072, 8),
(109, 3508, '2025-06-15', '2026-06-15', 'Pagado', 'Alejandro Jiménez Ortiz', '93264578D', 632598455, 6960, 9),
(110, 3509, '2025-12-15', '2026-12-15', 'Pagado', 'Lucía Navarro Herrera', '96438597C', 659632699, 6000, 10);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `vivienda`
--

CREATE TABLE `vivienda` (
  `id_vivienda` int(11) NOT NULL,
  `ubicacion` varchar(100) NOT NULL,
  `metros` double NOT NULL,
  `num_hab` int(11) NOT NULL,
  `banos` int(11) NOT NULL,
  `cod_ref` int(10) NOT NULL,
  `precio_alq` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `vivienda`
--

INSERT INTO `vivienda` (`id_vivienda`, `ubicacion`, `metros`, `num_hab`, `banos`, `cod_ref`, `precio_alq`) VALUES
(1, 'calle Corax 19 3B', 80, 3, 1, 401345, 500),
(2, 'calle Bolter 3 4A', 75, 2, 1, 598762, 520),
(3, 'calle Emperador 5 1B', 90, 3, 1, 687316, 600),
(4, 'calle Astarte 80 5A', 70, 3, 1, 297315, 560),
(5, 'calle Terra 1 2B', 70, 3, 1, 137956, 575),
(6, 'calle Deliverance 19 2A', 85, 4, 2, 237946, 700),
(7, 'calle del Aquila 3 7B', 70, 2, 1, 967345, 570),
(8, 'calle del cuervo 10 2A', 80, 2, 1, 154678, 506),
(9, 'calle sigilo 2 5B', 80, 3, 1, 354976, 580),
(10, 'calle auspex 10 9A', 75, 2, 1, 665974, 500);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `alquiler`
--
ALTER TABLE `alquiler`
  ADD PRIMARY KEY (`id_alquiler`),
  ADD KEY `fk_alquiler_vivienda` (`id_vivienda`);

--
-- Indices de la tabla `vivienda`
--
ALTER TABLE `vivienda`
  ADD PRIMARY KEY (`id_vivienda`);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `alquiler`
--
ALTER TABLE `alquiler`
  ADD CONSTRAINT `fk_alquiler_vivienda` FOREIGN KEY (`id_vivienda`) REFERENCES `vivienda` (`id_vivienda`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

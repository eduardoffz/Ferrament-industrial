-- ============================================================
-- Exercicio 1: Script Estrutural - Tabela tb_ferramenta
-- Sistema de Monitoramento de Ferramental Industrial - SENAI
-- ============================================================

CREATE TABLE IF NOT EXISTS tb_ferramenta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    horas_uso DOUBLE NOT NULL CHECK (horas_uso >= 0),
    vida_util_maxima DOUBLE NOT NULL
);

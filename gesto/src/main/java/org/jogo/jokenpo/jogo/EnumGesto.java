package org.jogo.jokenpo.jogo;


public enum EnumGesto {
    PEDRA, PAPEL, TESOURA;

    public static boolean ehValido(String valor) {
        for (EnumGesto gesto : values()) {
            if (gesto.name().equalsIgnoreCase(valor)) {
                return true;
            }
        }
        return false;
    }

    public static EnumGesto toString(String valor) {
        for (EnumGesto gesto : values()) {
            if (gesto.name().equalsIgnoreCase(valor)) {
                return gesto;
            }
        }
        throw new IllegalArgumentException("Jogada inválida: " + valor);
    }
}

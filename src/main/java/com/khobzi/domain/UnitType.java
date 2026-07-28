package com.khobzi.domain;

public enum UnitType {
    PIECE("Piece"), KG("Kilogram"), GRAM("Gram"), BAG("Bag"),
    BOX("Box"), PACK("Pack"), ROLL("Roll"), LITRE("Litre"),
    ML("Millilitre"), TIN("Tin"), CYLINDER("Cylinder");

    private final String label;
    UnitType(String label) { this.label = label; }
    public String getLabel() { return label; }
}

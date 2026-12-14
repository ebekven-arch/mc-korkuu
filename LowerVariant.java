package com.projekiyamet.entity;

/** Alt şeytan türleri. Her birinin kendi modeli, boyutu, gücü ve mana seviyesi var. */
public enum LowerVariant {
    //      id               hp     hız    hasar kb    takip mana xp  genişlik yükseklik ölçek 4ayak  yumurta rengi (ana, benek)  ilk gün ses perdesi
    IMP     ("imp_demon",     14.0, 0.38,  3.0, 0.0,  36.0,  40,  5, 0.5F, 1.2F, 1.00F, false, 0xC44826, 0xFFEB3C, 2, 1.5F),
    WRETCH  ("wretch_demon",  24.0, 0.36,  4.0, 0.0,  40.0,  50,  8, 0.7F, 1.5F, 1.00F, false, 0x78695A, 0xC8FF3C, 2, 0.9F),
    CRAWLER ("crawler_demon", 28.0, 0.40,  5.0, 0.1,  40.0,  80, 10, 0.9F, 1.0F, 1.00F, true,  0x3C2050, 0xFF28C8, 4, 0.8F),
    LANKY   ("lanky_demon",   22.0, 0.34,  5.0, 0.0,  44.0,  60, 10, 0.6F, 2.3F, 1.10F, false, 0xAAB4BE, 0xF0FAFF, 6, 0.6F),
    GLUTTON ("glutton_demon", 55.0, 0.20,  6.0, 0.6,  36.0,  70, 14, 1.2F, 1.5F, 1.00F, false, 0x788C5A, 0xFF3C28, 9, 0.7F),
    BRUTE   ("brute_demon",   85.0, 0.22,  9.0, 0.8,  40.0, 130, 25, 1.3F, 2.8F, 1.30F, false, 0x6E1418, 0xFFAA00, 12, 0.55F);

    public final String id;
    public final double health, speed, damage, knockbackResist, follow;
    public final int mana, xp;
    public final float width, height, modelScale;
    public final boolean quadruped;
    public final int eggBase, eggSpot;
    public final int minDay;
    public final float pitch;

    LowerVariant(String id, double health, double speed, double damage, double kb, double follow,
                 int mana, int xp, float width, float height, float modelScale, boolean quadruped,
                 int eggBase, int eggSpot, int minDay, float pitch) {
        this.id = id;
        this.health = health;
        this.speed = speed;
        this.damage = damage;
        this.knockbackResist = kb;
        this.follow = follow;
        this.mana = mana;
        this.xp = xp;
        this.width = width;
        this.height = height;
        this.modelScale = modelScale;
        this.quadruped = quadruped;
        this.eggBase = eggBase;
        this.eggSpot = eggSpot;
        this.minDay = minDay;
        this.pitch = pitch;
    }
}

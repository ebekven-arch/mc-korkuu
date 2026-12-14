package com.projekiyamet.entity;

/** Tüm şeytanların ortak işareti. Haçlar ve gümüş kılıç bunu tanır. */
public interface IDemon {
    /** 1 = Alt Şeytan, 2 = Orta Şeytan, 3 = Yüksek Şeytan */
    int getRank();

    /** Gün ilerledikçe şeytanı güçlendirir. */
    void scaleForDay(long day);
}

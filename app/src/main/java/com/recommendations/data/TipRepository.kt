package com.recommendations.data

import com.recommendations.R
import com.recommendations.model.Tip

object TipRepository {
    fun getTips(): List<Tip> = listOf(
        Tip(1, R.string.title_day_1, R.string.desc_day_1, R.drawable.photo_1),
        Tip(2, R.string.title_day_2,  R.string.desc_day_2, R.drawable.photo_2),
        Tip(3, R.string.title_day_3,  R.string.desc_day_3, R.drawable.photo_3),
        Tip(4, R.string.title_day_4,  R.string.desc_day_4, R.drawable.photo_4),
        Tip(5, R.string.title_day_5,  R.string.desc_day_5, R.drawable.photo_5),
        Tip(6, R.string.title_day_6,  R.string.desc_day_6, R.drawable.photo_6),
        Tip(7, R.string.title_day_7,  R.string.desc_day_7, R.drawable.photo_7),
        Tip(8, R.string.title_day_8,  R.string.desc_day_8, R.drawable.photo_8),
        Tip(9, R.string.title_day_9,  R.string.desc_day_9, R.drawable.photo_9),
        Tip(10, R.string.title_day_10,  R.string.desc_day_10, R.drawable.photo_10),
        Tip(11, R.string.title_day_11,  R.string.desc_day_11, R.drawable.photo_11),
        Tip(12, R.string.title_day_12,  R.string.desc_day_12, R.drawable.photo_12),
        Tip(13, R.string.title_day_13,  R.string.desc_day_13, R.drawable.photo_13),
        Tip(14, R.string.title_day_14,  R.string.desc_day_14, R.drawable.photo_14),
        Tip(15, R.string.title_day_15,  R.string.desc_day_15, R.drawable.photo_15),
        Tip(16, R.string.title_day_16,  R.string.desc_day_16, R.drawable.photo_16),
        Tip(17, R.string.title_day_17,  R.string.desc_day_17, R.drawable.photo_17),
        Tip(18, R.string.title_day_18,  R.string.desc_day_18, R.drawable.photo_18),
        Tip(19, R.string.title_day_19, R.string.desc_day_19, R.drawable.photo_19),
        Tip(20, R.string.title_day_20, R.string.desc_day_20, R.drawable.photo_20),
        Tip(21, R.string.title_day_21, R.string.desc_day_21, R.drawable.photo_21),
        Tip(22, R.string.title_day_22,  R.string.desc_day_22, R.drawable.photo_22),
        Tip(23, R.string.title_day_23,  R.string.desc_day_23, R.drawable.photo_23),
        Tip(24, R.string.title_day_24,  R.string.desc_day_24, R.drawable.photo_24),
        Tip(25, R.string.title_day_25,  R.string.desc_day_25, R.drawable.photo_25),
        Tip(26, R.string.title_day_26, R.string.desc_day_26, R.drawable.photo_26),
        Tip(27, R.string.title_day_27,  R.string.desc_day_27, R.drawable.photo_27),
        Tip(28, R.string.title_day_28,  R.string.desc_day_28, R.drawable.photo_28),
        Tip(29, R.string.title_day_29,  R.string.desc_day_29, R.drawable.photo_29),
        Tip(30, R.string.title_day_30,  R.string.desc_day_30, R.drawable.photo_30)
    )
}
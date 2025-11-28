package com.example.myapplication.model

import com.example.myapplication.R

object ProductDataSource {
    val products = listOf(
        Product(
            id = 1,
            title = "Radiant Glow Serum",
            price = 350,
            image = R.drawable.serum,
            tag = "New",
            description = "Lightweight hydrating formula that brightens the skin."
        ),
        Product(
            id = 2,
            title = "Hydrating Face Mask",
            price = 200,
            image = R.drawable.cream,
            tag = "Best Seller",
            description = "Deeply moisturizing mask for dry skin."
        ),
        Product(
            id = 3,
            title = "Beauty of Joseon Matte Sun Stick Mugwort Camelia",
            price = 150,
            image = R.drawable.ecran,
            tag = null,
            description = "Non-greasy sun stick suitable for oily skin."
        ),
        Product(
            id = 4,
            title = "celimax The Vita A Retinal Shot Tightening Booster",
            price = 300,
            image = R.drawable.retinal,
            tag = null,
            description = "Retinal booster for tightening pores and improving elasticity."
        ),
        Product(
            id = 5,
            title = "The Ordinary Glycolic Acid",
            price = 250,
            image = R.drawable.ordinary,
            tag = null,
            description = "Exfoliating toner for clearer, brighter skin."
        ),
        Product(
            id = 6,
            title = "Collagen Night Wrapping Mask",
            price = 250,
            image = R.drawable.mask,
            tag = null,
            description = "Overnight mask to boost collagen production."
        )
    )

    fun getProductById(id: Int): Product? {
        return products.find { it.id == id }
    }
}

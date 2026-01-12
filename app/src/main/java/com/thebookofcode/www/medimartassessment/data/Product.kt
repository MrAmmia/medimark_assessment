package com.thebookofcode.www.medimartassessment.data

import androidx.annotation.DrawableRes
import com.thebookofcode.www.medimartassessment.R


data class Product(
    val id:String,
    val name: String,
    val description: String,
    val category: String,
    val pharmacy: String,
    val purchaseOptions: List<PurchaseOption>
)

data class PurchaseOption(
    val id:String,
    val name: String,
    val description: String,
    val format: String,
    @DrawableRes val logoVector:Int,
    val dosages: List<PurchaseDosage>
)

data class PurchaseDosage(
    val id:String,
    val dosage:String,
    val dosageName: String,
    val dosageDescription: String,
    val isPack: Boolean,
    val unitPerPack: Int? = null,
    val format: String,
    val currency: String,
    val priceString: String,
    val price: Double
)

val _250mgPack = PurchaseDosage(
    id = "250mgPack",
    dosage = "250 mg",
    dosageName = "250 mg Pack",
    dosageDescription = "10 units per pack",
    currency = "RWF",
    priceString = "22.50",
    price = 22.50,
    isPack = true,
    unitPerPack = 10,
    format = "Pack"
)


val _500mgPack10Pcs = PurchaseDosage(
    id = "500mgPack10Pcs",
    dosage = "500 mg",
    dosageName = "500 mg Pack",
    dosageDescription = "10 units per pack",
    currency = "RWF",
    priceString = "31.50",
    price = 31.50,
    isPack = true,
    unitPerPack = 10,
    format = "Pack"
)


val _500mgPack20Pcs = PurchaseDosage(
    id = "500mgPack20Pcs",
    dosage = "500 mg",
    dosageName = "500 mg Pack",
    dosageDescription = "20 units per pack",
    currency = "RWF",
    price = 37.50,
    priceString = "37.50",
    isPack = true,
    unitPerPack = 20,
    format = "Pack"
)

val _250mgSachet = PurchaseDosage(
    id = "250mgSachet",
    dosage = "250 mg",
    dosageName = "250 mg Sachet",
    dosageDescription = "Single Unit",
    currency = "RWF",
    priceString = "2.50",
    price = 2.50,
    isPack = false,
    format = "Sachet"
)


val _500mgSachet = PurchaseDosage(
    id = "500mgSachet",
    dosage = "500 mg",
    dosageName = "500 mg Sachet",
    dosageDescription = "Single Unit",
    currency = "RWF",
    priceString = "3.50",
    price = 3.50,
    isPack = false,
    format = "Sachet"
)
val _250mgStandalone = PurchaseDosage(
    id = "250mgStandalone",
    dosage = "250 mg",
    dosageName = "250 mg Standalone",
    dosageDescription = "Single Unit",
    currency = "RWF",
    priceString = "2.50",
    price = 2.50,
    isPack = false,
    format = "standalone"
)

val pack = PurchaseOption(
    id = "pack",
    name = "Buy Pack",
    description = "Multiple units in one pack",
    format = "Pack",
    logoVector = R.drawable.pack,
    dosages = listOf(_250mgPack, _500mgPack10Pcs, _500mgPack20Pcs)
)


val sachet = PurchaseOption(
    id = "sachet",
    name = "Buy Sachet",
    description = "Individual single units",
    format = "Sachet",
    logoVector = R.drawable.sachet,
    dosages = listOf(_250mgSachet, _500mgSachet)
)


val standalone = PurchaseOption(
    id = "standalone",
    name = "Buy Standalone",
    description = "Standalone product",
    format = "Standalone",
    logoVector = R.drawable.standalone,
    dosages = listOf(_250mgStandalone)
)


val amoxicillin = Product(
    id = "amoxicillin",
    name = "Amoxicillin",
    description = "Antibiotic medication used to treat bacterial infections",
    category = "Antibiotics & Anti-infectives",
    pharmacy = "medimark pharmacy",
    purchaseOptions = listOf(pack, sachet, standalone)
)


package com.pumpcraftstudio.data

import com.pumpcraftstudio.R
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

//Costanti per il prezzo degli avatar negli store
private const val AVATAR_PRICE = 600
private const val FREE = 0

//Avatar disponibili in app, selezionabili al posto della immagine profilo
enum class Avatar(
    @StringRes val avatarName: Int,
    @DrawableRes val image: Int,
    val price: Int = AVATAR_PRICE
){

    //Avatar gratuito
    PUPPY(R.string.avatar_puppy, R.drawable.avatar_puppy, FREE),

    //Avatar acquistabili
    EARPHONES(R.string.avatar_earphones, R.drawable.avatar_earphones),
    TAI_CHI(R.string.avatar_tai_chi, R.drawable.avatar_tai_chi),
    DRINK(R.string.avatar_cold_drink, R.drawable.avatar_cold_drink),
    DOG(R.string.avatar_guide_dog, R.drawable.avatar_guide_dog),
    SKATER(R.string.avatar_skater, R.drawable.avatar_skater),
    CYCLIST(R.string.avatar_cyclist, R.drawable.avatar_cyclist)

}
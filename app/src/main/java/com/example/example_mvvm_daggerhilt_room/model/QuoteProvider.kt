package com.example.example_mvvm_daggerhilt_room.model

class QuoteProvider {

    companion object {

        fun random(): QuoteModel {
            val position = (0..2).random()
            return quote[position]
        }


        val quote = listOf<QuoteModel>(
            QuoteModel(
                quote = "Never give up",
                author = "Elon Musk"
            ),
            QuoteModel(
                quote = "Lo vas a logras!! just do it!!",
                author = "Catalina Pinedo"
            ),
            QuoteModel(
                quote = "Tengo una panzota jaja",
                author = "Naya Pinedo"
            )
        )
    }
}
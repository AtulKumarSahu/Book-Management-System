package com.example.booksmanagementsystem.utills



fun ISBN_Generator(
    publisherCode: Int,
    bookNumber: Int
): String {

    val publisher = publisherCode
        .toString()
        .padStart(4, '0')

    val book = bookNumber
        .toString()
        .padStart(3, '0')

    val first12Digits = "97893$publisher$book"

    val sum = first12Digits.mapIndexed { index, c ->
        val digit = c.digitToInt()

        if (index % 2 == 0)
            digit
        else
            digit * 3
    }.sum()

    val checkDigit = (10 - (sum % 10)) % 10

    return first12Digits + checkDigit
}

object BorrowStatus {
    const val BORROWED = "Borrowed"
    const val RETURNED = "Returned"
}
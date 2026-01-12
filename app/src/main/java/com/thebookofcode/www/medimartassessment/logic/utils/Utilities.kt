package com.thebookofcode.www.medimartassessment.logic.utils

val String.capitalizeFirstChar: String
    get() = if (this.length > 2) this.first().toString()
        .uppercase() + this.substring(1) else this

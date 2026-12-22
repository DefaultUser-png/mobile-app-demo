package com.example.doordashtwo.common

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.lang.Math.ceilDiv

/*
    02:23 // 14.12.2026

    No, no, no, you don't get it. This drives me insane.
    Is it really optimal to 'just read it as BigDecimal', only to convert it back to String
and bash my head against the same issue with 2-digit inconsistencies? I've done it. But there's
a DecimalFormat class, it has to be the one!!!!!!! No, didn't work either. How crazy is it of an
ask to format an Integer as Decimal?
    I am crazy. I live in a digital bubble where people tell you with a straight face to use a Double for
currency representation. I've wasted my entire day trying to setup a server and I failed. My teammates didn't
prepare anything in 11 days. My ignorance left me with nothing but a hurt ego and hand-crafted scat.
    Fuck this. Manual Int to Decimal string conversion.

    02:11 // 15.12.2026
    I should've just vibecoded all this
*/
fun formatDec(integer: Int, digits: Int = 2): String {
    val output: String = integer.toString().padStart(digits + 1, '0')
    val len: Int = output.length
    return output.substring(0, len-digits) + "." + output.substring(len-digits, len)
}

fun applyDiscount(price: Int, discount: Byte): Int {
    return ceilDiv(price * (100-discount), 100)
}
// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.akk.brodue.icons.account_balance_wallet
import com.akk.brodue.icons.apartment
import com.akk.brodue.icons.bolt
import com.akk.brodue.icons.box
import com.akk.brodue.icons.cable
import com.akk.brodue.icons.cottage
import com.akk.brodue.icons.database
import com.akk.brodue.icons.desktop_windows
import com.akk.brodue.icons.directions_car
import com.akk.brodue.icons.electrical_services
import com.akk.brodue.icons.fastfood
import com.akk.brodue.icons.featured_seasonal_and_gifts
import com.akk.brodue.icons.grocery
import com.akk.brodue.icons.important_devices
import com.akk.brodue.icons.laptop_mac
import com.akk.brodue.icons.liquor
import com.akk.brodue.icons.local_gas_station
import com.akk.brodue.icons.mobile
import com.akk.brodue.icons.moped
import com.akk.brodue.icons.motorcycle
import com.akk.brodue.icons.percent
import com.akk.brodue.icons.plumbing
import com.akk.brodue.icons.restaurant
import com.akk.brodue.icons.shopping_cart
import com.akk.brodue.icons.shoppingmode
import com.akk.brodue.icons.storefront
import com.akk.brodue.icons.travel
import com.akk.brodue.icons.travel_luggage_and_bags
import com.akk.brodue.icons.warning
import com.akk.brodue.icons.wifi
import ui.feice.mochi.theme.LocalContentColor

/** An entry-category icon: stable [key] (e.g. "icn-1") mapped to its vector. */

data class CategoryIconInfo(
    val key: String,
    val imageVector: ImageVector,
)

object CategoryIcons {
    val list: List<CategoryIconInfo> = listOf(
        CategoryIconInfo("icn-1", wifi),
        CategoryIconInfo("icn-2", bolt),
        CategoryIconInfo("icn-3", account_balance_wallet),
        CategoryIconInfo("icn-4", box),
        CategoryIconInfo("icn-5", percent),
        CategoryIconInfo("icn-6", restaurant),
        CategoryIconInfo("icn-7", fastfood),
        CategoryIconInfo("icn-8", liquor),
        CategoryIconInfo("icn-9", grocery),
        CategoryIconInfo("icn-10", directions_car),
        CategoryIconInfo("icn-11", motorcycle),
        CategoryIconInfo("icn-12", moped),
        CategoryIconInfo("icn-13", travel),
        CategoryIconInfo("icn-14", shopping_cart),
        CategoryIconInfo("icn-15", shoppingmode),
        CategoryIconInfo("icn-16", storefront),
        CategoryIconInfo("icn-17", featured_seasonal_and_gifts),
        CategoryIconInfo("icn-18", cottage),
        CategoryIconInfo("icn-19", apartment),
        CategoryIconInfo("icn-20", plumbing),
        CategoryIconInfo("icn-21", local_gas_station),
        CategoryIconInfo("icn-22", electrical_services),
        CategoryIconInfo("icn-23", cable),
        CategoryIconInfo("icn-24", important_devices),
        CategoryIconInfo("icn-25", mobile),
        CategoryIconInfo("icn-26", desktop_windows),
        CategoryIconInfo("icn-27", laptop_mac),
        CategoryIconInfo("icn-28", database),
        CategoryIconInfo("icn-29", travel_luggage_and_bags),
        CategoryIconInfo("icn-30", warning),
    )

    fun vectorFor(key: String): ImageVector = list.firstOrNull { it.key == key }?.imageVector ?: box
}

@Composable
fun CategoryIcon(
    key: String,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
    size: Dp = 24.dp,
) {
    Image(
        imageVector = CategoryIcons.vectorFor(key),
        contentDescription = null,
        modifier = modifier.size(size),
        colorFilter = ColorFilter.tint(tint),
    )
}

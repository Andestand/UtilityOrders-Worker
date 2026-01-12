package ru.utilityorders.mobile.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.utilityorders.mobile.R
import ru.utilityorders.mobile.ui.entities.OrderUI
import java.util.UUID

@Composable
fun OrderItem(
    order: OrderUI,
    menuClick: () -> Unit,
    proceedClick: (UUID) -> Unit
) {
    OutlinedCard {
        Header(order.header, menuClick)
        CardItems {
            ListItem(
                icon = painterResource(R.drawable.outline_person_24),
                overline = stringResource(R.string.customers_full_name),
                headline = "order.customer"
            )
            HorizontalDivider()
            ListItem(
                icon = painterResource(R.drawable.outline_payments_24),
                overline = stringResource(R.string.cost_of_work),
                headline = "order.costOfWork"
            )
            HorizontalDivider()
            ListItem(
                icon = painterResource(R.drawable.outline_location_on_24),
                overline = stringResource(R.string.address),
                headline = order.address
            )
            HorizontalDivider()
            ListItem(
                icon = painterResource(R.drawable.outline_location_on_24),
                overline = stringResource(R.string.execution_date),
                headline = order.executionDate.toString()
            )
        }
        Actions { proceedClick(order.id) }
    }
}

@Composable
private fun Header(
    header: String,
    onClick: () -> Unit
) =
    Row(
        Modifier
            .padding(
                start = 16.dp,
                end = 4.dp
            )
            .fillMaxWidth(),
        Arrangement.SpaceBetween,
        Alignment.CenterVertically
    ) {
        Text(
            text = header,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .padding(
                    top = 24.dp,
                    bottom = 24.dp
                )
        )
        IconButton(onClick) {
            Icon(painterResource(R.drawable.outline_more_vert_24), null)
        }
    }

@Composable
private fun CardItems(items: @Composable ColumnScope.() -> Unit) =
    Column(
        modifier = Modifier
            .padding(
                start = 16.dp,
                end = 16.dp,
                bottom = 16.dp
            ),
        content = items
    )

@Composable
private fun Actions(onClick: () -> Unit) =
    Row(
        modifier = Modifier
            .padding(
                start = 16.dp,
                end = 16.dp,
                bottom = 16.dp
            )
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Button(onClick) {
            Text(stringResource(R.string.proceed_to_order))
        }
    }

@Composable
private fun ListItem(
    icon: Painter,
    overline: String,
    headline: String
) =
    ListItem(
        leadingContent = { Icon(icon, null) },
        headlineContent = { Text(headline) },
        overlineContent = { Text(overline) }
    )


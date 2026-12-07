package mohamed.mgd.lazycolumn

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import mohamed.mgd.lazycolumn.model.Person

@Composable
fun CustomItem(
    modifier: Modifier = Modifier,
    person: Person,
    textColor: Color = MaterialTheme.colorScheme.secondary,
    fontSize: TextUnit = MaterialTheme.typography.bodyMedium.fontSize,
    fontWeight: FontWeight = FontWeight.Normal,
    backgroundColor: Color,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .background(backgroundColor)
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(start = 8.dp, end = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    )

    {
        Text(
            text = "${person.age}",
            color = textColor,
            fontSize = fontSize,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = person.firstName,
            color = textColor,
            fontSize = fontSize,
            fontWeight = fontWeight
        )
        Text(
            text = person.lastName,
            color = textColor,
            fontSize = fontSize,
            fontWeight = fontWeight
        )


    }
}
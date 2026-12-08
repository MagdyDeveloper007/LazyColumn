package mohamed.mgd.lazycolumn.ui

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import mohamed.mgd.lazycolumn.CustomItem
import mohamed.mgd.lazycolumn.repo.PersonRepo

private const val TAG = "ShowCustomList"
@Composable
 fun ShowCustomList(modifier: Modifier = Modifier) {
    val personRepo = PersonRepo()
    val getAllData = personRepo.getAllData()

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(all = 18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(
            items = getAllData
        ) { person ->
            CustomItem(
                person = person,
                backgroundColor = MaterialTheme.colorScheme.secondary,
                textColor = Color.White,
                onClick = {
                    Log.d(TAG, "Item ID: ${person.id}")
                }
            )
        }
    }
}
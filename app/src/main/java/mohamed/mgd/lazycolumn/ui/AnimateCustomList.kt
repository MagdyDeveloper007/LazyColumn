package mohamed.mgd.lazycolumn.ui

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import mohamed.mgd.lazycolumn.CustomItem
import mohamed.mgd.lazycolumn.repo.PersonRepo

private const val TAG = "AnimateCustomList"
@Composable
fun AnimateCustomList(modifier: Modifier = Modifier) {
    val personRepo = remember { PersonRepo() }
    var persons by remember { mutableStateOf(personRepo.getAllData()) }

    Column(modifier = modifier.fillMaxSize()) {
        Button(
            onClick = {
                persons = persons.shuffled()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 8.dp)
        ) {
            Text("Shuffle Items")
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(all = 18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(
                items = persons,
                key = { _, person -> person.id }
            ) { index, person ->
                CustomItem(
                    modifier = Modifier.animateItem(),
                    person = person,
                    backgroundColor = MaterialTheme.colorScheme.secondary,
                    textColor = Color.White,
                    onClick = {
                        Log.d(TAG, "Item ID: ${person.id}, Position: $index")
                    }
                )
            }
        }
    }
}
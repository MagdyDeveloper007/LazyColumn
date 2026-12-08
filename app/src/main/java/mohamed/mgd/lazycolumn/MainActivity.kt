package mohamed.mgd.lazycolumn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import mohamed.mgd.lazycolumn.ui.theme.LazyColumnTheme
import mohamed.mgd.lazycolumn.ui.AnimateCustomList
import mohamed.mgd.lazycolumn.ui.ShowCustomList
import mohamed.mgd.lazycolumn.ui.ShowCustomListWithIndex


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LazyColumnTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                ) { innerPadding ->
                    /*   ShowCustomList(
                           modifier = Modifier
                               .padding(innerPadding)
                       )
                       ShowCustomListWithIndex(
                           modifier = Modifier
                               .padding(innerPadding)
                       )*/
                    AnimateCustomList(
                        modifier = Modifier
                            .padding(innerPadding)
                    )

                }
            }
        }
    }
}

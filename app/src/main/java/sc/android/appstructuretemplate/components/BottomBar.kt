package sc.android.appstructuretemplate.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sc.android.appstructuretemplate.navigation.bottomBarItems

@Composable
fun BottomBar(
    currentRoute : String,
    onItemClicked : (String) -> Unit
){
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        bottomBarItems.forEach {item ->

            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = { onItemClicked(item.route) },
                alwaysShowLabel = false,
                label = { Text(item.title, fontSize = 20.sp, fontWeight = FontWeight.SemiBold) },
                icon = {
                    Icon(
                        painter = painterResource(item.bIcon),
                        contentDescription = item.title,
                        modifier = Modifier.size(35.dp)
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.inversePrimary
                ),
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            )

        }
    }
}

package com.example.mealzapp.ui.details

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import coil.compose.rememberImagePainter
import coil.request.ImageRequest
import coil.transform.CircleCropTransformation
import com.example.mealzapp.model.response.MealResponse
import com.example.mealzapp.ui.meals.MealsCategoriesScreen
import com.example.mealzapp.ui.meals.MealsCategoriesViewModel
import com.example.mealzapp.ui.theme.MealzAppTheme
import kotlin.math.min

@Composable
fun MealDetailsScreen(meal: MealResponse?) {
    /*var profilePictureState by remember { mutableStateOf(MealProfileState.Normal) }
    val transition = updateTransition(targetState = profilePictureState, label = "")

    val imageSizeDp by transition.animateDp(targetValueByState = { it.size }, label = "")
    val color by transition.animateColor(targetValueByState = { it.color }, label = "")
    val borderWidth by transition.animateDp(targetValueByState = { it.borderWidth }, label = "")*/
        //now i will do same things with collapsing toolbar
    val scrollState = rememberLazyListState()
    val offset = min(1f,1-(scrollState.firstVisibleItemScrollOffset/600f + scrollState.firstVisibleItemIndex))
    val size by animateDpAsState(targetValue = maxOf(100.dp, 200.dp * offset))

    Surface(color = MaterialTheme.colorScheme.background) {
        Column {
            Surface(shadowElevation = 4.dp) {
                Row (modifier = Modifier.fillMaxWidth()){
                    Card (
                        modifier = Modifier.padding(16.dp),
                        shape = CircleShape,
                        border = BorderStroke(
                            width = 2.dp,
                            color = Color.Green
                        )
                    ){
                        Image(
                            painter = rememberAsyncImagePainter(
                                ImageRequest.Builder(LocalContext.current)
                                    .data(meal?.strMealThumb)
                                    .transformations(CircleCropTransformation())
                                    .build()),
                            contentDescription = null,
                            modifier = Modifier
                                .size(size))

                    }
                    Text(
                        text = meal?.name ?: "default name",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier
                            .padding(16.dp)
                            .align(Alignment.CenterVertically)

                    )
                }
            }
            val dummyContentList = (0..100).map { it.toString() }
            LazyColumn (state = scrollState, modifier = Modifier.fillMaxWidth()){

                    items(dummyContentList){ dummyItem ->
                        Text(text = dummyItem, modifier = Modifier.padding(24.dp))
                    }
            }

           /* Button(onClick = {
                profilePictureState = if (profilePictureState == MealProfileState.Normal)
                    MealProfileState.Expanded
                else
                    MealProfileState.Normal },
                modifier = Modifier.align(Alignment.CenterHorizontally))
            {
                Text("Change State of meal profile picture")

            }*/
        }
    }

}


@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MealzAppTheme {
        MealDetailsScreen(meal = MealResponse("1","name","description","url"))
    }
}

enum class MealProfileState(val color: Color, val size: Dp, val borderWidth: Dp){
    Normal(Color.Green, 120.dp, 8.dp),
    Expanded(Color.Red, 200.dp, 24.dp)
}

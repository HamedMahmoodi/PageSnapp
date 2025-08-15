package ir.hamedmahmoodi.snappproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            SnappUI()
            
        }
    }

    @Preview(
        showBackground = true,
        heightDp = 1000,
        widthDp = 350,
        name = "Snapp"
    )
    @Composable
    private fun SnappUI() {

        Box {

            Column(
                Modifier.verticalScroll(rememberScrollState())
            ) {

                SpacerHeight(40)
                TopItems()
                SpacerHeight(25)
                BannerItem()
                SpacerHeight(30)
                FoodItem()
                SpacerHeight(30)
                BannerItem()
                SpacerHeight(20)

            }

            Box(
                Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                BottomItem()
            }
        }

    }

    @Composable
    private fun SpacerHeight(height: Int) {
        Spacer(Modifier.height(height.dp))
    }

    @Composable
    private fun SpacerWidth(width: Int) {
        Spacer(Modifier.width(width.dp))
    }

    @Composable
    private fun TopItems() {

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CreatorItem(R.drawable.trip, "بلیت سفر")
                SpacerHeight(20)
                CreatorItem(R.drawable.insurance, "بیمه")
                SpacerHeight(20)
                CreatorItem(R.drawable.intercity_cab, "اسنپ بین شهری")
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CreatorItem(R.drawable.hotel, "هتل")
                SpacerHeight(20)
                CreatorItem(R.drawable.shop, "فروشگاه اسنپ")
                SpacerHeight(20)
                CreatorItem(R.drawable.pro, "اسنپ پرو")
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CreatorItem(R.drawable.credit, "سرویس اعتباری")
                SpacerHeight(20)
                CreatorItem(R.drawable.health, "دکتر و دارو")
                SpacerHeight(20)
                CreatorItem(R.drawable.corporate, "پنل سازمانی")
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CreatorItem(R.drawable.moving2, "وانت و کامیون")
                SpacerHeight(20)
                CreatorItem(R.drawable.driver, "ثبت نام رانندگان")
                SpacerHeight(20)
                CreatorItem(R.drawable.investemnt, "سرمایه گذاری")
            }

        }

    }

    @Composable
    private fun CreatorItem(imageId: Int, title: String) {

        Image(
            painter = painterResource(imageId),
            "",
            modifier = Modifier.size(45.dp)
        )

        Text(title, fontSize = 12.sp)

    }

    @Composable
    private fun BannerItem() {

        Surface(
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {

            Image(
                painter = painterResource(R.drawable.banner),
                "",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp),
                contentScale = ContentScale.FillBounds
            )

        }

    }

    @Composable
    private fun FoodItem() {

        Row(
            Modifier
                .fillMaxWidth()
                .padding(end = 8.dp)
                .horizontalScroll(
                    rememberScrollState(),
                    reverseScrolling = true
                )
        ) {

            for (item in 1..6) {

                Surface(
                    Modifier.padding(2.dp),
                    shape = RoundedCornerShape(8.dp),
                    shadowElevation = 6.dp
                ) {

                    Image(
                        painter = painterResource(R.drawable.banana),
                        "",
                        Modifier.size(90.dp)
                    )

                }

                SpacerWidth(10)

            }

        }

    }

    @Composable
    private fun BottomItem() {

        Card(
            Modifier
                .padding(2.dp)
                .width(280.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {

            Row(Modifier
                .padding(vertical = 10.dp)
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly) {

              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                  CreatorItem(R.drawable.bike, "اسنپ باکس")
              }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CreatorItem(R.drawable.super_market, "سوپرمارکت")

                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CreatorItem(R.drawable.food, "غذا")
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CreatorItem(R.drawable.taxi, "اسنپ")
                }

            }

        }

    }

}
package pnm.tigad.app30days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import pnm.tigad.app30days.ui.theme.App30DaysTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App30DaysTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Day30App()
                }

            }
        }
    }
}

data class DayItem(
    val title: String,
    val description: String,
    val imageRes: Int
)

@Composable
fun Day30App() {
    val items = listOf(
        DayItem(
            "Hari 1 — Salad Sayur Segar",
            "Salad ringan berisi selada, tomat, timun, jagung, dan sedikit wortel. Dipadukan dengan dressing lemon rendah kalori, menu ini sangat segar, kaya serat, dan cocok untuk memulai program diet dengan rasa ringan namun mengenyangkan.",
            R.drawable.d1
        ),
        DayItem(
            "Hari 2 — Oatmeal Buah",
            "Oatmeal dimasak dengan susu almond dan diberi topping pisang serta berry. Menu ini memberikan energi stabil, membantu kenyang lebih lama, dan sangat baik untuk kesehatan pencernaan selama program diet.",
            R.drawable.d2
        ),
        DayItem(
            "Hari 3 — Smoothie Hijau",
            "Smoothie dari bayam, alpukat, pisang, dan chia seed menghasilkan minuman kaya nutrisi namun rendah kalori. Cocok untuk sarapan cepat dan membantu tubuh lebih berenergi di pagi hari.",
            R.drawable.d3
        ),
        DayItem(
            "Hari 4 — Ayam Panggang Herbal",
            "Fillet ayam dipanggang dengan bumbu rosemary, lada hitam, dan bawang putih tanpa minyak berlebih. Tinggi protein dan cocok sebagai menu makan siang diet yang gurih namun tetap sehat.",
            R.drawable.d4
        ),
        DayItem(
            "Hari 5 — Tuna Sandwich Wholegrain",
            "Roti gandum diisi tuna, selada, dan tomat memberikan rasa segar dan mengenyangkan. Menu ini mudah dibuat, rendah lemak, dan cocok dikonsumsi saat aktivitas padat.",
            R.drawable.d5
        ),
        DayItem(
            "Hari 6 — Yoghurt Parfait",
            "Yoghurt rendah lemak dipadukan dengan granola rendah gula serta buah segar menciptakan parfait lembut dan crunchy. Ideal sebagai sarapan ataupun camilan sehat.",
            R.drawable.d6
        ),
        DayItem(
            "Hari 7 — Sup Sayur Rendah Kalori",
            "Sup bening berisi wortel, brokoli, dan seledri menghadirkan kehangatan tanpa kalori berlebih. Sangat cocok untuk makan malam ringan yang tetap memberikan nutrisi lengkap.",
            R.drawable.d7
        ),
        DayItem(
            "Hari 8 — Telur Rebus + Sayur Kukus",
            "Dua telur rebus dipadukan dengan brokoli dan wortel kukus sebagai menu tinggi protein dan serat. Sederhana, cepat dibuat, dan mengenyangkan.",
            R.drawable.d8
        ),
        DayItem(
            "Hari 9 — Salmon Kukus Lemon",
            "Salmon kukus dengan perasan lemon dan bawang putih memberikan rasa segar dan ringan. Tinggi omega-3 sehingga baik untuk jantung dan diet jangka panjang.",
            R.drawable.d9
        ),
        DayItem(
            "Hari 10 — Overnight Oat",
            "Oat direndam semalaman dengan susu rendah lemak dan chia seed menghasilkan tekstur lembut dan creamy. Praktis untuk dibawa sebagai sarapan cepat saat pagi sibuk.",
            R.drawable.d10
        ),
        DayItem(
            "Hari 11 — Tahu Tumis Sayur",
            "Tahu rendah kalori ditumis ringan bersama paprika, kacang panjang, dan bayam. Rasanya gurih alami dan sangat cocok sebagai menu makan malam sehat.",
            R.drawable.d11
        ),
        DayItem(
            "Hari 12 — Nasi Merah + Ayam Rebus",
            "Nasi merah yang kaya serat dipadukan dengan ayam rebus menghasilkan menu sederhana namun penuh nutrisi. Sangat baik untuk menjaga energi tanpa meningkatkan kalori.",
            R.drawable.d12
        ),
        DayItem(
            "Hari 13 — Smoothie Berry",
            "Campuran strawberry dan blueberry menghasilkan smoothie berwarna cerah yang kaya antioksidan. Rasanya manis alami dan ideal sebagai pengganti minuman manis.",
            R.drawable.d13
        ),
        DayItem(
            "Hari 14 — Omelet Sayur",
            "Omelet telur dengan tambahan paprika, jamur, dan bayam menjadikan menu sarapan yang tinggi protein namun tetap ringan. Cocok untuk menjaga energi pagi hari.",
            R.drawable.d14
        ),
        DayItem(
            "Hari 15 — Buah Potong Mix",
            "Campuran buah seperti apel, pepaya, anggur, dan melon memberi rasa manis alami tanpa tambahan gula. Ideal sebagai camilan sehat kapan saja.",
            R.drawable.d15
        ),
        DayItem(
            "Hari 16 — Chicken Salad",
            "Magnesium tinggi dari selada dipadu dengan ayam panggang rendah lemak dan dressing lemon menjadikan salad ini lezat dan sangat mengenyangkan tanpa banyak kalori.",
            R.drawable.d16
        ),
        DayItem(
            "Hari 17 — Sup Tomat Diet",
            "Sup tomat halus dengan bawang putih dan basil menghadirkan rasa segar dan hangat. Rendah kalori dan cocok untuk menu malam hari.",
            R.drawable.d17
        ),
        DayItem(
            "Hari 18 — Chia Seed Pudding",
            "Chia direndam dalam susu almond semalaman menghasilkan pudding sehat yang kaya serat. Ditambah madu sedikit membuatnya manis alami.",
            R.drawable.d18
        ),
        DayItem(
            "Hari 19 — Tofu Scramble",
            "Tahu dihancurkan dan dimasak menyerupai telur orak-arik. Bumbunya ringan namun tetap gurih, cocok untuk vegan atau diet rendah kalori.",
            R.drawable.d19
        ),
        DayItem(
            "Hari 20 — Avocado Toast Wholegrain",
            "Roti gandum panggang diberi alpukat yang dilumat halus dan taburan lada hitam. Mengenyangkan, sehat, dan tinggi lemak baik.",
            R.drawable.d20
        ),
        DayItem(
            "Hari 21 — Pasta Gandum + Sayur",
            "Pasta whole wheat dimasak dengan minyak zaitun sedikit, bawang putih, dan brokoli. Rendah kalori namun tetap kaya rasa.",
            R.drawable.d21
        ),
        DayItem(
            "Hari 22 — Salad QuinoaJus",
            "Quinoa yang kaya protein nabati dicampur mentimun, tomat, dan paprika. Menu ini lengkap, ringan, dan memberi energi tahan lama.",
            R.drawable.d22
        ),
        DayItem(
            "Hari 23 — Brokoli Panggang",
            "Brokoli dipanggang dengan sedikit olive oil hingga tepinya renyah. Menu ini sangat tinggi serat dan cocok sebagai lauk diet atau camilan gurih.",
            R.drawable.d23
        ),
        DayItem(
            "Hari 24 — Smoothie Pisang–Kacang",
            "Smoothie dari pisang, sedikit selai kacang, dan susu rendah lemak menghadirkan rasa creamy namun tetap ringan. Cocok sebagai pengganti sarapan cepat.",
            R.drawable.d24
        ),
        DayItem(
            "Hari 25 — Udang KukusGreek Yogurt + Madu",
            "Udang kukus dengan bawang putih memberikan rasa gurih alami tanpa minyak. Tinggi protein dan rendah lemak, cocok untuk makan siang diet.",
            R.drawable.d25
        ),
        DayItem(
            "Hari 26 — Buah Sehat (Tanpa Gula)",
            "Jus segar dari perpaduan jeruk, apel, dan wortel yang diblender tanpa tambahan gula. Menu ini kaya vitamin, menyegarkan, dan sangat cocok untuk diet karena bahannya sederhana serta mudah ditemukan.",
            R.drawable.d26
        ),
        DayItem(
            "Hari 27 — Ayam Rebus Lemon",
            "Ayam rebus dengan rasa lemon ringan membuat menu ini tidak membosankan. Sangat rendah minyak dan cocok untuk program turun berat badan.",
            R.drawable.d27
        ),
        DayItem(
            "Hari 28 — Sup Ayam Diet",
            "Sup ayam tanpa kulit dengan wortel, seledri, dan bawang menciptakan kuah bening yang hangat dan rendah kalori. Cocok dikonsumsi malam hari.",
            R.drawable.d28
        ),
        DayItem(
            "Hari 29 — Greek Yogurt + Madu",
            "Greek yoghurt tinggi protein ditambah sedikit madu sebagai pemanis alami. Mengenyangkan meski porsi kecil.",
            R.drawable.d29
        ),
        DayItem(
            "Hari 30 — Salmon Salad Bowl",
            "Salmon panggang dipadukan dengan selada, alpukat, dan telur rebus. Menu lengkap dengan protein, serat, dan lemak sehat sebagai penutup program diet 30 hari.",
            R.drawable.d30
        )
    )

    LazyColumn(
        modifier = Modifier.padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items) { item ->
            DayCard(item)
        }
    }
}

@Composable
fun DayCard(item: DayItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row {
            Image(
                painter = painterResource(item.imageRes),
                contentDescription = item.title,
                modifier = Modifier
                    .width(120.dp)
                    .height(120.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
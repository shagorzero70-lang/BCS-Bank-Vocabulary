
package com.bcsbank.vocabulary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Word(
    val word: String,
    val pronunciation: String,
    val meaning: String,
    val example: String,
    val translation: String,
    val trick: String
)

private val words = listOf(
    Word("Abase", "আ-বে স", "অবমানিত করা",
        "He refused to abase himself.",
        "সে নিজেকে অপমানিত করতে অস্বীকার করল।",
        "Base মানে নিচু—মর্যাদা নিচে নামানো।"),
    Word("Abash", "আ-ব্যাশ", "লজ্জিত করা",
        "His mistake did not abash him.",
        "তার ভুল তাকে লজ্জিত করতে পারেনি।",
        "Abash মানে কাউকে বিব্রত করা।"),
    Word("Abate", "আ-বে ট", "কমে যাওয়া",
        "The storm began to abate.",
        "ঝড়টি কমতে শুরু করল।",
        "Abate মানে তীব্রতা কমা।"),
    Word("Abdicate", "অ্যাব-ডি-কেট", "ক্ষমতা ত্যাগ করা",
        "The king decided to abdicate.",
        "রাজা ক্ষমতা ত্যাগ করার সিদ্ধান্ত নিলেন।",
        "রাজা সিংহাসন ছেড়ে দিলে abdicate।"),
    Word("Aberration", "অ্যা-বে-রে-শন", "বিচ্যুতি; অস্বাভাবিকতা",
        "This error was an aberration.",
        "এই ভুলটি ছিল অস্বাভাবিক বিচ্যুতি।",
        "স্বাভাবিক ধারা থেকে সরে যাওয়া।"),
    Word("Abet", "আ-বে ট", "অন্যায় কাজে সহায়তা করা",
        "He was accused of aiding and abetting the crime.",
        "অপরাধে সহায়তার অভিযোগ তার বিরুদ্ধে আনা হয়েছিল।",
        "Abet মানে অন্যায় কাজে সাহায্য করা।")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                VocabularyApp()
            }
        }
    }
}

@Composable
fun VocabularyApp() {
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<Word?>(null) }

    val filtered = words.filter {
        it.word.contains(query, ignoreCase = true) ||
        it.meaning.contains(query, ignoreCase = true) ||
        it.pronunciation.contains(query, ignoreCase = true)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF4F7FC)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "BCS BANK VOCABULARY",
                    fontSize = 25.sp,
                    color = Color(0xFF123C70)
                )
                Text("শিখুন • অনুশীলন করুন • মনে রাখুন")
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF123C70)
                    ),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text(
                            "আপনার Vocabulary যাত্রা",
                            color = Color.White,
                            fontSize = 20.sp
                        )
                        Text("আজ ১৫টি শব্দ শেখার লক্ষ্য রাখুন", color = Color.White)
                        Text(
                            "নমুনা শব্দ: ${words.size}টি",
                            color = Color(0xFFFFD166)
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("শব্দ, উচ্চারণ বা বাংলা অর্থ খুঁজুন") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

            if (selected != null) {
                item {
                    Button(onClick = { selected = null }) {
                        Text("← সব শব্দে ফিরে যান")
                    }
                }
                item {
                    WordDetail(selected!!)
                }
            } else {
                items(filtered) { word ->
                    Card(
                        onClick = { selected = word },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                word.word,
                                fontSize = 22.sp,
                                color = Color(0xFF123C70)
                            )
                            Text("উচ্চারণ: ${word.pronunciation}")
                            Text("বাংলা অর্থ: ${word.meaning}")
                            Text(
                                "বিস্তারিত দেখতে চাপ দিন",
                                color = Color(0xFF287D56)
                            )
                        }
                    }
                }

                if (filtered.isEmpty()) {
                    item { Text("কোনো শব্দ পাওয়া যায়নি।") }
                }
            }
        }
    }
}

@Composable
fun WordDetail(word: Word) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(word.word, fontSize = 28.sp, color = Color(0xFF123C70))
            Text("উচ্চারণ: ${word.pronunciation}")
            Text("বাংলা অর্থ: ${word.meaning}", fontSize = 18.sp)
            HorizontalDivider()
            Text("English Example", fontSize = 18.sp)
            Text(word.example)
            Text("বাংলা অনুবাদ", fontSize = 18.sp)
            Text(word.translation)
            HorizontalDivider()
            Text("মনে রাখার কৌশল", fontSize = 18.sp)
            Text(word.trick)
        }
    }
}

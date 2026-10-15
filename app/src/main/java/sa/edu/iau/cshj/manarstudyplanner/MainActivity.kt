package sa.edu.iau.cshj.manarstudyplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import sa.edu.iau.cshj.manarstudyplanner.ui.theme.ManarStudyPlannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ManarStudyPlannerTheme {
                StudyPlannerApp()
            }
        }
    }
}
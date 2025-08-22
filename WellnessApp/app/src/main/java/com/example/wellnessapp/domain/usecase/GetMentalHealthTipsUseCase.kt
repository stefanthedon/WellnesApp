package com.example.wellnessapp.domain.usecase

import com.example.wellnessapp.domain.model.MentalHealthTip

class GetMentalHealthTipsUseCase {
    operator fun invoke(): List<MentalHealthTip> {
        return listOf(
            MentalHealthTip("1", "Deep Breathing", "Practice 4-7-8 breathing technique", "Anxiety", "🫁"),
            MentalHealthTip("2", "Mindful Walking", "Take a 10-minute mindful walk", "Stress", "🚶"),
            MentalHealthTip("3", "Gratitude Journal", "Write 3 things you're grateful for", "Depression", "📝"),
            MentalHealthTip("4", "Progressive Relaxation", "Tense and relax muscle groups", "Sleep", "😴"),
            MentalHealthTip("5", "Meditation", "5-minute guided meditation", "Focus", "🧘"),
            MentalHealthTip("6", "Social Connection", "Call a friend or family member", "Loneliness", "📞")
        )
    }
}
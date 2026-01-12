package com.ai.learning.quiz.game.english.learning.utils.lists

import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.model_classes.GrammarQuizModel

object GrammarQuizLists {

     val numberQuizList = listOf(
        GrammarQuizModel(
            questionText = "The item costs \$______.",
            imageResId = R.drawable.cost,
            options = listOf("25", "50", "100", "200"),
            correctAnswer = "50"
        ),
        GrammarQuizModel(
            questionText = "A ______ is used to show proof of purchase.",
            imageResId = R.drawable.purchase,
            options = listOf("receipt", "invoice", "note", "coupon"),
            correctAnswer = "receipt"
        ),
        GrammarQuizModel(
            questionText = "The ______ rate tells how much one currency is worth compared to another.",
            imageResId = R.drawable.accounts,
            options = listOf("conversion", "interest","exchange", "value"),
            correctAnswer = "exchange"
        ),
        GrammarQuizModel(
            questionText = "I need a ______ to borrow money from the bank.",
            imageResId = R.drawable.bank,
            options = listOf("grant","loan", "deposit", "credit"),
            correctAnswer = "loan"
        ),
        GrammarQuizModel(
            questionText = "A ______ is an amount you save when something is on sale.",
            imageResId = R.drawable.discoount,
            options = listOf("price cut", "rebate", "offer","discount"),
            correctAnswer = "discount"
        )
    )

     val travelQuizList = listOf(
        GrammarQuizModel(
            questionText = "Turn ______ at the traffic light.",
            imageResId = R.drawable.traffic_liight,
            options = listOf("right", "straight", "back","left"),
            correctAnswer = "left"
        ),
        GrammarQuizModel(
            questionText = "The airport is ______ kilometers from here.",
            imageResId = R.drawable.airport,
            options = listOf("10","5", "20", "50"),
            correctAnswer = "10"
        ),
        GrammarQuizModel(
            questionText = "I need a ______ to board the train.",
            imageResId = R.drawable.train_station,
            options = listOf("pass", "ticket", "license", "receipt"),
            correctAnswer = "ticket"
        ),
        GrammarQuizModel(
            questionText = "Can you show me the way on the ______?",
            imageResId = R.drawable.direction,
            options = listOf("brochure", "schedule", "paper","map"),
            correctAnswer = "map"
        ),
        GrammarQuizModel(
            questionText = "The ______ is the place where planes take off and land.",
            imageResId = R.drawable.airport_01,
            options = listOf("airport", "runway","airport","station"),
            correctAnswer = "airport"
        ),
    )

    val greetingQuizList = listOf(
        GrammarQuizModel(
            questionText = "______ morning! How are you?",
            imageResId = R.drawable.morning,
            options = listOf("Happy", "Good", "Early", "Wonderful"),
            correctAnswer = "Good"
        ),
        GrammarQuizModel(
            questionText = "When leaving, you can say ______.",
            imageResId = R.drawable.goodbye,
            options = listOf("goodbye","hello", "cheers", "see"),
            correctAnswer = "goodbye"
        ),
        GrammarQuizModel(
            questionText = "It’s nice to ______ you.",
            imageResId = R.drawable.meet,
            options = listOf("greet", "talk", "see","meet"),
            correctAnswer = "meet"
        ),
        GrammarQuizModel(
            questionText = "\"What’s ______?\" is a casual way to ask how someone is doing.",
            imageResId = R.drawable.whatsup,
            options = listOf("up","happening", "new", "next"),
            correctAnswer = "up"
        ),
        GrammarQuizModel(
            questionText = "______ care and have a good day!",
            imageResId = R.drawable.goodday,
            options = listOf("Handle", "Give", "Leave","Take"),
            correctAnswer = "Take"
        )
    )

    val expressionQuizList = listOf(
        GrammarQuizModel(
            questionText = "______ you help me find this address?",
            imageResId = R.drawable.help,
            options = listOf("Can","May", "Should", "Would"),
            correctAnswer = "Can"
        ),
        GrammarQuizModel(
            questionText = "I don’t ______ what this word means.",
            imageResId = R.drawable.meaning,
            options = listOf("believe", "remember", "mean","know"),
            correctAnswer = "know"
        ),
        GrammarQuizModel(
            questionText = "\"What ______ is it now?\"",
            imageResId = R.drawable.time,
            options = listOf("hour", "moment","time","period"),
            correctAnswer = "time"
        ),
        GrammarQuizModel(
            questionText = "Please ______ me to the nearest bus stop.",
            imageResId = R.drawable.bus_stop,
            options = listOf("guide","show", "direct", "take"),
            correctAnswer = "guide"
        ),
        GrammarQuizModel(
            questionText = "When you don’t understand something, you can say, \"I don’t ______.\"",
            imageResId = R.drawable.understand,
            options = listOf("agree", "understand", "follow", "care"),
            correctAnswer = "understand"
        )
    )

    val locationQuizList = listOf(
        GrammarQuizModel(
            questionText = "The park is ______ this area.",
            imageResId = R.drawable.park,
            options = listOf("within", "beside", "around","near"),
            correctAnswer = "near"
        ),
        GrammarQuizModel(
            questionText = "Go ______ for two blocks, then turn left.",
            imageResId = R.drawable.way,
            options = listOf("straight", "forward", "back", "across"),
            correctAnswer = "straight"
        ),
        GrammarQuizModel(
            questionText = "The restaurant is ______ kilometers away.",
            imageResId = R.drawable.restaurant,
            options = listOf("2","15","5","20"),
            correctAnswer = "5"
        ),
        GrammarQuizModel(
            questionText = "Head ______ for 1 mile to find the lake.",
            imageResId = R.drawable.lake,
            options = listOf("north", "east", "west","south"),
            correctAnswer = "south"
        ),
        GrammarQuizModel(
            questionText = "The museum is located in the ______ of the city.",
            imageResId = R.drawable.museum,
            options = listOf("outskirts", "center", "corner", "edge"),
            correctAnswer = "center"
        )
    )

    val phoneNumberQuizList = listOf(
        GrammarQuizModel(
            questionText = "What’s your ______ number?",
            imageResId = R.drawable.phone_number,
            options = listOf("mobile", "contact", "phone", "service"),
            correctAnswer = "phone"
        ),
        GrammarQuizModel(
            questionText = "I’ll send you a ______ message.",
            imageResId = R.drawable.text_message,
            options = listOf("email", "text", "chat", "voice"),
            correctAnswer = "text"
        ),
        GrammarQuizModel(
            questionText = "The ______ is down; we need to restart it.",
            imageResId = R.drawable.wifi,
            options = listOf("router", "Wi-Fi", "signal","server"),
            correctAnswer = "server"
        ),
        GrammarQuizModel(
            questionText = "Can I connect to the ______ network here?",
            imageResId = R.drawable.router,
            options = listOf("Wi-Fi","internet", "cellular", "hotspot"),
            correctAnswer = "Wi-Fi"
        ),
        GrammarQuizModel(
            questionText = "Please check your ______ for the new message.",
            imageResId = R.drawable.inbox,
            options = listOf("mailbox", "inbox", "chat", "phone"),
            correctAnswer = "inbox"
        )
    )

    val timeQuizList = listOf(
        GrammarQuizModel(
            questionText = "What ______ is it right now?",
            imageResId = R.drawable.time__01_,
            options = listOf("hour", "minute", "date","time"),
            correctAnswer = "time"
        ),
        GrammarQuizModel(
            questionText = "A week has ______ days.",
            imageResId = R.drawable.week,
            options = listOf("seven","five", "six", "eight"),
            correctAnswer = "seven"
        ),
        GrammarQuizModel(
            questionText = "We’ll meet in the ______ at 3:00 PM.",
            imageResId = R.drawable.afternoon,
            options = listOf("evening", "morning","afternoon","night"),
            correctAnswer = "afternoon"
        ),
        GrammarQuizModel(
            questionText = "There are 12 ______ in a year.",
            imageResId = R.drawable.months,
            options = listOf("months","weeks", "days", "seasons"),
            correctAnswer = "months"
        ),
        GrammarQuizModel(
            questionText = "Midnight is the ______ hour of the day.",
            imageResId = R.drawable.midnight,
            options = listOf("last", "first", "middle", "quietest"),
            correctAnswer = "first"
        )
    )

    val friendshipQuizList = listOf(
        GrammarQuizModel(
            questionText = "Let’s ______ out this weekend.",
            imageResId = R.drawable.hangout,
            options = listOf("chill", "hang", "go", "work"),
            correctAnswer = "hang"
        ),
        GrammarQuizModel(
            questionText = "Always treat your friends with ______.",
            imageResId = R.drawable.kindness,
            options = listOf("kindness","honesty", "humor", "respect"),
            correctAnswer = "kindness"
        ),
        GrammarQuizModel(
            questionText = "Building ______ is important in any friendship.",
            imageResId = R.drawable.trust,
            options = listOf("confidence", "experience", "support","trust"),
            correctAnswer = "trust"
        ),
        GrammarQuizModel(
            questionText = "It’s fun to ______ time with friends.",
            imageResId = R.drawable.spending_time,
            options = listOf("spend", "pass", "make", "play"),
            correctAnswer = "spend"
        ),
        GrammarQuizModel(
            questionText = "Can I ______ your group for this activity?",
            imageResId = R.drawable.activities,
            options = listOf("add","join","follow", "lead"),
            correctAnswer = "join"
        )
    )

    val shoppingQuizList = listOf(
        GrammarQuizModel(
            questionText = "How ______ is this item?",
            imageResId = R.drawable.item,
            options = listOf("many", "much", "price", "value"),
            correctAnswer = "much"
        ),
        GrammarQuizModel(
            questionText = "I need a ______ to pay at the counter.",
            imageResId = R.drawable.counter,
            options = listOf("receipt", "slip", "token", "card"),
            correctAnswer = "receipt"
        ),
        GrammarQuizModel(
            questionText = "Is this product ______ sale?",
            imageResId = R.drawable.sale,
            options = listOf("for", "in", "with","on"),
            correctAnswer = "on"
        ),
        GrammarQuizModel(
            questionText = "Can I pay with ______ or card?",
            imageResId = R.drawable.cash,
            options = listOf("cash","coins","token", "bill"),
            correctAnswer = "cash"
        ),
        GrammarQuizModel(
            questionText = "The ______ cost includes tax.",
            imageResId = R.drawable.cost_01,
            options = listOf("full", "net", "gross","total"),
            correctAnswer = "total"
        )
    )


}
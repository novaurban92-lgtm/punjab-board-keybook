package com.example.data

object PastPapersData {
    val papers: List<PastPaper> = listOf(
        PastPaper(
            id = "pp_9_math_lhr_2024",
            boardClass = BoardClass.CLASS_9,
            subjectId = "c9_math",
            subjectName = "Mathematics",
            boardName = "BISE Lahore",
            year = 2024,
            sessionGroup = "Group I (Morning)",
            totalMarks = 75,
            objectiveMcqs = listOf(
                McqItem(
                    id = "pp_9_math_2024_m1",
                    question = "If A = [ 2  3 ; 1  4 ], then |A| is:",
                    options = listOf("5", "11", "8", "-5"),
                    correctIndex = 0,
                    explanation = "|A| = (2)(4) - (3)(1) = 8 - 3 = 5.",
                    isImportant = true,
                    pastPaperTag = "BISE Lahore 2024"
                ),
                McqItem(
                    id = "pp_9_math_2024_m2",
                    question = "The value of log₁₀(100) is:",
                    options = listOf("1", "2", "10", "0"),
                    correctIndex = 1,
                    explanation = "10² = 100, therefore log₁₀(100) = 2.",
                    isImportant = true,
                    pastPaperTag = "BISE Lahore 2024"
                )
            ),
            subjectiveSections = listOf(
                PastPaperSection(
                    title = "Part I — Short Questions",
                    marksInfo = "12 Marks (Sample Solved)",
                    questions = listOf(
                        QuestionAnswer(
                            id = "pp_9_math_2024_sq1",
                            type = QuestionType.SHORT,
                            question = "Find the multiplicative inverse of A = [ -1  3 ; 2  0 ].",
                            answer = "|A| = (-1)(0) - (3)(2) = -6 ≠ 0. Adj(A) = [ 0  -3 ; -2  -1 ]. Hence A⁻¹ = (-1/6)[ 0  -3 ; -2  -1 ] = [ 0  1/2 ; 1/3  1/6 ].",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        ),
                        QuestionAnswer(
                            id = "pp_9_math_2024_sq2",
                            type = QuestionType.SHORT,
                            question = "Express logₐ(x) - 2logₐ(y) + 3logₐ(z) as a single logarithm.",
                            answer = "= logₐ(x) - logₐ(y²) + logₐ(z³) = logₐ(x·z³ / y²).",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    )
                ),
                PastPaperSection(
                    title = "Part II — Long Questions",
                    marksInfo = "8 Marks (Sample Solved)",
                    questions = listOf(
                        QuestionAnswer(
                            id = "pp_9_math_2024_lq1",
                            type = QuestionType.LONG,
                            question = "Solve the system of linear equations using matrix inversion method: 4x + 2y = 8 and 3x - y = -1.",
                            answer = "A = [ 4  2 ; 3  -1 ], X = [ x ; y ], B = [ 8 ; -1 ]. |A| = -4 - 6 = -10. A⁻¹ = (-1/10)[ -1  -2 ; -3  4 ]. X = A⁻¹B = (-1/10)[ -8 + 2 ; -24 - 4 ] = [ 0.6 ; 2.8 ]. Solution set = { (3/5, 14/5) }.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024",
                            marks = 4
                        )
                    )
                )
            )
        ),
        PastPaper(
            id = "pp_9_phy_rwp_2024",
            boardClass = BoardClass.CLASS_9,
            subjectId = "c9_physics",
            subjectName = "Physics",
            boardName = "BISE Rawalpindi",
            year = 2024,
            sessionGroup = "Group II (Evening)",
            totalMarks = 60,
            objectiveMcqs = listOf(
                McqItem(
                    id = "pp_9_phy_2024_m1",
                    question = "Which one of the following is NOT a derived unit?",
                    options = listOf("Pascal", "Newton", "Kilogram", "Watt"),
                    correctIndex = 2,
                    explanation = "Kilogram is an SI base unit of mass.",
                    isImportant = true,
                    pastPaperTag = "BISE Rawalpindi 2024"
                )
            ),
            subjectiveSections = listOf(
                PastPaperSection(
                    title = "Short Questions",
                    marksInfo = "10 Marks (Sample Solved)",
                    questions = listOf(
                        QuestionAnswer(
                            id = "pp_9_phy_2024_sq1",
                            type = QuestionType.SHORT,
                            question = "Define Uniform Acceleration.",
                            answer = "A body has uniform acceleration if it has equal changes in velocity in equal intervals of time, however short the intervals may be.",
                            isImportant = true,
                            pastPaperTag = "BISE Rawalpindi 2024"
                        )
                    )
                )
            )
        ),
        PastPaper(
            id = "pp_10_math_lhr_2024",
            boardClass = BoardClass.CLASS_10,
            subjectId = "c10_math",
            subjectName = "Mathematics",
            boardName = "BISE Lahore",
            year = 2024,
            sessionGroup = "Group I (Morning)",
            totalMarks = 75,
            objectiveMcqs = listOf(
                McqItem(
                    id = "pp_10_math_2024_m1",
                    question = "Sum of cube roots of unity is:",
                    options = listOf("0", "1", "-1", "3"),
                    correctIndex = 0,
                    explanation = "1 + ω + ω² = 0.",
                    isImportant = true,
                    pastPaperTag = "BISE Lahore 2024"
                ),
                McqItem(
                    id = "pp_10_math_2024_m2",
                    question = "Product of roots of 2x² - 5x + 6 = 0 is:",
                    options = listOf("5/2", "3", "-3", "-5/2"),
                    correctIndex = 1,
                    explanation = "Product = c / a = 6 / 2 = 3.",
                    isImportant = true,
                    pastPaperTag = "BISE Lahore 2024"
                )
            ),
            subjectiveSections = listOf(
                PastPaperSection(
                    title = "Part I — Short Questions",
                    marksInfo = "12 Marks (Sample Solved)",
                    questions = listOf(
                        QuestionAnswer(
                            id = "pp_10_math_2024_sq1",
                            type = QuestionType.SHORT,
                            question = "Evaluate (1 - 3ω - 3ω²)⁵.",
                            answer = "= (1 - 3(ω + ω²))⁵ = (1 - 3(-1))⁵ = (1 + 3)⁵ = 4⁵ = 1024.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    )
                ),
                PastPaperSection(
                    title = "Part II — Long Questions",
                    marksInfo = "8 Marks (Sample Solved)",
                    questions = listOf(
                        QuestionAnswer(
                            id = "pp_10_math_2024_lq1",
                            type = QuestionType.LONG,
                            question = "Use synthetic division to find values of l and m if (x + 3) and (x - 2) are factors of x³ + 4x² + 2lx + m.",
                            answer = "Dividing by x = -3 gives remainder -9 + 2l(-3) + m = 0 → -6l + m = -9. Dividing by x = 2 gives 24 + 4l + m = 0 → 4l + m = -24. Solving simultaneously: 10l = -15 → l = -3/2, and m = -18.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024",
                            marks = 4
                        )
                    )
                )
            )
        ),
        PastPaper(
            id = "pp_10_phy_mlt_2023",
            boardClass = BoardClass.CLASS_10,
            subjectId = "c10_physics",
            subjectName = "Physics",
            boardName = "BISE Multan",
            year = 2023,
            sessionGroup = "Group I (Morning)",
            totalMarks = 60,
            objectiveMcqs = listOf(
                McqItem(
                    id = "pp_10_phy_2023_m1",
                    question = "Which formula gives the speed of a wave?",
                    options = listOf("v = f/λ", "v = fλ", "v = λ/f", "v = f²λ"),
                    correctIndex = 1,
                    explanation = "Wave speed v equals frequency f multiplied by wavelength λ.",
                    isImportant = true,
                    pastPaperTag = "BISE Multan 2023"
                )
            ),
            subjectiveSections = listOf(
                PastPaperSection(
                    title = "Short Questions",
                    marksInfo = "10 Marks (Sample Solved)",
                    questions = listOf(
                        QuestionAnswer(
                            id = "pp_10_phy_2023_sq1",
                            type = QuestionType.SHORT,
                            question = "Why is sound louder in solids than in gases?",
                            answer = "Particles in solids are closely packed and strongly bonded, allowing vibrations to transfer faster and with less energy loss than in gases.",
                            isImportant = true,
                            pastPaperTag = "BISE Multan 2023"
                        )
                    )
                )
            )
        )
    )
}

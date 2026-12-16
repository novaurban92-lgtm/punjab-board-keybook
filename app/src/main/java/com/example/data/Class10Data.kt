package com.example.data

object Class10Data {
    val subjects: List<Subject> = listOf(
        Subject(
            id = "c10_math",
            boardClass = BoardClass.CLASS_10,
            name = "Mathematics",
            code = "MATH-10",
            description = "Quadratic equations, theory of quadratic equations, variations, partial fractions, and trigonometry.",
            iconType = SubjectIconType.MATH,
            chapters = listOf(
                Chapter(
                    id = "c10_math_ch1",
                    subjectId = "c10_math",
                    number = 1,
                    title = "Quadratic Equations",
                    summary = "Standard form ax² + bx + c = 0, factorization, completing the square, quadratic formula, and radical equations.",
                    notes = listOf(
                        StudyNote(
                            id = "c10_math_ch1_n1",
                            heading = "Standard Form & Quadratic Formula",
                            body = "An equation of the form ax² + bx + c = 0 where a ≠ 0 is a quadratic equation. If b = 0, it is called a pure quadratic equation.",
                            keyPoint = "x = ( -b ± √(b² - 4ac) ) / 2a"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c10_math_ch1_ex1",
                            exerciseTitle = "Exercise 1.1 — Factorization",
                            question = "Solve by factorization: x² - x - 20 = 0.",
                            steps = listOf(
                                "Find two numbers whose product is -20 and sum is -1: (-5) and (+4).",
                                "Split the middle term: x² - 5x + 4x - 20 = 0.",
                                "Factor by grouping: x(x - 5) + 4(x - 5) = 0.",
                                "(x - 5)(x + 4) = 0 → x = 5 or x = -4."
                            ),
                            finalAnswer = "Solution set = { -4, 5 }"
                        ),
                        SolvedExercise(
                            id = "c10_math_ch1_ex2",
                            exerciseTitle = "Exercise 1.2 — Quadratic Formula",
                            question = "Solve 2 - x² = 7x using the quadratic formula.",
                            steps = listOf(
                                "Rewrite in standard form: x² + 7x - 2 = 0 (a = 1, b = 7, c = -2).",
                                "Substitute into x = (-b ± √(b² - 4ac)) / 2a.",
                                "x = (-7 ± √(49 - 4(1)(-2))) / 2 = (-7 ± √57) / 2."
                            ),
                            finalAnswer = "Solution set = { (-7 ± √57) / 2 }"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c10_math_ch1_mcq1",
                            question = "Standard form of a quadratic equation is:",
                            options = listOf("bx + c = 0", "ax² + bx + c = 0, a ≠ 0", "ax² = bx, a = 0", "ax³ + bx = 0"),
                            correctIndex = 1,
                            explanation = "A degree-2 polynomial equation is ax² + bx + c = 0 with leading coefficient a ≠ 0.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        ),
                        McqItem(
                            id = "c10_math_ch1_mcq2",
                            question = "Number of methods to solve a quadratic equation is:",
                            options = listOf("1", "2", "3", "4"),
                            correctIndex = 2,
                            explanation = "The three standard methods are Factorization, Completing the Square, and the Quadratic Formula.",
                            isImportant = true,
                            pastPaperTag = "BISE Multan 2023"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_math_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "Define a Reciprocal Equation with an example.",
                            answer = "An equation is said to be a reciprocal equation if it remains unchanged when x is replaced by 1/x. Example: 2x⁴ - 5x³ - 14x² - 5x + 2 = 0.",
                            isImportant = true,
                            pastPaperTag = "BISE Gujranwala 2024"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_math_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Solve by completing the square: 7x² + 2x - 1 = 0.",
                            answer = "Divide by 7: x² + (2/7)x = 1/7. Add (1/7)² to both sides: (x + 1/7)² = 1/7 + 1/49 = 8/49. Taking square root: x + 1/7 = ±2√2 / 7, so x = (-1 ± 2√2) / 7.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2023",
                            marks = 4
                        )
                    )
                ),
                Chapter(
                    id = "c10_math_ch2",
                    subjectId = "c10_math",
                    number = 2,
                    title = "Theory of Quadratic Equations",
                    summary = "Discriminant b² - 4ac, nature of roots, cube roots of unity (ω), sum & product of roots, and synthetic division.",
                    notes = listOf(
                        StudyNote(
                            id = "c10_math_ch2_n1",
                            heading = "Discriminant & Cube Roots of Unity",
                            body = "The expression b² - 4ac determines whether roots are real, equal, or imaginary. Cube roots of unity satisfy 1 + ω + ω² = 0 and ω³ = 1.",
                            keyPoint = "Sum of roots (α + β) = -b/a   |   Product (αβ) = c/a"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c10_math_ch2_ex1",
                            exerciseTitle = "Exercise 2.2 — Properties of ω",
                            question = "Evaluate (1 - ω - ω²)⁷.",
                            steps = listOf(
                                "Since 1 + ω + ω² = 0, we know ω + ω² = -1, so -(ω + ω²) = +1.",
                                "Rewrite expression: (1 - (ω + ω²))⁷ = (1 - (-1))⁷ = 2⁷.",
                                "2⁷ = 128."
                            ),
                            finalAnswer = "128"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c10_math_ch2_mcq1",
                            question = "If b² - 4ac < 0, then the roots of ax² + bx + c = 0 are:",
                            options = listOf("Rational", "Irrational", "Imaginary", "Equal"),
                            correctIndex = 2,
                            explanation = "A negative discriminant yields a square root of a negative number, giving complex/imaginary roots.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_math_ch2_sq1",
                            type = QuestionType.SHORT,
                            question = "Find the discriminant of 2x² - 7x + 1 = 0.",
                            answer = "Here a = 2, b = -7, c = 1. Discriminant = b² - 4ac = (-7)² - 4(2)(1) = 49 - 8 = 41.",
                            isImportant = true
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_math_ch2_lq1",
                            type = QuestionType.LONG,
                            question = "Prove that x³ + y³ = (x + y)(x + ωy)(x + ω²y).",
                            answer = "Start from RHS: (x + y)[x² + ω²xy + ωxy + ω³y²]. Factor xy: (x + y)[x² + (ω + ω²)xy + (1)y²]. Since ω + ω² = -1, RHS = (x + y)(x² - xy + y²) = x³ + y³ = LHS.",
                            isImportant = true,
                            pastPaperTag = "BISE Faisalabad 2024",
                            marks = 4
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c10_physics",
            boardClass = BoardClass.CLASS_10,
            name = "Physics",
            code = "PHY-10",
            description = "Simple harmonic motion, sound, geometrical optics, electrostatics, and electromagnetism.",
            iconType = SubjectIconType.PHYSICS,
            chapters = listOf(
                Chapter(
                    id = "c10_phy_ch10",
                    subjectId = "c10_physics",
                    number = 10,
                    title = "Simple Harmonic Motion & Waves",
                    summary = "SHM in mass-spring and simple pendulum, damped oscillations, transverse & longitudinal waves, and ripple tank.",
                    notes = listOf(
                        StudyNote(
                            id = "c10_phy_ch10_n1",
                            heading = "Time Period of Simple Pendulum",
                            body = "In SHM, acceleration is directly proportional to displacement from mean position and always directed towards the mean position (a ∝ -x).",
                            keyPoint = "T = 2π √(l / g)   |   Wave equation: v = f λ"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c10_phy_ch10_ex1",
                            exerciseTitle = "Numerical 10.1",
                            question = "The time period of a simple pendulum is 2 s. What will be its length on Earth (g = 10 m/s²)?",
                            steps = listOf(
                                "Given T = 2 s, g = 10 m/s², π = 3.14.",
                                "Square T = 2π√(l/g) to isolate l: l = (T² · g) / (4π²).",
                                "l = (4 × 10) / (4 × 9.86) = 10 / 9.86 ≈ 1.02 m."
                            ),
                            finalAnswer = "l = 1.02 m"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c10_phy_ch10_mcq1",
                            question = "Which of the following characteristics of a wave is independent of the others?",
                            options = listOf("Speed", "Frequency", "Amplitude", "Wavelength"),
                            correctIndex = 2,
                            explanation = "Wave speed, frequency, and wavelength are linked by v = fλ, whereas amplitude depends on energy/disturbance.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_phy_ch10_sq1",
                            type = QuestionType.SHORT,
                            question = "Define Restoring Force.",
                            answer = "A restoring force always pushes or pulls the object performing oscillatory motion back towards the mean (equilibrium) position. F = -kx.",
                            isImportant = true,
                            pastPaperTag = "BISE Rawalpindi 2024"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_phy_ch10_lq1",
                            type = QuestionType.LONG,
                            question = "Prove that the motion of a mass attached to a spring is Simple Harmonic Motion.",
                            answer = "By Hooke's Law, restoring force F = -kx. By Newton's second law, F = ma. Equating both gives ma = -kx, or a = -(k/m)x. Since k/m is constant, a ∝ -x, which proves the motion is SHM. Its time period is T = 2π√(m/k).",
                            isImportant = true,
                            pastPaperTag = "BISE Multan 2024",
                            marks = 5
                        )
                    )
                ),
                Chapter(
                    id = "c10_phy_ch11",
                    subjectId = "c10_physics",
                    number = 11,
                    title = "Sound",
                    summary = "Nature of sound waves, loudness, pitch, quality, echo, speed of sound, and ultrasound applications.",
                    notes = listOf(
                        StudyNote(
                            id = "c10_phy_ch11_n1",
                            heading = "Characteristics of Sound",
                            body = "Loudness depends on amplitude, pitch depends on frequency, and quality (timbre) distinguishes two sounds of the same loudness and pitch.",
                            keyPoint = "Audible Frequency Range for Humans: 20 Hz to 20,000 Hz"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c10_phy_ch11_ex1",
                            exerciseTitle = "Numerical 11.2",
                            question = "A sound wave has frequency 2 kHz and wavelength 35 cm. How long will it take to travel 1.5 km?",
                            steps = listOf(
                                "f = 2000 Hz, λ = 0.35 m, distance d = 1500 m.",
                                "Speed v = f × λ = 2000 × 0.35 = 700 m/s.",
                                "Time t = d / v = 1500 / 700 = 2.14 s."
                            ),
                            finalAnswer = "t = 2.1 s"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c10_phy_ch11_mcq1",
                            question = "Sound waves are:",
                            options = listOf("Electromagnetic waves", "Transverse waves", "Longitudinal mechanical waves", "Radio waves"),
                            correctIndex = 2,
                            explanation = "Sound requires a material medium and particles vibrate parallel to wave propagation.",
                            isImportant = true
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_phy_ch11_sq1",
                            type = QuestionType.SHORT,
                            question = "What is meant by Ultrasound? Give two uses.",
                            answer = "Sound waves with frequencies higher than 20,000 Hz are called ultrasound. Uses: 1) Medical imaging of internal organs, 2) SONAR depth measurement of oceans.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2023"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_phy_ch11_lq1",
                            type = QuestionType.LONG,
                            question = "Explain Loudness and the factors on which loudness of sound depends.",
                            answer = "Loudness is the characteristic of sound by which loud and faint sounds can be distinguished. Factors: (1) Amplitude of vibrating body (larger amplitude = louder sound), (2) Area of vibrating body, (3) Distance from vibrating body (inversely related).",
                            isImportant = true,
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c10_chem",
            boardClass = BoardClass.CLASS_10,
            name = "Chemistry",
            code = "CHEM-10",
            description = "Chemical equilibrium, acids-bases-salts, organic chemistry, hydrocarbons, and biochemistry.",
            iconType = SubjectIconType.CHEMISTRY,
            chapters = listOf(
                Chapter(
                    id = "c10_chem_ch9",
                    subjectId = "c10_chem",
                    number = 9,
                    title = "Chemical Equilibrium",
                    summary = "Reversible reactions, dynamic equilibrium, Law of Mass Action, and equilibrium constant Kc.",
                    notes = listOf(
                        StudyNote(
                            id = "c10_chem_ch9_n1",
                            heading = "Dynamic Equilibrium State",
                            body = "When the rate of the forward reaction becomes equal to the rate of the reverse reaction and the composition of the mixture remains constant, the system is at dynamic equilibrium.",
                            keyPoint = "Rate of forward reaction = Rate of reverse reaction"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c10_chem_ch9_ex1",
                            exerciseTitle = "Example 9.1",
                            question = "Write the equilibrium constant expression Kc for N₂ + 3H₂ ⇌ 2NH₃.",
                            steps = listOf(
                                "Identify products: NH₃ with coefficient 2.",
                                "Identify reactants: N₂ (coeff 1) and H₂ (coeff 3).",
                                "Write Kc = [Products] / [Reactants]."
                            ),
                            finalAnswer = "Kc = [NH₃]² / ([N₂][H₂]³)"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c10_chem_ch9_mcq1",
                            question = "In an irreversible reaction, dynamic equilibrium:",
                            options = listOf("Never establishes", "Establishes before completion", "Establishes after completion", "Establishes readily"),
                            correctIndex = 0,
                            explanation = "Irreversible reactions proceed in one direction only until reactants are consumed, so equilibrium never establishes.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_chem_ch9_sq1",
                            type = QuestionType.SHORT,
                            question = "State the Law of Mass Action.",
                            answer = "The rate at which a substance reacts is directly proportional to its active mass, and the rate of a reaction is directly proportional to the product of the active masses of the reacting substances.",
                            isImportant = true,
                            pastPaperTag = "BISE Gujranwala 2024"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_chem_ch9_lq1",
                            type = QuestionType.LONG,
                            question = "Describe the macroscopic characteristics of forward and reverse reactions.",
                            answer = "Forward reaction: proceeds from left to right, reactants produce products, initially fast and gradually slows down.\nReverse reaction: proceeds from right to left, products recombine to form reactants, initially zero/negligible and gradually speeds up until equilibrium is reached.",
                            isImportant = true,
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c10_bio",
            boardClass = BoardClass.CLASS_10,
            name = "Biology",
            code = "BIO-10",
            description = "Gaseous exchange, homeostasis, coordination, inheritance, and biotechnology.",
            iconType = SubjectIconType.BIOLOGY,
            chapters = listOf(
                Chapter(
                    id = "c10_bio_ch10",
                    subjectId = "c10_bio",
                    number = 10,
                    title = "Gaseous Exchange",
                    summary = "Gaseous exchange in plants (stomata & lenticels), human air passageway, lungs, breathing mechanism, and respiratory disorders.",
                    notes = listOf(
                        StudyNote(
                            id = "c10_bio_ch10_n1",
                            heading = "Alveoli — Site of Gas Exchange",
                            body = "Alveoli are microscopic thin-walled sacs at the end of bronchioles surrounded by blood capillaries where O₂ diffuses into blood and CO₂ diffuses out.",
                            keyPoint = "Breathing rate at rest: 16–20 times per minute"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c10_bio_ch10_ex1",
                            exerciseTitle = "Pathway Sequence",
                            question = "Trace the path of inhaled air from nostrils to alveoli.",
                            steps = listOf(
                                "Nostrils → Nasal cavity → Pharynx → Larynx.",
                                "Trachea → Bronchi → Bronchioles.",
                                "Alveolar ducts → Alveoli."
                            ),
                            finalAnswer = "Air reaches alveoli for oxygen diffusion."
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c10_bio_ch10_mcq1",
                            question = "In humans, the cartilaginous rings preventing collapse are present in the:",
                            options = listOf("Alveoli", "Trachea", "Pharynx", "Diaphragm"),
                            correctIndex = 1,
                            explanation = "The trachea (windpipe) has C-shaped cartilaginous rings that keep the air passage open.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_bio_ch10_sq1",
                            type = QuestionType.SHORT,
                            question = "Differentiate between Breathing and Cellular Respiration.",
                            answer = "Breathing is the physical process of taking in oxygen and giving out carbon dioxide. Cellular respiration is the biochemical oxidation of food (glucose) inside cells to release ATP energy.",
                            isImportant = true,
                            pastPaperTag = "BISE Multan 2023"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_bio_ch10_lq1",
                            type = QuestionType.LONG,
                            question = "Explain the mechanism of Inspiration and Expiration in humans.",
                            answer = "Inspiration (Inhalation): Rib muscles contract raising ribs upward/outward; diaphragm contracts and flattens; chest cavity volume increases, lung pressure drops, and air rushes in.\nExpiration (Exhalation): Rib muscles relax lowering ribs; diaphragm relaxes into dome shape; chest volume decreases, pressure rises, pushing air out.",
                            isImportant = true,
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c10_eng",
            boardClass = BoardClass.CLASS_10,
            name = "English",
            code = "ENG-10",
            description = "Prose lessons, poems, pair of words, direct/indirect narration, and essay writing.",
            iconType = SubjectIconType.ENGLISH,
            chapters = listOf(
                Chapter(
                    id = "c10_eng_ch1",
                    subjectId = "c10_eng",
                    number = 1,
                    title = "Hazrat Muhammad (PBUH) an Embodiment of Justice",
                    summary = "Comprehension questions, moral lesson on justice and equity, vocabulary, and grammar exercises.",
                    notes = listOf(
                        StudyNote(
                            id = "c10_eng_ch1_n1",
                            heading = "Core Lesson",
                            body = "Hazrat Muhammad (PBUH) practiced absolute justice without distinction of family, wealth, or tribe, earning the trust of Muslims and non-Muslims alike.",
                            keyPoint = "Justice means treating every person fairly according to truth."
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c10_eng_ch1_ex1",
                            exerciseTitle = "Direct to Indirect Narration",
                            question = "Change into indirect speech: He said, \"I always speak the truth.\"",
                            steps = listOf(
                                "Identify reporting verb: 'said' (past tense).",
                                "Change pronoun 'I' to 'he' and present simple 'speak' to past simple 'spoke'."
                            ),
                            finalAnswer = "He said that he always spoke the truth."
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c10_eng_ch1_mcq1",
                            question = "The synonym of 'equitable' is:",
                            options = listOf("Unfair", "Just and fair", "Harsh", "Careless"),
                            correctIndex = 1,
                            explanation = "Equitable means fair, impartial, and just.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_eng_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "How did the Rasoolullah (PBUH) resolve the issue of setting the Black Stone?",
                            answer = "He advised the most equitable plan: he placed the Black Stone on a sheet and asked representatives of all tribes to hold its corners together and lift it to its place.",
                            isImportant = true,
                            pastPaperTag = "BISE Rawalpindi 2024"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_eng_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Write a paragraph on 'Justice' based on Unit 1.",
                            answer = "Justice is the cornerstone of a peaceful society. Throughout his life, Hazrat Muhammad (PBUH) upheld justice above personal ties or tribal status. Even as head of the state of Madinah, he judged all cases strictly on merit. A society thrives when laws apply equally to the strong and the weak.",
                            isImportant = true,
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c10_cs",
            boardClass = BoardClass.CLASS_10,
            name = "Computer Science",
            code = "CS-10",
            description = "Introduction to C programming, user interaction, conditional logic, loops, and functions.",
            iconType = SubjectIconType.COMPUTER,
            chapters = listOf(
                Chapter(
                    id = "c10_cs_ch1",
                    subjectId = "c10_cs",
                    number = 1,
                    title = "Introduction to Programming",
                    summary = "IDE, compiler, structure of a C program, comments, variables, constants, and data types.",
                    notes = listOf(
                        StudyNote(
                            id = "c10_cs_ch1_n1",
                            heading = "Structure of a C Program",
                            body = "Every C program consists of three main sections: Link Section (#include <stdio.h>), Main Function (void main()), and Body enclosed in curly braces { }.",
                            keyPoint = "Keywords are reserved words like int, float, char, return."
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c10_cs_ch1_ex1",
                            exerciseTitle = "Lab Activity — Variables",
                            question = "Declare an integer variable 'marks' and initialize it with 95 in C.",
                            steps = listOf(
                                "Choose data type: int.",
                                "Choose identifier name: marks.",
                                "Assign value 95 and terminate with semicolon."
                            ),
                            finalAnswer = "int marks = 95;"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c10_cs_ch1_mcq1",
                            question = "Which software translates the entire C source program into machine code at once?",
                            options = listOf("Interpreter", "Compiler", "Linker", "Text Editor"),
                            correctIndex = 1,
                            explanation = "A compiler translates the complete high-level source file into machine code before execution.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_cs_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "What is the purpose of Comments in C language?",
                            answer = "Comments explain code for human readers and are completely ignored by the compiler. Single-line comments use // and multi-line comments use /* ... */.",
                            isImportant = true
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_cs_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Explain the rules for naming Variables (Identifiers) in C.",
                            answer = "1) A variable name can contain letters, digits, and underscores (_).\n2) The first character must be a letter or underscore, never a digit.\n3) Reserved keywords (like int, void, if) cannot be used.\n4) Spaces and special characters (@, #, $) are not allowed.\n5) C is case-sensitive, so 'Age' and 'age' are different.",
                            isImportant = true,
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c10_pak",
            boardClass = BoardClass.CLASS_10,
            name = "Pakistan Studies",
            code = "PAK-10",
            description = "History of Pakistan-II, foreign relations, economic development, and society & culture.",
            iconType = SubjectIconType.PAK_STUDIES,
            chapters = listOf(
                Chapter(
                    id = "c10_pak_ch5",
                    subjectId = "c10_pak",
                    number = 5,
                    title = "History of Pakistan-II",
                    summary = "1973 Constitution of Pakistan, major constitutional developments, nationalization, and foreign relations overview.",
                    notes = listOf(
                        StudyNote(
                            id = "c10_pak_ch5_n1",
                            heading = "1973 Constitution Highlights",
                            body = "The 1973 Constitution was unanimously passed by Parliament and enforced on 14 August 1973. It established a federal parliamentary system with bicameral legislature.",
                            keyPoint = "Enforced: 14 August 1973 • Bicameral: Senate & National Assembly"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c10_pak_ch5_ex1",
                            exerciseTitle = "Key Facts Review",
                            question = "Identify the two houses of Parliament under the 1973 Constitution.",
                            steps = listOf(
                                "Upper House: Senate (equal provincial representation).",
                                "Lower House: National Assembly (population-based representation)."
                            ),
                            finalAnswer = "Senate & National Assembly"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c10_pak_ch5_mcq1",
                            question = "The 1973 Constitution of Pakistan was enforced on:",
                            options = listOf("23 March 1973", "14 August 1973", "10 April 1973", "1 July 1973"),
                            correctIndex = 1,
                            explanation = "It was passed on 10 April 1973 and enforced on 14 August 1973.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_pak_ch5_sq1",
                            type = QuestionType.SHORT,
                            question = "Write two Islamic provisions of the 1973 Constitution.",
                            answer = "1) The official name of the country is Islamic Republic of Pakistan and Islam is the state religion.\n2) Both the President and the Prime Minister must be Muslims.",
                            isImportant = true,
                            pastPaperTag = "BISE Multan 2024"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c10_pak_ch5_lq1",
                            type = QuestionType.LONG,
                            question = "Discuss the salient features of the 1973 Constitution of Pakistan.",
                            answer = "Key features include: (1) Written and federal constitution with four provinces, (2) Parliamentary form of government led by the Prime Minister, (3) Bicameral legislature (Majlis-e-Shoora), (4) Fundamental rights guaranteed to all citizens, (5) Independent judiciary, and (6) Comprehensive Islamic provisions.",
                            isImportant = true,
                            marks = 8
                        )
                    )
                )
            )
        )
    )
}

package com.example.data

object Class9Data {
    val subjects: List<Subject> = listOf(
        Subject(
            id = "c9_math",
            boardClass = BoardClass.CLASS_9,
            name = "Mathematics",
            code = "MATH-9",
            description = "Matrices, real & complex numbers, logarithms, and algebraic expressions.",
            iconType = SubjectIconType.MATH,
            chapters = listOf(
                Chapter(
                    id = "c9_math_ch1",
                    subjectId = "c9_math",
                    number = 1,
                    title = "Matrices and Determinants",
                    summary = "Order of matrices, types of matrices, addition, multiplication, determinant, inverse, and Cramer's rule.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_math_ch1_n1",
                            heading = "Matrix & Its Order",
                            body = "A rectangular array of real numbers enclosed in square brackets is called a matrix. If a matrix has m rows and n columns, its order is written as m-by-n.",
                            keyPoint = "Order = Number of Rows × Number of Columns"
                        ),
                        StudyNote(
                            id = "c9_math_ch1_n2",
                            heading = "Singular & Non-Singular Matrix",
                            body = "A square matrix A is called singular if its determinant |A| = 0. If |A| ≠ 0, then A is non-singular and its multiplicative inverse exists.",
                            keyPoint = "A⁻¹ = Adj(A) / |A|  (valid when |A| ≠ 0)"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_math_ch1_ex1",
                            exerciseTitle = "Exercise 1.1 — Q1",
                            question = "Find the order of matrix A = [ 2  3 ; -5  6 ].",
                            steps = listOf(
                                "Count the horizontal rows in matrix A: there are 2 rows.",
                                "Count the vertical columns in matrix A: there are 2 columns.",
                                "Write the order in the form (rows)-by-(columns)."
                            ),
                            finalAnswer = "Order of matrix A is 2-by-2."
                        ),
                        SolvedExercise(
                            id = "c9_math_ch1_ex2",
                            exerciseTitle = "Exercise 1.6 — Cramer's Rule",
                            question = "Solve using Cramer's Rule: 2x - 2y = 4 and 3x + 2y = 6.",
                            steps = listOf(
                                "Write coefficient matrix A = [[2, -2], [3, 2]].",
                                "Find |A| = (2)(2) - (-2)(3) = 4 + 6 = 10 ≠ 0.",
                                "Find |Ax| = [[4, -2], [6, 2]] = (4)(2) - (-2)(6) = 8 + 12 = 20.",
                                "Find |Ay| = [[2, 4], [3, 6]] = (2)(6) - (4)(3) = 12 - 12 = 0.",
                                "x = |Ax| / |A| = 20 / 10 = 2, and y = |Ay| / |A| = 0 / 10 = 0."
                            ),
                            finalAnswer = "Solution set = { (2, 0) }"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_math_ch1_mcq1",
                            question = "The order of matrix [ 2  1 ] is:",
                            options = listOf("2-by-1", "1-by-2", "1-by-1", "2-by-2"),
                            correctIndex = 1,
                            explanation = "It has 1 horizontal row and 2 vertical columns, so its order is 1-by-2.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        ),
                        McqItem(
                            id = "c9_math_ch1_mcq2",
                            question = "If |A| = 0, then square matrix A is called:",
                            options = listOf("Identity matrix", "Singular matrix", "Non-singular matrix", "Scalar matrix"),
                            correctIndex = 1,
                            explanation = "A square matrix whose determinant equals zero is defined as a singular matrix.",
                            isImportant = true,
                            pastPaperTag = "BISE Multan 2023"
                        ),
                        McqItem(
                            id = "c9_math_ch1_mcq3",
                            question = "Adjoint of [ a  b ; c  d ] is:",
                            options = listOf("[ d  -b ; -c  a ]", "[ -d  b ; c  -a ]", "[ d  b ; c  a ]", "[ a  -b ; -c  d ]"),
                            correctIndex = 0,
                            explanation = "To find the adjoint of a 2×2 matrix, swap diagonal entries and change the signs of off-diagonal entries."
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_math_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "Define a Scalar Matrix with an example.",
                            answer = "A diagonal matrix is called a scalar matrix if all the diagonal entries are same and non-zero. Example: K = [ 3  0 ; 0  3 ].",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2023"
                        ),
                        QuestionAnswer(
                            id = "c9_math_ch1_sq2",
                            type = QuestionType.SHORT,
                            question = "Find the determinant of B = [ 1  3 ; 2  -4 ].",
                            answer = "|B| = (1)(-4) - (3)(2) = -4 - 6 = -10.",
                            isImportant = true
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_math_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Verify that (AB)⁻¹ = B⁻¹A⁻¹ for A = [ 4  0 ; -1  2 ] and B = [ -4  -2 ; 1  -1 ].",
                            answer = "Step 1: Compute AB = [ -16  -8 ; 6  0 ]. Find |AB| = 0 - (-48) = 48. Then (AB)⁻¹ = (1/48)[ 0  8 ; -6  -16 ] = [ 0  1/6 ; -1/8  -1/3 ].\nStep 2: Find A⁻¹ = (1/8)[ 2  0 ; 1  4 ] and B⁻¹ = (1/6)[ -1  2 ; -1  -4 ].\nStep 3: Multiply B⁻¹A⁻¹ = [ 0  1/6 ; -1/8  -1/3 ]. Since LHS = RHS, (AB)⁻¹ = B⁻¹A⁻¹ is verified.",
                            isImportant = true,
                            pastPaperTag = "BISE Gujranwala 2024",
                            marks = 8
                        )
                    )
                ),
                Chapter(
                    id = "c9_math_ch2",
                    subjectId = "c9_math",
                    number = 2,
                    title = "Real and Complex Numbers",
                    summary = "Properties of real numbers, radicals and radicands, laws of exponents, and operations on complex numbers.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_math_ch2_n1",
                            heading = "Complex Numbers (a + bi)",
                            body = "A number of the form z = a + bi where a and b are real numbers and i = √(-1) is called a complex number. Here 'a' is the real part and 'b' is the imaginary part.",
                            keyPoint = "i² = -1,  i³ = -i,  i⁴ = 1"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_math_ch2_ex1",
                            exerciseTitle = "Exercise 2.5 — Q1",
                            question = "Evaluate i⁷ + i⁸.",
                            steps = listOf(
                                "Rewrite i⁷ = (i²)³ · i = (-1)³ · i = -i.",
                                "Rewrite i⁸ = (i²)⁴ = (-1)⁴ = 1.",
                                "Add both results: -i + 1 = 1 - i."
                            ),
                            finalAnswer = "1 - i"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_math_ch2_mcq1",
                            question = "The value of i⁹ is equal to:",
                            options = listOf("1", "-1", "i", "-i"),
                            correctIndex = 2,
                            explanation = "i⁹ = (i²)⁴ · i = (-1)⁴ · i = 1 · i = i.",
                            isImportant = true,
                            pastPaperTag = "BISE Rawalpindi 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_math_ch2_sq1",
                            type = QuestionType.SHORT,
                            question = "Write the conjugate of z = -4 + 9i.",
                            answer = "To find the conjugate z̄, change the sign of the imaginary part: z̄ = -4 - 9i.",
                            isImportant = true
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_math_ch2_lq1",
                            type = QuestionType.LONG,
                            question = "Simplify (243)^(-2/3) (32)^(-1/5) / √(196)^(-1).",
                            answer = "Factorize bases: 243 = 3⁵, 32 = 2⁵, 196 = 14². Substitute powers and simplify exponents step by step using laws of exponents to obtain 14 / (3^(10/3) · 2) = 7 / 3^(10/3).",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2022",
                            marks = 4
                        )
                    )
                ),
                Chapter(
                    id = "c9_math_ch3",
                    subjectId = "c9_math",
                    number = 3,
                    title = "Logarithms",
                    summary = "Scientific notation, common and natural logarithms, characteristic, mantissa, and laws of logarithms.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_math_ch3_n1",
                            heading = "Laws of Logarithms",
                            body = "Logarithms turn multiplication into addition, division into subtraction, and powers into products.",
                            keyPoint = "log(mn) = log m + log n  |  log(m/n) = log m - log n"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_math_ch3_ex1",
                            exerciseTitle = "Exercise 3.2 — Q4",
                            question = "Find x if log₃(x) = 4.",
                            steps = listOf(
                                "Convert from logarithmic form to exponential form.",
                                "3⁴ = x",
                                "Calculate 3 × 3 × 3 × 3 = 81."
                            ),
                            finalAnswer = "x = 81"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_math_ch3_mcq1",
                            question = "Scientific notation of 0.00643 is:",
                            options = listOf("6.43 × 10⁻³", "6.43 × 10³", "6.43 × 10⁻²", "64.3 × 10⁻⁴"),
                            correctIndex = 0,
                            explanation = "Moving the decimal point 3 places to the right gives 6.43 × 10⁻³.",
                            isImportant = true,
                            pastPaperTag = "BISE Faisalabad 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_math_ch3_sq1",
                            type = QuestionType.SHORT,
                            question = "Define Characteristic and Mantissa of a logarithm.",
                            answer = "The integral part of a common logarithm is called the characteristic (can be positive, negative, or zero), while the decimal part is called the mantissa (always positive).",
                            isImportant = true
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_math_ch3_lq1",
                            type = QuestionType.LONG,
                            question = "Use log tables to evaluate (0.8176 × 13.64).",
                            answer = "Let x = 0.8176 × 13.64. Taking log on both sides: log x = log(0.8176) + log(13.64) = 1̄.9125 + 1.1348 = 1.0473. Taking antilog(1.0473) gives x ≈ 11.15.",
                            isImportant = true,
                            pastPaperTag = "BISE Multan 2024",
                            marks = 4
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c9_physics",
            boardClass = BoardClass.CLASS_9,
            name = "Physics",
            code = "PHY-9",
            description = "Physical quantities, kinematics, Newton's laws of dynamics, and work-energy concepts.",
            iconType = SubjectIconType.PHYSICS,
            chapters = listOf(
                Chapter(
                    id = "c9_phy_ch1",
                    subjectId = "c9_physics",
                    number = 1,
                    title = "Physical Quantities & Measurement",
                    summary = "Base & derived quantities, SI units, prefixes, Vernier Callipers, Screw Gauge, and significant figures.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_phy_ch1_n1",
                            heading = "Base vs Derived Quantities",
                            body = "There are 7 base physical quantities in SI: length, mass, time, electric current, temperature, intensity of light, and amount of substance. Derived quantities are expressed in terms of base quantities.",
                            keyPoint = "Least count of Vernier Callipers = 0.1 mm = 0.01 cm"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_phy_ch1_ex1",
                            exerciseTitle = "Numerical 1.1",
                            question = "Express 5000 g in kilograms using SI prefixes.",
                            steps = listOf(
                                "Given mass = 5000 g.",
                                "Since 1 kg = 1000 g, divide by 1000.",
                                "5000 / 1000 = 5 kg."
                            ),
                            finalAnswer = "5 kg"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_phy_ch1_mcq1",
                            question = "The least count of a standard micrometer screw gauge is:",
                            options = listOf("0.1 mm", "0.01 mm", "0.001 mm", "1 mm"),
                            correctIndex = 1,
                            explanation = "Pitch (0.5 mm) divided by 50 circular scale divisions gives 0.01 mm (or 0.001 cm).",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_phy_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "What is meant by Zero Error of Vernier Callipers?",
                            answer = "If the zero line of the Vernier scale does not coincide with the zero of the main scale when the jaws are closed, the instrument has a zero error (positive or negative).",
                            isImportant = true,
                            pastPaperTag = "BISE Rawalpindi 2023"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_phy_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Explain the construction and working of a Vernier Callipers with zero correction.",
                            answer = "A Vernier Callipers consists of two jaws: a main scale marked in cm/mm and a sliding Vernier scale of 10 divisions equal to 9 mm. Least Count = 1 mm / 10 = 0.1 mm. Observed reading = Main Scale Reading + (Vernier Division × Least Count). Corrected reading subtracts positive zero error or adds negative zero error.",
                            isImportant = true,
                            marks = 5
                        )
                    )
                ),
                Chapter(
                    id = "c9_phy_ch2",
                    subjectId = "c9_physics",
                    number = 2,
                    title = "Kinematics",
                    summary = "Types of motion, scalars and vectors, speed, velocity, acceleration, and three equations of motion.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_phy_ch2_n1",
                            heading = "Three Equations of Motion",
                            body = "For uniformly accelerated straight-line motion with initial velocity vi, final velocity vf, acceleration a, time t, and distance S:",
                            keyPoint = "1) vf = vi + at   2) S = vi·t + ½at²   3) 2aS = vf² - vi²"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_phy_ch2_ex1",
                            exerciseTitle = "Numerical 2.1",
                            question = "A train moves with uniform velocity of 36 km/h for 10 s. Find distance travelled.",
                            steps = listOf(
                                "Convert velocity: v = 36 × 1000 / 3600 = 10 m/s.",
                                "Time t = 10 s.",
                                "Distance S = v × t = 10 × 10 = 100 m."
                            ),
                            finalAnswer = "S = 100 m"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_phy_ch2_mcq1",
                            question = "A body has translatory motion if it moves along a:",
                            options = listOf("Straight line", "Circle", "Line without rotation", "Curved path only"),
                            correctIndex = 2,
                            explanation = "In translatory motion, every particle of the body moves parallel along a straight or curved line without rotation.",
                            isImportant = true
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_phy_ch2_sq1",
                            type = QuestionType.SHORT,
                            question = "Differentiate between Scalar and Vector quantities.",
                            answer = "Scalars are completely described by magnitude only (e.g., mass, speed, time). Vectors require both magnitude and direction (e.g., velocity, force, displacement).",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_phy_ch2_lq1",
                            type = QuestionType.LONG,
                            question = "Derive the second equation of motion S = vi·t + ½at² graphically.",
                            answer = "Consider a speed-time graph with initial speed vi at point A and final speed vf at point B over time t. Total distance S equals area under the speed-time graph (rectangle OACD + triangle ABC). Area of rectangle = vi·t. Area of triangle = ½ × base × height = ½ × t × (at) = ½at². Adding both gives S = vi·t + ½at².",
                            isImportant = true,
                            pastPaperTag = "BISE Multan 2024",
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c9_chem",
            boardClass = BoardClass.CLASS_9,
            name = "Chemistry",
            code = "CHEM-9",
            description = "Fundamentals of chemistry, atomic structure, periodic table, and chemical bonding.",
            iconType = SubjectIconType.CHEMISTRY,
            chapters = listOf(
                Chapter(
                    id = "c9_chem_ch1",
                    subjectId = "c9_chem",
                    number = 1,
                    title = "Fundamentals of Chemistry",
                    summary = "Branches of chemistry, elements, compounds, mixtures, mole, Avogadro's number, and chemical equations.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_chem_ch1_n1",
                            heading = "Mole & Avogadro's Number",
                            body = "One mole of any substance contains 6.02 × 10²³ particles (atoms, molecules, or formula units). This constant is called Avogadro's Number (NA).",
                            keyPoint = "Number of Moles = Given Mass (g) / Molar Mass (g/mol)"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_chem_ch1_ex1",
                            exerciseTitle = "Example 1.5",
                            question = "Calculate the number of moles in 18 g of water (H₂O).",
                            steps = listOf(
                                "Molar mass of H₂O = 2(1) + 16 = 18 g/mol.",
                                "Given mass = 18 g.",
                                "Moles = 18 / 18 = 1 mole."
                            ),
                            finalAnswer = "1.0 mole of H₂O"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_chem_ch1_mcq1",
                            question = "Which one of the following is a triatomic molecule?",
                            options = listOf("H₂", "O₃", "HCl", "NH₃"),
                            correctIndex = 1,
                            explanation = "Ozone (O₃) contains three oxygen atoms, making it triatomic.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_chem_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "Write two differences between a Compound and a Mixture.",
                            answer = "1) A compound is formed by chemical combination in fixed mass ratio, whereas a mixture is formed by simple physical mixing in any ratio.\n2) Components of a compound lose their original properties, while components of a mixture retain their properties.",
                            isImportant = true,
                            pastPaperTag = "BISE Gujranwala 2023"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_chem_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Explain any five branches of Chemistry with examples.",
                            answer = "1) Physical Chemistry: laws & theories governing structure and changes of matter.\n2) Organic Chemistry: study of covalent compounds of carbon and hydrogen (hydrocarbons).\n3) Inorganic Chemistry: study of all elements and compounds except hydrocarbons.\n4) Biochemistry: study of chemical processes inside living organisms.\n5) Analytical Chemistry: separation and qualitative/quantitative analysis of samples.",
                            isImportant = true,
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c9_bio",
            boardClass = BoardClass.CLASS_9,
            name = "Biology",
            code = "BIO-9",
            description = "Introduction to biology, solving biological problems, biodiversity, and cells & tissues.",
            iconType = SubjectIconType.BIOLOGY,
            chapters = listOf(
                Chapter(
                    id = "c9_bio_ch1",
                    subjectId = "c9_bio",
                    number = 1,
                    title = "Introduction to Biology",
                    summary = "Divisions and branches of biology, Quranic teachings on life, levels of biological organization, and cellular organization.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_bio_ch1_n1",
                            heading = "Three Major Divisions of Biology",
                            body = "Biology is divided into Zoology (study of animals), Botany (study of plants), and Microbiology (study of microscopic organisms such as bacteria).",
                            keyPoint = "Bios = Life, Logos = Thought or Reasoning"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_bio_ch1_ex1",
                            exerciseTitle = "Review Concept Check",
                            question = "Arrange the levels of biological organization from simplest to complex.",
                            steps = listOf(
                                "Subatomic & Atomic level → Molecular level → Organelle & Cell level.",
                                "Tissue level → Organ & Organ System level → Individual level.",
                                "Population → Community → Biosphere level."
                            ),
                            finalAnswer = "Subatomic → Biosphere"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_bio_ch1_mcq1",
                            question = "The study of insects is called:",
                            options = listOf("Histology", "Entomology", "Taxonomy", "Immunology"),
                            correctIndex = 1,
                            explanation = "Entomology is the branch of biology dealing with the study of insects.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_bio_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "Define Biotechnology and Parasitology.",
                            answer = "Biotechnology deals with the practical application of living organisms to make useful substances for human welfare. Parasitology is the study of parasites.",
                            isImportant = true
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_bio_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Describe the contributions of Muslim scientists Jabir Bin Hayan, Abdul Malik Asmai, and Bu Ali Sina.",
                            answer = "Jabir Bin Hayan (721–815 AD) introduced experimental investigation in chemistry and wrote books on plants (Al-Nabatat) and animals (Al-Haywan).\nAbdul Malik Asmai (740–828 AD) studied animals in detail (Al-Abil, Al-Khail, Al-Wahoosh).\nBu Ali Sina (980–1037 AD) is honoured as the founder of medicine and authored 'Al-Qanun-fi al-Tib'.",
                            isImportant = true,
                            pastPaperTag = "BISE Sahiwal 2023",
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c9_eng",
            boardClass = BoardClass.CLASS_9,
            name = "English",
            code = "ENG-9",
            description = "Prose units, vocabulary, grammar, active/passive voice, and board comprehension.",
            iconType = SubjectIconType.ENGLISH,
            chapters = listOf(
                Chapter(
                    id = "c9_eng_ch1",
                    subjectId = "c9_eng",
                    number = 1,
                    title = "The Saviour of Mankind",
                    summary = "Comprehension, glossary, summary, and grammar exercises from Unit 1 of 9th Class English.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_eng_ch1_n1",
                            heading = "Theme of Unit 1",
                            body = "The lesson highlights Arabia before Islam, the spiritual condition of humanity, and the mission of Hazrat Muhammad (PBUH) to transform society with truth, justice, and compassion.",
                            keyPoint = "Key Vocabulary: Unparalleled, Eloquence, Eradicate, Nexus"
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_eng_ch1_ex1",
                            exerciseTitle = "Vocabulary & Sentences",
                            question = "Use the words 'Eloquence' and 'Dignity' in meaningful sentences.",
                            steps = listOf(
                                "Eloquence (fluent speaking): The Arabs were famous for their eloquence and memory.",
                                "Dignity (self-respect/honour): Islam restored the dignity of humanity."
                            ),
                            finalAnswer = "Both words used accurately in context."
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_eng_ch1_mcq1",
                            question = "The word 'eloquence' means:",
                            options = listOf("Weakness", "Fluency", "Silence", "Anger"),
                            correctIndex = 1,
                            explanation = "Eloquence means fluent, persuasive, and expressive speech or writing.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_eng_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "What type of land is Arabia?",
                            answer = "Arabia is a land of unparalleled charm and beauty, with its trackless deserts of sand dunes in the dazzling rays of the tropical sun.",
                            isImportant = true,
                            pastPaperTag = "BISE Multan 2023"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_eng_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Write a concise paragraph summary of Unit 1 'The Saviour of Mankind'.",
                            answer = "Before the advent of Islam, mankind stood on the verge of chaos. Arabia was chosen as the birthplace of Islam, where people possessed great memory and eloquence. At the age of forty, Hazrat Muhammad (PBUH) received the first revelation in the Cave of Hira. Despite fierce opposition, he preached the Oneness of Allah and established a noble society based on equality and justice.",
                            isImportant = true,
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c9_cs",
            boardClass = BoardClass.CLASS_9,
            name = "Computer Science",
            code = "CS-9",
            description = "Problem solving, flowcharts, binary number systems, networks, and data security.",
            iconType = SubjectIconType.COMPUTER,
            chapters = listOf(
                Chapter(
                    id = "c9_cs_ch1",
                    subjectId = "c9_cs",
                    number = 1,
                    title = "Problem Solving",
                    summary = "Steps of problem solving, flowcharts, algorithms, test data, verification and validation.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_cs_ch1_n1",
                            heading = "Problem Solving Steps",
                            body = "1. Defining a problem, 2. Understanding a problem, 3. Planning a solution, 4. Defining candid solutions, 5. Selecting the best solution.",
                            keyPoint = "Divide & Conquer breaks a complex problem into smaller sub-problems."
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_cs_ch1_ex1",
                            exerciseTitle = "Algorithm — Sum of 3 Numbers",
                            question = "Write an algorithm to find the sum and average of three given numbers.",
                            steps = listOf(
                                "Step 1: Start",
                                "Step 2: Input three numbers A, B, C",
                                "Step 3: Set Sum = A + B + C",
                                "Step 4: Set Avg = Sum / 3",
                                "Step 5: Output Sum, Avg and Stop"
                            ),
                            finalAnswer = "Algorithm verified with sample input (3, 6, 9 → Sum=18, Avg=6)"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_cs_ch1_mcq1",
                            question = "Which flowchart symbol is used for Decision making?",
                            options = listOf("Oval", "Rectangle", "Diamond", "Parallelogram"),
                            correctIndex = 2,
                            explanation = "A diamond shape represents a conditional decision (Yes/No or True/False) in a flowchart.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_cs_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "Differentiate between Verification and Validation.",
                            answer = "Verification means testing whether the solution actually solves the same problem it was designed for. Validation means testing whether the solution is correct according to requirements.",
                            isImportant = true
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_cs_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Explain Flowchart and describe its standard symbols.",
                            answer = "A flowchart is a graphical representation of the steps to solve a problem. Key symbols include: Terminal (Oval) for Start/Stop, Input/Output (Parallelogram), Processing (Rectangle), Decision (Diamond), and Flow lines (Arrows) connecting the sequence.",
                            isImportant = true,
                            marks = 5
                        )
                    )
                )
            )
        ),
        Subject(
            id = "c9_pak",
            boardClass = BoardClass.CLASS_9,
            name = "Pakistan Studies",
            code = "PAK-9",
            description = "Ideological basis of Pakistan, making of Pakistan, land and environment, and history.",
            iconType = SubjectIconType.PAK_STUDIES,
            chapters = listOf(
                Chapter(
                    id = "c9_pak_ch1",
                    subjectId = "c9_pak",
                    number = 1,
                    title = "Ideological Basis of Pakistan",
                    summary = "Meaning and sources of Ideology, Two-Nation Theory, Allama Iqbal's Allahabad Address, and Quaid-e-Azam's vision.",
                    notes = listOf(
                        StudyNote(
                            id = "c9_pak_ch1_n1",
                            heading = "Elements of Pakistan's Ideology",
                            body = "The ideology of Pakistan is rooted in Islam: belief in Oneness of Allah, equality, fraternity, social justice, and democratic values.",
                            keyPoint = "Allama Iqbal presented the vision of a separate Muslim state in 1930 at Allahabad."
                        )
                    ),
                    solvedExercises = listOf(
                        SolvedExercise(
                            id = "c9_pak_ch1_ex1",
                            exerciseTitle = "Timeline Checkpoint",
                            question = "Identify the key milestone dates in Chapter 1.",
                            steps = listOf(
                                "1930 — Allama Iqbal's Presidential Address at Allahabad.",
                                "23 March 1940 — Lahore Resolution (Pakistan Resolution) passed.",
                                "14 August 1947 — Emergence of Pakistan."
                            ),
                            finalAnswer = "1930 → 1940 → 1947"
                        )
                    ),
                    mcqs = listOf(
                        McqItem(
                            id = "c9_pak_ch1_mcq1",
                            question = "Allama Iqbal delivered his famous Allahabad Address in:",
                            options = listOf("1928", "1930", "1935", "1940"),
                            correctIndex = 1,
                            explanation = "Allama Iqbal delivered the Allahabad Address on 29 December 1930.",
                            isImportant = true,
                            pastPaperTag = "BISE Lahore 2024"
                        )
                    ),
                    shortQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_pak_ch1_sq1",
                            type = QuestionType.SHORT,
                            question = "What is meant by Two-Nation Theory?",
                            answer = "Two-Nation Theory means that Hindus and Muslims living in the Subcontinent were two distinct nations with different religions, cultures, traditions, and social values, and could not merge into one nation.",
                            isImportant = true,
                            pastPaperTag = "BISE Rawalpindi 2024"
                        )
                    ),
                    longQuestions = listOf(
                        QuestionAnswer(
                            id = "c9_pak_ch1_lq1",
                            type = QuestionType.LONG,
                            question = "Explain the Ideology of Pakistan in the light of Quaid-e-Azam's statements.",
                            answer = "Quaid-e-Azam Muhammad Ali Jinnah clearly articulated that Muslims are a nation by every definition of the word, possessing their own distinctive culture, civilization, language, laws, and moral code. He emphasized Islam as a complete code of life and envisioned Pakistan as a modern welfare state where minorities enjoy complete religious freedom and equal citizenship.",
                            isImportant = true,
                            marks = 8
                        )
                    )
                )
            )
        )
    )
}

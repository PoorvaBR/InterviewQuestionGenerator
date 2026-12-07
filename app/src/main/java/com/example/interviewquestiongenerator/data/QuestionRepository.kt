package com.example.interviewquestiongenerator.data
class QuestionRepository {

    private val questions = listOf(
        // ===== JAVA =====
        Question(
            "Java",
            "What is OOP?",
            "Object Oriented Programming is a programming paradigm based on objects and classes. It includes 4 main concepts: Encapsulation, Inheritance, Polymorphism, and Abstraction.",
            "Easy",
            listOf("OOP", "Fundamentals")
        ),

        Question(
            "Java",
            "What is Encapsulation?",
            "Encapsulation is the bundling of data (variables) and methods together into a single unit called a class. It allows data hiding and access control through getters and setters.",
            "Easy",
            listOf("OOP", "Encapsulation")
        ),

        Question(
            "Java",
            "Explain Inheritance with an example.",
            "Inheritance is a mechanism where a subclass acquires properties and methods from a parent class. Example: class Employee extends Person - Employee inherits name, age from Person.",
            "Easy",
            listOf("OOP", "Inheritance")
        ),

        Question(
            "Java",
            "What is Polymorphism? Explain its types.",
            "Polymorphism means 'many forms'. Two types: (1) Compile-time/Static (Method Overloading) - same method name different parameters, (2) Runtime/Dynamic (Method Overriding) - child class overrides parent method.",
            "Medium",
            listOf("OOP", "Polymorphism")
        ),

        Question(
            "Java",
            "What is Abstraction?",
            "Abstraction is the process of hiding complex implementation details and showing only the necessary features. Achieved through abstract classes and interfaces.",
            "Medium",
            listOf("OOP", "Abstraction")
        ),

        Question(
            "Java",
            "Difference between Array and ArrayList?",
            "Array: Fixed size, contains elements of same type, slower insertion/deletion. ArrayList: Dynamic size, flexible, faster operations, uses generics.",
            "Easy",
            listOf("Collections", "Data Structures")
        ),

        Question(
            "Java",
            "What is the difference between HashSet and TreeSet?",
            "HashSet: Uses hash table, no ordering, O(1) operations, allows null. TreeSet: Sorted order (Red-Black tree), O(log n) operations, no null values.",
            "Medium",
            listOf("Collections", "Data Structures")
        ),

        Question(
            "Java",
            "Explain HashMap and its internal working.",
            "HashMap stores key-value pairs using hash function. Uses array of buckets. Hash code determines index. Collisions handled by linked list/red-black tree. Load factor = 0.75.",
            "Hard",
            listOf("Collections", "HashMap")
        ),

        Question(
            "Java",
            "What are the advantages of Generics?",
            "Type safety at compile time, eliminates casting, enables generic algorithms, improves performance, helps in code reusability.",
            "Medium",
            listOf("Generics", "Advanced")
        ),

        Question(
            "Java",
            "What is the Stream API and its benefits?",
            "Stream API enables functional programming. Benefits: Lazy evaluation, parallel processing, immutability, compact syntax. Operations: filter, map, reduce, collect.",
            "Hard",
            listOf("Java 8", "Functional Programming")
        ),

        Question(
            "Java",
            "Explain Exception Handling in Java.",
            "Exception handling uses try-catch-finally blocks. Checked exceptions (IOException) must be caught. Unchecked exceptions (NullPointerException) can be caught. Finally block always executes.",
            "Medium",
            listOf("Exception Handling", "Error Handling")
        ),

        Question(
            "Java",
            "What is the difference between String, StringBuilder, and StringBuffer?",
            "String: Immutable, thread-safe but slow. StringBuilder: Mutable, fast, not thread-safe. StringBuffer: Mutable, slower than StringBuilder, thread-safe.",
            "Medium",
            listOf("String", "Immutability")
        ),

        // ===== ANDROID =====
        Question(
            "Android",
            "What is an Activity?",
            "An Activity is a single screen user interface component. It represents one screen in an Android app. Every Activity extends AppCompatActivity. Implements lifecycle methods like onCreate, onStart, onResume.",
            "Easy",
            listOf("Android Components", "Lifecycle")
        ),

        Question(
            "Android",
            "Explain the Activity Lifecycle.",
            "onCreate -> onStart -> onResume (running) -> onPause -> onStop -> onDestroy. onRestart can be called. onPause: pause animations/sensors. onResume: resume animations.",
            "Medium",
            listOf("Android Lifecycle", "Activity")
        ),

        Question(
            "Android",
            "What is an Intent?",
            "An Intent is a messaging object for communication between Android components. Types: Explicit (specific component) and Implicit (action). Used for starting activities, services, broadcasts.",
            "Easy",
            listOf("Android Components", "Intent")
        ),

        Question(
            "Android",
            "What is a Fragment?",
            "A Fragment is a reusable UI component representing a portion of an Activity. Fragments have their own lifecycle. Can be added/removed dynamically. Always exists within an Activity.",
            "Medium",
            listOf("Android Components", "UI")
        ),

        Question(
            "Android",
            "What is RecyclerView and why use it?",
            "RecyclerView is an advanced version of ListView for displaying large datasets efficiently. Recycles views, reduces memory usage. Uses Adapter and ViewHolder pattern.",
            "Easy",
            listOf("Android UI", "RecyclerView")
        ),

        Question(
            "Android",
            "What is ViewModel and its benefits?",
            "ViewModel stores and manages UI-related data. Survives configuration changes. Lifecycle-aware. Prevents memory leaks. Part of Android Architecture Components.",
            "Medium",
            listOf("Architecture", "MVVM")
        ),

        Question(
            "Android",
            "What is LiveData?",
            "LiveData is lifecycle-aware data holder. Observes data changes and notifies observers. Only updates active observers. Prevents memory leaks. Used with ViewModel.",
            "Medium",
            listOf("Architecture", "Data Binding")
        ),

        Question(
            "Android",
            "What is the difference between Service and IntentService?",
            "Service: Runs on main thread, must manually stop. IntentService: Runs on separate thread, auto-stops after work. Better for background tasks.",
            "Medium",
            listOf("Android Components", "Services")
        ),

        Question(
            "Android",
            "Explain Room Database.",
            "Room is SQLite abstraction layer providing compile-time SQL verification. Components: Entity, DAO, Database. Provides migration support, LiveData integration.",
            "Hard",
            listOf("Database", "Architecture")
        ),

        Question(
            "Android",
            "What is Retrofit and how does it work?",
            "Retrofit is HTTP client library for REST APIs. Converts API endpoints into Java interfaces. Uses annotations for defining requests. Built on OkHttp.",
            "Medium",
            listOf("Networking", "REST")
        ),

        // ===== DATA STRUCTURES & ALGORITHMS =====
        Question(
            "DSA",
            "Explain Big O Notation.",
            "Big O describes time/space complexity. O(1): Constant. O(n): Linear. O(n²): Quadratic. O(log n): Logarithmic. O(n log n): Linearithmic. Used to analyze algorithm efficiency.",
            "Easy",
            listOf("Complexity Analysis", "DSA Fundamentals")
        ),

        Question(
            "DSA",
            "What is the difference between Stack and Queue?",
            "Stack (LIFO): Last element added is first removed. Queue (FIFO): First element added is first removed. Stack: push/pop. Queue: enqueue/dequeue.",
            "Easy",
            listOf("Data Structures", "Linear")
        ),

        Question(
            "DSA",
            "Explain Binary Search and its requirements.",
            "Binary Search finds element in sorted array. Time Complexity: O(log n). Requirements: Array must be sorted. Divides array in half each iteration.",
            "Easy",
            listOf("Searching", "Algorithms")
        ),

        Question(
            "DSA",
            "Explain different Sorting Algorithms.",
            "Bubble Sort: O(n²), compares adjacent. Quick Sort: O(n log n) avg, divide-conquer. Merge Sort: O(n log n), stable. Heap Sort: O(n log n). Selection Sort: O(n²).",
            "Medium",
            listOf("Sorting", "Algorithms")
        ),

        Question(
            "DSA",
            "What is a Binary Search Tree?",
            "BST is a binary tree where left child < parent < right child. Enables fast search, insert, delete (O(log n) avg). Unbalanced BST degrades to O(n).",
            "Medium",
            listOf("Trees", "Data Structures")
        ),

        Question(
            "DSA",
            "What is the difference between DFS and BFS?",
            "DFS (Depth-First): Uses stack, explores deep first, good for backtracking. BFS (Breadth-First): Uses queue, explores level by level, finds shortest path.",
            "Medium",
            listOf("Graph Algorithms", "Traversal")
        ),

        Question(
            "DSA",
            "Explain Dijkstra's Algorithm.",
            "Dijkstra finds shortest path from source to all vertices. Greedy algorithm using priority queue. Time: O((V+E)log V). Handles weighted graphs with non-negative weights.",
            "Hard",
            listOf("Graph Algorithms", "Shortest Path")
        ),

        Question(
            "DSA",
            "What is a Linked List and its advantages?",
            "Linked List: Chain of nodes with data and next pointer. Advantages: Dynamic size, efficient insertion/deletion. Disadvantages: No random access, extra memory for pointers.",
            "Easy",
            listOf("Data Structures", "Linear")
        ),

        Question(
            "DSA",
            "Explain Hash Tables and collision handling.",
            "Hash Table maps keys to indices. Collisions: (1) Chaining - linked list at index, (2) Open addressing - find another empty spot. Load factor determines resize.",
            "Medium",
            listOf("Data Structures", "Hashing")
        ),

        // ===== DATABASE / SQL =====
        Question(
            "SQL",
            "What are the different types of SQL Joins?",
            "INNER JOIN: Common records. LEFT JOIN: All left table + matching right. RIGHT JOIN: All right table + matching left. FULL OUTER JOIN: All records from both.",
            "Easy",
            listOf("SQL", "Database")
        ),

        Question(
            "SQL",
            "What is Normalization and its types?",
            "Normalization reduces redundancy. 1NF: Atomic values. 2NF: No partial dependency. 3NF: No transitive dependency. BCNF: Stricter 3NF. Improves data integrity.",
            "Medium",
            listOf("Database Design", "SQL")
        ),

        Question(
            "SQL",
            "Explain Primary Key and Foreign Key.",
            "Primary Key: Unique identifier, no nulls, one per table. Foreign Key: References Primary Key of another table, maintains referential integrity.",
            "Easy",
            listOf("Database", "Constraints")
        ),

        Question(
            "SQL",
            "What is the difference between DELETE, TRUNCATE, and DROP?",
            "DELETE: Removes rows, can be rolled back, slower. TRUNCATE: Removes all rows, faster, resets identity. DROP: Removes table structure and data.",
            "Medium",
            listOf("SQL", "Database Operations")
        ),

        Question(
            "SQL",
            "What are indexes and why use them?",
            "Indexes accelerate query performance. Types: Primary (unique), Composite (multiple columns), Full-text. Trade-off: Faster queries, slower inserts/updates, extra storage.",
            "Medium",
            listOf("Database Optimization", "SQL")
        ),

        Question(
            "SQL",
            "Explain Stored Procedures and Triggers.",
            "Stored Procedure: Pre-compiled SQL code, accepts parameters, returns values. Trigger: Auto-executes on INSERT/UPDATE/DELETE, maintains data integrity.",
            "Hard",
            listOf("Database", "Advanced SQL")
        ),

        Question(
            "SQL",
            "What are ACID properties?",
            "Atomicity: All or nothing. Consistency: Valid state. Isolation: Independent transactions. Durability: Permanent after commit. Ensures data reliability.",
            "Hard",
            listOf("Database Transactions", "Concepts")
        ),

        // ===== SYSTEM DESIGN =====
        Question(
            "System Design",
            "What is Scalability?",
            "Scalability: System handles increasing load. Vertical: Add resources to single machine. Horizontal: Add more machines. Horizontal scaling is more flexible.",
            "Medium",
            listOf("System Design", "Concepts")
        ),

        Question(
            "System Design",
            "Explain Load Balancing.",
            "Load Balancer distributes traffic across servers. Types: Round Robin, Least Connection, IP Hash. Prevents single point of failure, improves availability.",
            "Medium",
            listOf("System Design", "Architecture")
        ),

        Question(
            "System Design",
            "What is Caching and its types?",
            "Caching stores frequently accessed data. Client-side cache (browser), CDN cache (content), Server-side cache (Redis, Memcached). Reduces latency, improves performance.",
            "Medium",
            listOf("System Design", "Performance")
        ),

        Question(
            "System Design",
            "Explain Database Replication and Sharding.",
            "Replication: Copy data to multiple servers for redundancy. Sharding: Partition data across servers by key. Improves availability and scalability.",
            "Hard",
            listOf("System Design", "Database")
        ),

        // ===== HR / BEHAVIORAL =====
        Question(
            "HR",
            "Tell me about yourself.",
            "Share your background, education, relevant skills, professional experience, achievements, and why you're interested in the position. Keep it 2-3 minutes, focus on relevance.",
            "Easy",
            listOf("Behavioral", "Self Presentation")
        ),

        Question(
            "HR",
            "Why should we hire you?",
            "Highlight your unique skills, relevant experience, problem-solving abilities, how you add value, your work ethic, and alignment with company values.",
            "Medium",
            listOf("Behavioral", "Motivation")
        ),

        Question(
            "HR",
            "What are your strengths?",
            "Mention 2-3 key strengths with examples: Communication, Leadership, Teamwork, Problem-solving, Adaptability, Technical skills relevant to role.",
            "Easy",
            listOf("Behavioral", "Self Assessment")
        ),

        Question(
            "HR",
            "What are your weaknesses?",
            "Choose real weakness, explain steps taken to improve, show self-awareness. Examples: Public speaking (joined Toastmasters), Perfectionism (learning delegation).",
            "Medium",
            listOf("Behavioral", "Self Assessment")
        ),

        Question(
            "HR",
            "Where do you see yourself in 5 years?",
            "Share career goals: Growth in technical skills, leadership role, domain expertise. Show ambition, learning mindset. Align with company trajectory.",
            "Medium",
            listOf("Behavioral", "Career Planning")
        ),

        Question(
            "HR",
            "Describe a challenging situation you handled.",
            "Use STAR method: Situation, Task, Action, Result. Show problem-solving, resilience, teamwork. Be specific with outcomes and metrics.",
            "Hard",
            listOf("Behavioral", "Problem Solving")
        ),

        Question(
            "HR",
            "Why do you want to join our company?",
            "Show company research: Products, values, culture, growth potential. Connect your goals with company mission. Show genuine interest.",
            "Medium",
            listOf("Behavioral", "Motivation")
        ),

        Question(
            "HR",
            "How do you handle conflicts with teammates?",
            "Show communication skills: Listen actively, understand perspective, find common ground, escalate if needed. Focus on win-win solutions.",
            "Medium",
            listOf("Behavioral", "Teamwork")
        ),

        Question(
            "HR",
            "Tell me about a time you worked in a team.",
            "Highlight: Collaboration, communication, contribution, achieving goals together. Show you're not just a solo performer but a team player.",
            "Easy",
            listOf("Behavioral", "Teamwork")
        ),

        Question(
            "HR",
            "What is your learning approach?",
            "Show continuous learning: Courses, documentation, communities, practice. Mention recent learnings. Demonstrate growth mindset and curiosity.",
            "Medium",
            listOf("Behavioral", "Growth Mindset")
        )
    )

    fun getRandomQuestion(category: String): Question {
        return questions.filter {
            it.category == category
        }.randomOrNull() ?: questions[0]
    }

    fun getQuestionsByDifficulty(category: String, difficulty: String): Question {
        return questions.filter {
            it.category == category && it.difficulty == difficulty
        }.randomOrNull() ?: getRandomQuestion(category)
    }

    fun getCategories(): List<String> {
        return questions.map { it.category }.distinct().sorted()
    }

    fun getQuestionsByCategory(category: String): List<Question> {
        return questions.filter { it.category == category }
    }

    fun getTotalQuestions(): Int = questions.size

    fun getQuestionsByCategoryAndDifficulty(category: String, difficulty: String): List<Question> {
        return questions.filter { it.category == category && it.difficulty == difficulty }
    }

    fun getQuestionStats(category: String): QuestionStats {
        val categoryQuestions = getQuestionsByCategory(category)
        return QuestionStats(
            categoryName = category,
            totalQuestions = categoryQuestions.size,
            viewedQuestions = 0,
            easyCount = categoryQuestions.count { it.difficulty == "Easy" },
            mediumCount = categoryQuestions.count { it.difficulty == "Medium" },
            hardCount = categoryQuestions.count { it.difficulty == "Hard" }
        )
    }
}

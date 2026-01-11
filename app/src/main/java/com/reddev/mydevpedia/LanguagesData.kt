package com.reddev.mydevpedia

object LanguagesData {
    private val languages = arrayOf(
        Language(
            "Java",
            "Old Native Android",
            R.drawable.java,
            "Java is a high-level, class-based, object-oriented programming language that is designed to have as few implementation dependencies as possible.",
            """
            public class HelloWorld {
                public static void main(String[] args) {
                    System.out.println("Hello, World!");
                }
            }
            """.trimIndent(),
            R.color.color_java
        ),
        Language(
            "Kotlin",
            "Modern Native Android",
            R.drawable.kotlin,
            "Kotlin is a cross-platform, statically typed, general-purpose programming language with type inference.",
            """
            fun main() {
                println("Hello, World!")
            }
            """.trimIndent(),
            R.color.color_kotlin
        ),
        Language(
            "Python",
            "Data Science & AI",
            R.drawable.python,
            "Python is an interpreted, high-level and general-purpose programming language.",
            """print("Hello, World!")""",
            R.color.color_python
        ),
        Language(
            "JavaScript",
            "Web Development",
            R.drawable.javascript,
            "JavaScript, often abbreviated as JS, is a programming language that conforms to the ECMAScript specification.",
            """console.log("Hello, World!");""",
            R.color.color_javascript
        ),
        Language(
            "C++",
            "Game & System",
            R.drawable.c,
            "C++ is a general-purpose programming language created by Bjarne Stroustrup as an extension of the C programming language, or \"C with Classes\".",
            """
            #include <iostream>

            int main() {
                std::cout << "Hello World!";
                return 0;
            }
            """.trimIndent(),
            R.color.color_cpp
        ),
        Language(
            "PHP",
            "Backend Web",
            R.drawable.php,
            "PHP is a general-purpose scripting language especially suited to web development.",
            """
            <?php
                echo "Hello, pecut AI!";
            ?>
            """.trimIndent(),
            R.color.color_php
        ),
        Language(
            "Swift",
            "iOS Development",
            R.drawable.swift,
            "Swift is a general-purpose, multi-paradigm, compiled programming language developed by Apple Inc. and the open-source community.",
            """print("Hello, Gib Run")""",
            R.color.color_swift
        ),
        Language(
            "Dart",
            "Flutter",
            R.drawable.dart,
            "Dart is a client-optimized programming language for apps on multiple platforms.",
            """
            void main() {
              print('Hello, sawit DB!');
            }
            """.trimIndent(),
            R.color.color_dart
        ),
        Language(
            "Go",
            "Golang/Google",
            R.drawable.go,
            "Go is a statically typed, compiled programming language designed at Google by Robert Griesemer, Rob Pike, and Ken Thompson.",
            """
            package main

            import "fmt"

            func main() {
                fmt.Println("Hello, joco ui!")
            }
            """.trimIndent(),
            R.color.color_go
        ),
        Language(
            "SQL",
            "Database",
            R.drawable.sql,
            "SQL is a domain-specific language used in programming and designed for managing data held in a relational database management system.",
            "SELECT 'Hello, atmin!';",
            R.color.color_sql
        )
    )

    val listData: ArrayList<Language>
        get() {
            val list = arrayListOf<Language>()
            for (language in languages) {
                list.add(language)
            }
            return list
        }
}

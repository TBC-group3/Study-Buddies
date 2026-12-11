---
title: StudyBuddies

---

# **StudyBuddies**

## Table of Contents

1. [App Overview](#App-Overview)
1. [Product Spec](#Product-Spec)
1. [Wireframes](#Wireframes)
1. [Build Notes](#Build-Notes)

## App Overview

### Description 

**StudyBuddies is a simple study app that helps students prepare for tests and quizzes. Users can create digital flashcards by adding questions and answers for different subjects. They can review their flashcards anytime to practice remembering important information and improve their understanding of class materials.**

### App Evaluation

- **Category: Education/Productivity**
- **Mobile: Students can use the app on their phones to study anywhere, whether they are at home, school, or on the go.**
- **Story: StudyBuddy gives students an easy way to create and review flashcards without needing paper study materials. It helps make studying more convenient and organized.**
- **Market: High school and college students could use this app to study for different subjects, quizzes, and exams.**
- **Habit: Students could use the app a few times a week to review their flashcards, especially when preparing for upcoming tests.**
- **Scope: V1 will allow users to create and view flashcards. V2 will allow users to organize flashcards by subject. V3 will add a feature to flip flashcards to reveal answers. V4 could add simple multiple-choice practice quizzes.**

## Product Spec

### 1. User Features (Required and Optional)

Required Features:

- Users can create digital flashcards by entering a question and its corresponding answer.
- Users can save flashcards to access and review them later.
- Users can view a list of their saved flashcards.
- Users can select an individual flashcard to view its question and answer.
- Users can delete flashcards they no longer need.
- Users can access previously saved flashcards when they reopen the app

Stretch Features:

- Users can organize flashcards into different subjects or categories (e.g., Biology, History, and Mathematics).
- Users can flip flashcards to reveal the answer on the opposite side.
- Users can take multiple-choice practice quizzes using questions retrieved from an external API.
- Users can select quiz categories and difficulty levels.
- Users can view their final quiz scores and track their study progress.
- Users can search for specific flashcards using keywords or subject categories.

### 2. Chosen API(s)

- Open Trivia Database API – Get Trivia Questions: https://opentdb.com/api.php?amount=5&type=multiple
  - Supports the optional feature allowing users to take multiple-choice practice quizzes.
  - Retrieves trivia questions, correct answers, and incorrect answer choices.
  - Provides question categories and difficulty levels for practice quizzes.
  - Allows users to select answers and check whether their responses are correct.

- Open Trivia Database API – Get Trivia Categories: https://opentdb.com/api_category.php
  - Supports the optional feature allowing users to choose a category for their practice quizzes.
  - Retrieves available trivia categories and their corresponding category IDs.

- Local Device Storage
  - Supports the required feature allowing users to save and access their created flashcards.
  - Stores flashcard questions and answers so users can retrieve them when they reopen the app.
  - Supports viewing and deleting previously saved flashcards.

### 3. User Interaction

Required Feature

- Create Flashcards
  - User selects the "Create Flashcards" button on the home screen.
    => The app displays input fields for entering a question and its corresponding answer.
  - User enters a question and answer into the provided fields.
    => The information is entered into the flashcard form.
  - User selects the "Save Flashcard" button.
    => The flashcard is saved to local device storage.
    
- View Saved Flashcards
  - User selects the "My Flashcards" or "View Flashcards" option.
    => The app displays a list of previously saved flashcards.
  - User selects an individual flashcard.
    => The app displays the selected flashcard's question and answer.
    
- Delete Flashcards
  - User opens their saved flashcard collection.
    => The app displays their saved flashcards.
  - User selects the flashcard they want to delete and chooses the "Delete" option.
    => The selected flashcard is removed from the collection.

- Access Previously Saved Flashcards
  - User closes and reopens the StudyBuddies app.
    => Previously saved flashcards are retrieved from local device storage.
  - User navigates to their flashcard collection.
    => The app displays their previously saved flashcards.



Stretch Features (Optional)

- Organize Flashcards by Subject
  - User selects the "Add Subject" or "Choose Subject" option.
    => The app displays available subjects or allows the user to create a new subject.
  - User selects a subject when creating a flashcard.
    => The flashcard is saved under the selected subject.
  - User selects a subject from their collection.
    => The app displays flashcards associated with that subject.

- Flip Flashcards to Reveal Answers
  - User opens a saved flashcard.
    => The app displays the question on the front of the flashcard.
  - User taps the flashcard or selects the "Flip Card" button.
    => The flashcard flips to reveal the corresponding answer.
  - User selects the "Next" button.
    => The app displays the next flashcard.

- Take Multiple-Choice Practice Quizzes
  - User selects the "Practice Quiz" option.
    => The app retrieves quiz questions from the Open Trivia Database API.
  - User selects a quiz category and difficulty level.
    => The app displays questions based on the selected options.
  - User selects an answer from the multiple-choice options.
    => The app indicates whether the selected answer is correct or incorrect.
  - User completes the quiz.
    => The app displays the user's final quiz score.

- Track Study Progress
  - User completes a practice quiz.
    => The app records the user's quiz score.
  - User navigates to the "Study Progress" section.
    => The app displays previously recorded quiz scores and study progress.



## Wireframes

<!-- Add picture of your hand sketched wireframes in this section -->

<img width="417" height="330" alt="wireframes_study_buddies" src="https://github.com/user-attachments/assets/231133e0-55eb-4aee-a4b9-b793e7e35c5a" />

<img width="1920" height="1516" alt="image" src="https://github.com/user-attachments/assets/128a8759-d411-4df4-b654-9c27a46e72bd" />



### [BONUS] Digital Wireframes & Mockups

### [BONUS] Interactive Prototype

## Build Notes

Here's a place for any other notes on the app, it's creation 
process, or what you learned this unit!  

For Milestone 2, include **2+ Videos/GIFs** of the build process here!

## License

Copyright 2026 TBC Group

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.

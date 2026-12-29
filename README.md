# Phone Store Search

[![Tests](https://github.com/IShauryaI/PhoneApp-ACC/actions/workflows/test.yml/badge.svg)](https://github.com/IShauryaI/PhoneApp-ACC/actions/workflows/test.yml)
[![Java](https://img.shields.io/github/languages/top/IShauryaI/PhoneApp-ACC)](https://github.com/IShauryaI/PhoneApp-ACC)

A phone store that runs in the terminal, written in Java. It shows how search features work, with no outside libraries.

## What it does

- **Search** 44 phones by brand or model
- **Fix spelling:** `samsang galxy` finds Samsung Galaxy, using Levenshtein edit distance
- **Complete words:** `ga` suggests Galaxy
- **Sort** phones by battery, camera, RAM, screen size, water rating or Bluetooth version
- **Most searched:** counts how often each phone was found
- **Find contact details** in text with regular expressions: emails, phone numbers and links

## Run it

You need Java 17 or newer.

```bash
git clone https://github.com/IShauryaI/PhoneApp-ACC.git
cd PhoneApp-ACC
javac -d out src/PhoneStore.java src/PhoneStoreTest.java
java -cp out PhoneStore
```

```text
==== Phone Store Menu ====
1. Search the phones
2. View all the features
3. View all the Phones
4. Most searched Phones
5. Exit
```

## Test it

```bash
java -cp out PhoneStoreTest
```

## How it works

| Part | Method |
| --- | --- |
| Spelling | Edit distance table: the fewest letters to add, remove or change |
| Word completion | Compares the start of each word in the dictionary |
| Search count | Hash map from phone to number of searches |
| Contact details | Regular expressions |

The phones are written in the code. Prices are from release day, and the store contact page is made up.

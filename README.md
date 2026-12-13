
# Project: String Encryption and Decryption

![Project Image](screenshots/image.jpg)

## Prepared By:

Isabekova Altynai

## Contents
- Presentation
- Video
- [Description](#description)
- [Algorithms](#algorithms)
- [Java Concepts](#java-concepts)
- [Screenshots](#screenshots)
- [Tests](#tests)
- [Conclusion](#conclusion)

### Presentation Link

Click [here](https://canva.link/gvrx2g3j0585jo6) to open my presentation.

### Video Link

Click [here](https://canva.link/fleise9zoi9wmam) to watch my project demonstration.

### Description

This **project** is about String Encryption and Decryption.

The program is written in **Java**.

The main purpose of this project is to encrypt and decrypt text using two classical encryption algorithms: Caesar Cipher and Vigenère Cipher.

The program allows users to:
- Encrypt text using Caesar Cipher.
- Decrypt text using Caesar Cipher.
- Encrypt text using Vigenère Cipher.
- Decrypt text using Vigenère Cipher.

The program also preserves uppercase and lowercase letters and keeps spaces, numbers, and punctuation unchanged.

### Algorithms

**1. Caesar Cipher**

Caesar Cipher is an encryption algorithm that shifts each English letter by a fixed number of positions in the alphabet.

For example:

- Original text: HELLO
- Key: 3
- Encrypted text: KHOOR

During decryption, each letter is shifted backward using the same key.

**2. Vigenère Cipher**

Vigenère Cipher uses a keyword instead of one numerical key.

Each letter of the keyword determines the shift for the corresponding message letter. The keyword repeats until the entire message is processed.

For example:

- Original text: HELLO
- Keyword: KEY
- Encrypted text: RIJVS

During decryption, the same keyword is used to restore the original message.

### Java Concepts

During this project, I used the following Java concepts:

- `String` — to store messages and keywords.
- `char` — to process individual characters.
- `Scanner` — to read user input.
- `StringBuilder` — to build encrypted and decrypted messages.
- `for` loops — to process each character.
- `while` loops — to repeat the program menu.
- `if/else` — to check conditions.
- `Character` methods — to check and convert characters.
- Modulo operator `%` — to handle alphabet wraparound.

### Screenshots

Add screenshots of your program in this section.

**Main Menu**

![Main Menu](screenshots/mainmenu.png)

**Caesar Encryption**

![Caesar Encryption](screenshots/caesarencryption.png)

**Caesar Decryption**

![Caesar Decryption](screenshots/caesardecryption.png)

**Vigenère Encryption**

![Vigenere Encryption](screenshots/vigenereencryption.png)

**Vigenère Decryption**

![Vigenere Decryption](screenshots/vigeneredecryption.png)

**Invalid Keyword**

![Invalid Keyword](screenshots/invalidkeyword.png)

### Tests

I prepared 11 test cases to check whether the program works correctly.

The tests cover:

1. Caesar encryption.
2. Caesar decryption.
3. Caesar cipher with key 0.
4. Alphabet wraparound.
5. Caesar encryption with spaces, punctuation, and numbers.
6. Vigenère encryption.
7. Vigenère decryption.
8. Vigenère encryption with mixed uppercase and lowercase letters.
9. Vigenère with a one-letter keyword.
10. Invalid Vigenère keyword.
11. Empty Vigenère keyword.

All test cases are saved in separate input and output files.

### Conclusion

In conclusion, this project helped me understand how strings and characters work in Java.

I successfully implemented two encryption algorithms: Caesar Cipher and Vigenère Cipher.

I also practiced using methods, loops, conditions, StringBuilder, Scanner, and character operations.

The project contains 12 methods and 11 test cases.

Overall, this assignment improved my Java programming skills and helped me understand the basic principles of encryption and decryption.

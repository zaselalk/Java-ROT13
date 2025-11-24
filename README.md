# Java-ROT13

A simple Java implementation of the ROT13 cipher encryption algorithm.

## About ROT13

ROT13 ("rotate by 13 places") is a simple letter substitution cipher that replaces a letter with the 13th letter after it in the alphabet. ROT13 is a special case of the Caesar cipher which was developed in ancient Rome.

Since there are 26 letters in the English alphabet, ROT13 is its own inverse; that is, to undo ROT13, the same algorithm is applied. This means the same function can be used for both encryption and decryption.

### Example

```
Original: Asela
Encrypted: Nfryn
Decrypted: Asela
```

## Features

- Encrypts text using the ROT13 cipher algorithm
- Preserves case (uppercase/lowercase) of letters
- Non-alphabetic characters remain unchanged
- Self-inverting: applying ROT13 twice returns the original text

## Requirements

- Java Development Kit (JDK) 8 or higher
- No external dependencies required

## Installation

1. Clone the repository:
```bash
git clone https://github.com/zaselalk/Java-ROT13.git
cd Java-ROT13
```

## Usage

### Compile the Program

```bash
javac src/ROT13.java
```

### Run the Program

```bash
java -cp src ROT13
```

This will run the example in the `main` method, which encrypts the string "Asela" and then decrypts it back.

### Using the Encryption Method

You can use the `encrypt()` method in your own code:

```java
// To encrypt a string
String encrypted = ROT13.encrypt("Hello World");
System.out.println(encrypted); // Output: Uryyb Jbeyq

// To decrypt (apply ROT13 again)
String decrypted = ROT13.encrypt(encrypted);
System.out.println(decrypted); // Output: Hello World
```

## Code Structure

The project contains a single class:

- **ROT13.java**: Contains the main method and the `encrypt()` method that implements the ROT13 cipher algorithm

### How It Works

The `encrypt()` method:
1. Iterates through each character in the input string
2. Checks if the character is a letter
3. If it's a letter, shifts it by 13 positions in the alphabet (wrapping around if necessary)
4. Preserves the case of the letter (uppercase stays uppercase, lowercase stays lowercase)
5. Non-letter characters are left unchanged

## Contributing

Contributions are welcome! Feel free to submit issues or pull requests.

## License

This project is available as open source. Feel free to use and modify as needed.

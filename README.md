# QR Code Generator

A simple JavaFX desktop application to generate QR codes from text or URLs.  
Built with **Java 21**, **Maven**, **JavaFX**, and **ZXing**.

---

## Features
- Enter any text or URL in the input field.
- Generate a QR code by clicking the **Generate** button.
- View the QR code directly in the application.
- Save the QR code as an image file (PNG).

---

## Requirements
- **Java 21** (LTS version recommended)  
- **Maven** (for dependency management and build)  

Dependencies such as **JavaFX** and **ZXing** are automatically handled by Maven.

---

## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/creativeusername6/qr-code-generator.git
   cd qr-code-generator
2. Build the project with Maven:
    ```bash
    mvn clean install
3. Run the application:
    ```bash
    mvn javafx:run
---

## Usage

- Enter a URL or text in the input field.
- Click **Generate** to display the QR code.
- Optionally, click **Download** to download the QR code as a PNG file.

---

## License

This project uses the **Apache License 2.0**, as required by the **ZXing library**.
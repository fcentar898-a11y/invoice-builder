# Instant Quote, Invoice & Contract Builder (Java Spring Boot)

A clean, fast, and self-hosted web application for freelancers, agencies, and contractors to generate professional **Invoices**, **Quotes/Estimates**, and **Service Contracts** in PDF format.

## Key Features
- **3 Document Types:** Switch between Invoice, Quote/Estimate, and Service Contract.
- **Custom Branding:** Upload your company logo (PNG/JPG) and choose from 4 color themes.
- **Auto-Save Profile:** Automatically remembers business details, payment instructions, tax rate, and currency in the browser.
- **Dynamic Line Items:** Add/remove unlimited items with real-time subtotal, tax, and total calculation.
- **Multi-Currency Support:** USD ($), EUR (€), and GBP (£).
- **Instant PDF Export:** Server-side HTML-to-PDF rendering using OpenHTMLtoPDF.

## Quick Start (Local)
1. Make sure you have **Java 21** and **Maven** installed.
2. Run the application:
   ```bash
   mvn spring-boot:run
   ```
3. Open your browser at `http://localhost:8080`.

## Quick Deploy (Docker)
```bash
docker build -t invoice-builder .
docker run -p 8080:8080 invoice-builder
```

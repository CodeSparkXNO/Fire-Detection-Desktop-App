# Fire Detection Desktop Application

## Project Overview
This project is a Java-based Desktop Application that detects fire using a laptop camera or CCTV camera and sends alerts to the user through Email notifications.

The system continuously monitors video frames using OpenCV image processing techniques and identifies fire-like regions based on color detection and pixel analysis.

---

## Objectives
- Detect fire automatically using camera input
- Reduce false fire detection
- Send instant alerts to user
- Provide real-time monitoring system

---

## Technologies Used
- Java
- OpenCV Library
- Java Swing (GUI)
- JavaMail API
- SMTP Email Service
- VS Code

---

## Features
- Real-time camera monitoring
- Fire pixel detection algorithm
- Fire confirmation using multiple frames
- Alarm sound alert
- Email notification system
- Desktop GUI interface

---

## Fire Detection Working

1. Camera captures live frames.
2. Frames converted into HSV color space.
3. Fire color range (Red/Orange/Yellow) detected.
4. Fire pixels counted.
5. If fire pixels exceed threshold for multiple frames:
   - Fire confirmed
   - Alarm triggered
   - Email alert sent

---

## Email Alert Implementation

Email alerts are implemented using **JavaMail API**.

### Steps Used in Code:

1. Gmail SMTP server configuration
2. App Password generated using Google 2-Step Verification.
3. Email is sent automatically when fire is detected.

---

## Email Security
- Gmail 2-Step Verification enabled
- App Password used instead of main password
- Secure SMTP authentication

---

## Input Sources
- Laptop Webcam
- CCTV Camera (RTSP URL supported)

---

## How to Run
1. Install Java JDK
2. Add OpenCV libraries
3. Add JavaMail and Activation JAR files
4. Run FireDetectionApp.java

---

## Future Enhancements
- SMS Alerts
- WhatsApp Notifications
- Cloud Monitoring
- AI-based Fire Detection
- Mobile Application Integration

---

## Developed By
Nisha Mahajan 

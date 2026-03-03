import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.VideoCapture;

import javax.swing.*;
import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;


public class FireDetectionApp extends JFrame {
//to load opencv
    static {
        System.load("C:/opencv/build/java/x64/opencv_java4120.dll");
    }

//variables declaration
    private boolean fireAlreadyDetected = false;
    private int fireFrameCount = 0;
    private Clip alarmClip;

    private JLabel statusLabel;
//constructor of main class
    public FireDetectionApp() {

    setTitle("Fire Detection System");
    setSize(420, 200);

    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    setLocationRelativeTo(null);

    setLayout(new BorderLayout());

        JLabel title = new JLabel("Real-Time Fire Monitoring", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.BLACK);

        statusLabel = new JLabel("Status: SAFE", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        statusLabel.setForeground(Color.GREEN);

        add(title, BorderLayout.NORTH);
        add(statusLabel, BorderLayout.CENTER);

        setVisible(true);

//It can outo start detection
        startFireDetection();
    }

//thread of camera
    private void startFireDetection() {

        new Thread(() -> {

    // 0 = laptop camera
     // CCTV example:
    // VideoCapture camera = new VideoCapture("rtsp://user:pass@ip:554/stream");
            VideoCapture camera = new VideoCapture(0);

            if (!camera.isOpened()) {
                System.out.println("Camera not opened");
                return;
            }

            Mat frame = new Mat();

            while (true) {

                if (!camera.read(frame)) break;

                detectFire(frame);

                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            camera.release();
        }).start();
    }

//logic for fire detection
    private void detectFire(Mat frame) {

        Mat hsv = new Mat();
        Imgproc.cvtColor(frame, hsv, Imgproc.COLOR_BGR2HSV);

    // strong fire hsv range
        Scalar lowerFire = new Scalar(0, 100, 100);
        Scalar upperFire = new Scalar(50, 255, 255);

        Mat fireMask = new Mat();
        Core.inRange(hsv, lowerFire, upperFire, fireMask);

        int firePixels = Core.countNonZero(fireMask);

     System.out.println("Fire pixels: " + firePixels);

    // Frame
        if (firePixels > 17000) {
            fireFrameCount++;
        } 
    else {
            fireFrameCount = 0;
            fireAlreadyDetected = false;
            statusLabel.setText("Status: SAFE");
            statusLabel.setForeground(Color.GREEN);
        }

        // real fire comfermation
    if (fireFrameCount > 12 && !fireAlreadyDetected) {
            fireAlreadyDetected = true;

            System.out.println("FIRE DETECTED!!!");
            statusLabel.setText(" FIRE DETECTED!!!");
            statusLabel.setForeground(Color.RED);

            playSound();
            logFireEvent();
            EmailAlert.sendEmail();
        }
    }

    //Alarm 
    private void playSound() {
        try {
            File soundFile = new File("alarm.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

            alarmClip = AudioSystem.getClip();
            alarmClip.open(audioStream);
            alarmClip.start();

    // Stop after 5 sec
            new Thread(() -> {
                try {
                    Thread.sleep(5000);
                    alarmClip.stop();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();

        } catch (Exception e) {
            System.out.println("Sound error: " + e.getMessage());
        }
    }

    // log for fire event
    private void logFireEvent() {
        try {
            FileWriter writer = new FileWriter("fire_logs.txt", true);
            writer.write("Fire detected at: " + LocalDateTime.now() + "\n");
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public class EmailAlert {

    public static void sendEmail() {

        final String senderEmail = "abc@gmail.com";//Your Email id
        final String appPassword = ""; // paste app password
        final String receiverEmail = "abc@gmail.com"; // can be same

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(senderEmail, appPassword);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(receiverEmail));
            message.setSubject("FIRE ALERT DETECTED!!!");
            message.setText("Fire detected at: " + java.time.LocalDateTime.now());

            Transport.send(message);
            System.out.println("Email Sent Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



    // Main function
    public static void main(String[] args) {
        new FireDetectionApp();
    }
}
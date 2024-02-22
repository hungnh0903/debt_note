/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpSession;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Random;
import javax.imageio.ImageIO;


/**
 *
 * @author PC
 */
@WebServlet(name = "CaptchaServlet", urlPatterns = {"/CaptchaServlet"})
public class CaptchaServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        HttpSession session = request.getSession();
        generateCaptcha(response, session);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    private static final int CAPTCHA_WIDTH = 200;
    private static final int CAPTCHA_HEIGHT = 50;
    private static final int FONT_SIZE = 40;
    private static final int NUMBER_OF_DIGITS = 4;

    public static void generateCaptcha(HttpServletResponse response, HttpSession session) throws IOException {
        String captchaText = generateRandomNumberString(NUMBER_OF_DIGITS);
        session.setAttribute("captcha", captchaText);

        BufferedImage bufferedImage = new BufferedImage(CAPTCHA_WIDTH, CAPTCHA_HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics graphics = bufferedImage.getGraphics();
        
        addNoiseBackground(graphics);

        // Set background color
        
        graphics.setColor(Color.BLACK);
        graphics.fillRect(0, 0, CAPTCHA_WIDTH, CAPTCHA_HEIGHT);

        // Set font and color for the text
        Font font = new Font("Rubik Burned", Font.BOLD, FONT_SIZE);
        graphics.setFont(font);
        graphics.setColor(Color.BLACK);

        // Add more noise to the background
        addNoise(graphics, 50);
        

        // Draw the text on the image with more distortion
        drawDistortedText(graphics, captchaText, 5);
       // drawHorizontalLines(graphics, 5,4);
        
        response.setContentType("image/png");
        ServletOutputStream outputStream = response.getOutputStream();
        ImageIO.write(bufferedImage, "png", outputStream);
        outputStream.close();
        
        
    }

//    private static void drawHorizontalLines(Graphics graphics, int numberOfLines, int lineWidth) {
//    Random random = new Random();
//    for (int i = 0; i < numberOfLines; i++) {
//        int y = random.nextInt(CAPTCHA_HEIGHT);
//        graphics.setColor(getRandomColor());
//        
//        // Draw a wider line
//        for (int j = 0; j < lineWidth; j++) {
//            graphics.drawLine(0, y + j, CAPTCHA_WIDTH, y + j);
//        }
//    }
//}
        private static void addNoiseBackground(Graphics graphics) {
        Random random = new Random();
        for (int i = 0; i < CAPTCHA_WIDTH; i++) {
            for (int j = 0; j < CAPTCHA_HEIGHT; j++) {
                if (random.nextDouble() < 0.05) {
                    graphics.setColor(getRandomColor());
                    graphics.fillRect(i, j, 1, 1);
                }
            }
        }
    }

    private static void addNoise(Graphics graphics, int numberOfNoise) {
        Random random = new Random();
        for (int i = 0; i < numberOfNoise; i++) {
            int x = random.nextInt(CAPTCHA_WIDTH);
            int y = random.nextInt(CAPTCHA_HEIGHT);
            int size = random.nextInt(5) + 1;
            graphics.setColor(getRandomColor());
            graphics.fillRect(x, y, size, size);
        }
    }

    private static void drawDistortedText(Graphics graphics, String text, int distortionLevel) {
        Random random = new Random();
        for (int i = 0; i < text.length(); i++) {
            int x = i * (CAPTCHA_WIDTH / NUMBER_OF_DIGITS) + random.nextInt(10);
            int y = CAPTCHA_HEIGHT / 2 + random.nextInt(20);
            int fontSize = FONT_SIZE + random.nextInt(10);
            Font distortedFont = new Font("Rubik Burned", Font.BOLD, fontSize);
            graphics.setFont(distortedFont);
            graphics.setColor(getRandomColor());
            
            // Add more distortion to the text
            for (int j = 0; j < distortionLevel; j++) {
                int deltaX = random.nextInt(5) - 2;
                int deltaY = random.nextInt(5) - 2;
                graphics.drawString(String.valueOf(text.charAt(i)), x + deltaX, y + deltaY);
            }
        }
    }

    private static Color getRandomColor() {
        Random random = new Random();
        int red = random.nextInt(256);
        int green = random.nextInt(256);
        int blue = random.nextInt(256);
        return new Color(red, green, blue);
    }

    private static String generateRandomNumberString(int length) {
        Random random = new Random();
        StringBuilder captcha = new StringBuilder();
        for (int i = 0; i < length; i++) {
            captcha.append(random.nextInt(10)); // Generate a random digit (0-9)
        }
        return captcha.toString();
    }

}


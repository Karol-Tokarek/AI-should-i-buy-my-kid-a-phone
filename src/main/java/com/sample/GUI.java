package com.sample;

import java.awt.Component;
import java.util.concurrent.CancellationException;
import javax.swing.*;

public class GUI {

    public String zapytaj(String pytanie, String[] odpowiedzi) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextArea tekst = poleTekstowe(pytanie);
        tekst.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(tekst);

        ButtonGroup grupa = new ButtonGroup();

        for (String odpowiedz : odpowiedzi) {
            String napis = odpowiedz.replace("&", "&amp;")
                    .replace("<", "&lt;").replace(">", "&gt;");

            JRadioButton przycisk = new JRadioButton(
                    "<html><body style='width: 410px'>" 
                    + napis + "</body></html>");

            przycisk.setActionCommand(odpowiedz);
            przycisk.setAlignmentX(Component.LEFT_ALIGNMENT);
            grupa.add(przycisk);
            panel.add(przycisk);
        }

        while (true) {
            int wybor = JOptionPane.showConfirmDialog(null, panel,
                    "Expert system", JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (wybor != JOptionPane.OK_OPTION) {
                throw new CancellationException();
            }

            if (grupa.getSelection() != null) {
                return grupa.getSelection().getActionCommand();
            }

            JOptionPane.showMessageDialog(null, 
                    "Please select an answer.");
        }
    }

    public void wyswietl(String tekst) {
        JOptionPane.showMessageDialog(null, poleTekstowe(tekst),
                "Final recommendation", JOptionPane.INFORMATION_MESSAGE);
    }

    private JTextArea poleTekstowe(String tekst) {
        JTextArea pole = new JTextArea(tekst);
        pole.setColumns(40);
        pole.setEditable(false);
        pole.setOpaque(false);
        pole.setLineWrap(true);
        pole.setWrapStyleWord(true);
        pole.setFont(UIManager.getFont("Label.font"));
        return pole;
    }
}
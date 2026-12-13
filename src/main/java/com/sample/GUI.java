package com.sample;

import java.awt.Dimension;
import java.awt.Component;
import java.util.concurrent.CancellationException;
import javax.swing.*;
import java.awt.Toolkit;
import javax.swing.*;
public class GUI {

    public String zapytaj(String pytanie, String[] odpowiedzi) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextArea tekst = poleTekstowe(pytanie);
        tekst.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(tekst);
        panel.add(Box.createVerticalStrut(15));

        ButtonGroup grupa = new ButtonGroup();

        int szerokosc = Math.min(900,
                Toolkit.getDefaultToolkit().getScreenSize().width - 150);

        for (String odpowiedz : odpowiedzi) {
            String napis = odpowiedz.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;");

            JRadioButton przycisk = new JRadioButton(
                    "<html><div style='width: " + (szerokosc - 80) + "px;'>"
                    + napis + "</div></html>");

            przycisk.setActionCommand(odpowiedz);
            przycisk.setAlignmentX(Component.LEFT_ALIGNMENT);

            grupa.add(przycisk);
            panel.add(przycisk);

            panel.add(Box.createVerticalStrut(8));
        }

        JScrollPane scroll = new JScrollPane(panel);

        scroll.setBorder(null);

        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        scroll.setPreferredSize(new Dimension(
                szerokosc,
                Math.min(panel.getPreferredSize().height + 20,
                        Toolkit.getDefaultToolkit().getScreenSize().height - 250)
        ));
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

        JTextArea pole = new JTextArea(tekst);

        pole.setEditable(false);
        pole.setOpaque(false);
        pole.setLineWrap(true);
        pole.setWrapStyleWord(true);
        pole.setFont(UIManager.getFont("Label.font"));

        int szerokosc = 500;
        pole.setSize(szerokosc, Short.MAX_VALUE);
        pole.setPreferredSize(new Dimension(
                szerokosc,
                pole.getPreferredSize().height
        ));

        JOptionPane.showMessageDialog(
                null,
                pole,
                "Final recommendation",
                JOptionPane.INFORMATION_MESSAGE
        );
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
package com.sample;

import java.awt.Dimension;
import java.awt.Component;
import java.util.concurrent.CancellationException;
import javax.swing.*;
import java.awt.Toolkit;
import java.awt.Dimension;
import java.awt.Component;
import java.awt.FontMetrics;
import javax.swing.*;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class GUI {

    public String zapytaj(String pytanie, String[] odpowiedzi) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        int ekranSzerokosc = Toolkit.getDefaultToolkit().getScreenSize().width;

        FontMetrics metryki = panel.getFontMetrics(UIManager.getFont("Label.font"));
        int najdluzszy = 0;

        for (String linia : pytanie.split("\\R")) {
            najdluzszy = Math.max(najdluzszy, metryki.stringWidth(linia));
        }

        for (String odpowiedz : odpowiedzi) {
            for (String linia : odpowiedz.split("\\R")) {
                najdluzszy = Math.max(najdluzszy, metryki.stringWidth(linia));
            }
        }

        int szerokosc = Math.min(
                Math.min(Math.max(350, najdluzszy + 100), 600),
                ekranSzerokosc - 150
        );

        JTextArea tekst = poleTekstowe(pytanie);

        tekst.setSize(szerokosc - 40, Short.MAX_VALUE);
        tekst.setPreferredSize(new Dimension(
                szerokosc - 40,
                tekst.getPreferredSize().height
        ));

        tekst.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(tekst);
        panel.add(Box.createVerticalStrut(15));

        ButtonGroup grupa = new ButtonGroup();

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
        		JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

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

        int ekranSzerokosc = Toolkit.getDefaultToolkit().getScreenSize().width;

        FontMetrics metryki = pole.getFontMetrics(pole.getFont());
        int najdluzszy = 0;

        for (String linia : tekst.split("\\R")) {
            najdluzszy = Math.max(najdluzszy, metryki.stringWidth(linia));
        }

        int szerokosc = Math.min(
                Math.max(350, najdluzszy + 80),
                ekranSzerokosc - 80
        );
        pole.setSize(szerokosc - 40, Short.MAX_VALUE);
        pole.setPreferredSize(new Dimension(
                szerokosc - 40,
                pole.getPreferredSize().height
        ));

        Object[] przyciski = {"OK", "Ask Again"};

        JOptionPane opcja = new JOptionPane(
                pole,
                JOptionPane.INFORMATION_MESSAGE,
                JOptionPane.DEFAULT_OPTION,
                null,
                przyciski,
                przyciski[0]
        );

        JDialog dialog = opcja.createDialog("Final recommendation");
        dialog.setVisible(true);

        Object wybor = opcja.getValue();
        dialog.dispose();

        if ("Ask Again".equals(wybor)) {
            SwingUtilities.invokeLater(() -> {
                KieServices ks = KieServices.Factory.get();
                KieContainer kContainer = ks.getKieClasspathContainer();
                KieSession kSession = kContainer.newKieSession("ksession-rules");

                try {
                    kSession.setGlobal("gui", this);
                    kSession.fireAllRules();
                } finally {
                    kSession.dispose();
                }
            });
        }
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

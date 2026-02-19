import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

public class MentalHealthSimulatorGUI {
    JFrame fr;
    JPanel mp;
    CardLayout cl;
    Map<String, User> users = new HashMap<>();
    User cu;
    JTextField unF, ageF;
    JLabel mL, sL, skL, wL;
    static final Color P = new Color(102, 126, 234), S = new Color(118, 75, 162), A = new Color(255, 107, 107),
            OK = new Color(76, 175, 80), W = new Color(255, 152, 0), BG = new Color(245, 247, 250);

    public static void main(String[] a) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        SwingUtilities.invokeLater(MentalHealthSimulatorGUI::new);
    }

    MentalHealthSimulatorGUI() {
        load();
        fr = new JFrame("Mental Health Simulator");
        fr.setDefaultCloseOperation(3);
        fr.setSize(1000, 700);
        fr.setLocationRelativeTo(null);
        fr.setExtendedState(6);
        cl = new CardLayout();
        mp = new JPanel(cl) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                gp((Graphics2D) g.create(), this);
            }
        };
        buildMenu();
        buildLogin();
        buildReg();
        buildDash();
        fr.add(mp);
        fr.setVisible(true);
    }

    void gp(Graphics2D g, JComponent c) {
        g.setPaint(new GradientPaint(0, 0, BG, c.getWidth(), c.getHeight(), new Color(230, 235, 250)));
        g.fillRect(0, 0, c.getWidth(), c.getHeight());
        g.dispose();
    }

    JPanel gpn(Color a, Color b) {
        return new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, a, getWidth(), getHeight(), b));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
    }

    JButton b(String t, Color c) {
        JButton b = new JButton(t);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", 1, 16));
        b.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setMaximumSize(new Dimension(250, 50));
        b.setAlignmentX(.5f);
        b.setCursor(new Cursor(12));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b.setBackground(c.darker());
            }

            public void mouseExited(MouseEvent e) {
                b.setBackground(c);
            }
        });
        return b;
    }

    JButton fb(String t) {
        JButton b = new JButton(t);
        b.setBackground(new Color(235, 240, 255));
        b.setForeground(new Color(50, 50, 80));
        b.setFont(new Font("Arial", 1, 14));
        b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(P),
                BorderFactory.createEmptyBorder(20, 15, 20, 15)));
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setCursor(new Cursor(12));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b.setBackground(new Color(220, 225, 250));
                b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(P, 2),
                        BorderFactory.createEmptyBorder(18, 13, 18, 13)));
            }

            public void mouseExited(MouseEvent e) {
                b.setBackground(new Color(235, 240, 255));
                b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(P),
                        BorderFactory.createEmptyBorder(20, 15, 20, 15)));
            }
        });
        return b;
    }

    JTextField tf() {
        JTextField f = new JTextField(20);
        f.setMaximumSize(new Dimension(300, 40));
        f.setFont(new Font("Arial", 0, 16));
        f.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        return f;
    }

    JPanel ir(String l, JTextField f) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, 0));
        p.setBackground(Color.WHITE);
        JLabel lb = new JLabel(l + " ");
        lb.setFont(new Font("Arial", 1, 16));
        lb.setForeground(new Color(70, 70, 70));
        p.add(lb);
        p.add(f);
        p.setAlignmentX(.5f);
        return p;
    }

    JPanel hd(String t, String s) {
        JPanel h = gpn(P, S);
        h.setLayout(new BoxLayout(h, 1));
        h.setOpaque(true);
        h.setPreferredSize(new Dimension(1000, 150));
        if (!t.isEmpty()) {
            JLabel tl = new JLabel(t);
            tl.setFont(new Font("Arial", 1, 28));
            tl.setForeground(Color.WHITE);
            tl.setAlignmentX(.5f);
            tl.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));
            JLabel sl = new JLabel(s);
            sl.setFont(new Font("Arial", 0, 16));
            sl.setForeground(new Color(255, 255, 255, 200));
            sl.setAlignmentX(.5f);
            h.add(tl);
            h.add(sl);
        }
        return h;
    }

    JDialog dlg(String t, int w, int h) {
        JDialog d = new JDialog(fr, t, true);
        d.setLayout(new BorderLayout());
        d.setSize(w, h);
        d.setLocationRelativeTo(fr);
        return d;
    }

    JLabel sl(String t, Color c) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", 1, 16));
        l.setForeground(Color.WHITE);
        l.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)));
        l.setBackground(c);
        l.setOpaque(true);
        return l;
    }

    void msg(String m) {
        JOptionPane.showMessageDialog(fr, m, "Error", 0);
    }

    void info(String m, String t) {
        JOptionPane.showMessageDialog(fr, m, t, 1);
    }

    JPanel form() {
        JPanel f = new JPanel();
        f.setLayout(new BoxLayout(f, 1));
        f.setBackground(Color.WHITE);
        f.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)));
        return f;
    }

    void buildMenu() {
        JPanel p = gpn(P, S);
        p.setLayout(new BoxLayout(p, 1));
        p.setOpaque(true);
        JLabel t = new JLabel("Mental Health Simulator");
        t.setFont(new Font("Arial", 1, 36));
        t.setForeground(Color.WHITE);
        t.setAlignmentX(.5f);
        t.setBorder(BorderFactory.createEmptyBorder(50, 0, 30, 0));
        JLabel s = new JLabel("Your journey to mental wellness starts here");
        s.setFont(new Font("Arial", 0, 18));
        s.setForeground(new Color(255, 255, 255, 200));
        s.setAlignmentX(.5f);
        s.setBorder(BorderFactory.createEmptyBorder(0, 0, 50, 0));
        JButton l = b("Login", OK), r = b("Register", P), x = b("Exit", A);
        l.addActionListener(e -> cl.show(mp, "login"));
        r.addActionListener(e -> cl.show(mp, "reg"));
        x.addActionListener(e -> {
            save();
            System.exit(0);
        });
        p.add(Box.createVerticalGlue());
        p.add(t);
        p.add(s);
        p.add(Box.createVerticalStrut(50));
        p.add(l);
        p.add(Box.createVerticalStrut(20));
        p.add(r);
        p.add(Box.createVerticalStrut(20));
        p.add(x);
        p.add(Box.createVerticalGlue());
        mp.add(p, "main");
    }

    void buildLogin() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, 1));
        p.setBackground(BG);
        JPanel f = form();
        unF = tf();
        JButton lb = b("Login", OK), bb = b("Back", new Color(150, 150, 150));
        lb.addActionListener(e -> {
            String u = unF.getText().trim();
            if (u.isEmpty()) {
                msg("Enter username.");
                return;
            }
            if (!users.containsKey(u)) {
                msg("User not found.");
                return;
            }
            cu = users.get(u);
            upd();
            cl.show(mp, "dash");
        });
        bb.addActionListener(e -> cl.show(mp, "main"));
        f.add(ir("Username:", unF));
        f.add(Box.createVerticalStrut(30));
        f.add(lb);
        f.add(Box.createVerticalStrut(20));
        f.add(bb);
        p.add(hd("User Login", "Welcome back!"));
        p.add(Box.createVerticalStrut(30));
        p.add(f);
        p.add(Box.createVerticalGlue());
        mp.add(p, "login");
    }

    void buildReg() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, 1));
        p.setBackground(BG);
        JPanel f = form();
        unF = tf();
        ageF = tf();
        JButton rb = b("Register", OK), bb = b("Back", new Color(150, 150, 150));
        rb.addActionListener(e -> {
            String u = unF.getText().trim(), ag = ageF.getText().trim();
            if (u.isEmpty() || ag.isEmpty()) {
                msg("Fill all fields.");
                return;
            }
            try {
                int a = Integer.parseInt(ag);
                if (a < 1 || a > 120) {
                    msg("Valid age 1-120.");
                    return;
                }
                if (users.containsKey(u)) {
                    msg("Username exists.");
                    return;
                }
                cu = new User(u, a);
                users.put(u, cu);
                info("Registration successful!", "Success");
                upd();
                cl.show(mp, "dash");
            } catch (NumberFormatException x) {
                msg("Enter valid age.");
            }
        });
        bb.addActionListener(e -> cl.show(mp, "main"));
        f.add(ir("Username:", unF));
        f.add(Box.createVerticalStrut(20));
        f.add(ir("Age:", ageF));
        f.add(Box.createVerticalStrut(30));
        f.add(rb);
        f.add(Box.createVerticalStrut(20));
        f.add(bb);
        p.add(hd("Register", "Join your mental health journey!"));
        p.add(Box.createVerticalStrut(30));
        p.add(f);
        p.add(Box.createVerticalGlue());
        mp.add(p, "reg");
    }

    void buildDash() {
        JPanel d = new JPanel(new BorderLayout());
        d.setBackground(BG);
        JPanel h = hd("", "");
        h.setLayout(new BoxLayout(h, 1));
        wL = new JLabel("Welcome!");
        wL.setFont(new Font("Segoe UI", 1, 28));
        wL.setForeground(Color.WHITE);
        wL.setAlignmentX(.5f);
        JPanel st = new JPanel(new FlowLayout(1, 30, 10));
        st.setOpaque(false);
        mL = sl("Neutral", OK);
        sL = sl("Stress: 5/10", W);
        skL = sl("Streak: 0", A);
        st.add(mL);
        st.add(sL);
        st.add(skL);
        h.add(wL);
        h.add(Box.createVerticalStrut(20));
        h.add(st);
        JPanel m = new JPanel(new GridLayout(4, 3, 20, 20));
        m.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        m.setBackground(BG);
        for (String i : new String[] { "Track Mood", "Stress Management", "Breathing", "Journal", "Progress",
                "Meditation", "Gratitude", "Sleep", "Activities", "Games" }) {
            JButton bt = fb(i);
            bt.addActionListener(e -> feat(i));
            m.add(bt);
        }
        JButton lo = b("Logout", A);
        lo.addActionListener(e -> {
            cu = null;
            cl.show(mp, "main");
        });
        JPanel bp = new JPanel();
        bp.setBackground(BG);
        bp.add(lo);
        d.add(h, BorderLayout.NORTH);
        d.add(m, BorderLayout.CENTER);
        d.add(bp, BorderLayout.SOUTH);
        mp.add(d, "dash");
    }

    void upd() {
        if (cu == null)
            return;
        wL.setText("Welcome, " + cu.un + "!");
        mL.setText(cu.mood().n);
        sL.setText("Stress: " + cu.str + "/10");
        skL.setText("Streak: " + cu.stk);
    }

    void feat(String i) {
        try {
            switch (i) {
                case "Track Mood":
                    fMood();
                    break;
                case "Stress Management":
                    fStress();
                    break;
                case "Breathing":
                    fBreathe();
                    break;
                case "Journal":
                    fJournal();
                    break;
                case "Progress":
                    fProgress();
                    break;
                case "Meditation":
                    fMeditate();
                    break;
                case "Gratitude":
                    fGratitude();
                    break;
                case "Sleep":
                    fSleep();
                    break;
                case "Activities":
                    fActivity();
                    break;
                case "Games":
                    fGames();
                    break;
            }
        } catch (Throwable t) {
            t.printStackTrace();
            msg(t.getMessage());
        }
    }

    void fMood() {
        String[] o = { "Happy (10)", "Calm (8)", "Neutral (5)", "Sad (3)", "Anxious (2)", "Angry (1)" };
        String[] n = { "Happy", "Calm", "Neutral", "Sad", "Anxious", "Angry" };
        int[] sc = { 10, 8, 5, 3, 2, 1 };
        int c = JOptionPane.showOptionDialog(fr, "How are you feeling?", "Mood", 0, 3, null, o, o[2]);
        if (c >= 0 && c < 6) {
            cu.addMood(n[c], sc[c]);
            upd();
            info("Mood: " + n[c], "Tracked");
        }
    }

    void fStress() {
        String[] a = { "Deep Breathing (-2)", "Meditation (-3)", "Exercise (-4)", "Social (-2)" };
        int c = JOptionPane.showOptionDialog(fr, "Choose activity:", "Stress", 0, 3, null, a, a[0]);
        if (c >= 0) {
            cu.str = Math.max(0, cu.str - (c == 0 ? 2 : c == 1 ? 3 : c == 2 ? 4 : 2));
            upd();
            info("Stress reduced!", "Done");
        }
    }

    void fBreathe() {
        JDialog d = dlg("Breathing", 400, 300);
        JPanel cp = new JPanel();
        cp.setLayout(new BoxLayout(cp, 1));
        cp.setBackground(BG);
        cp.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel bl = new JLabel("Breathe In...");
        bl.setFont(new Font("Arial", 1, 24));
        bl.setForeground(OK);
        bl.setAlignmentX(.5f);
        JButton st = b("Start", OK);
        st.addActionListener(e -> {
            new javax.swing.Timer(3000, new ActionListener() {
                boolean in = true;
                int c = 0;

                public void actionPerformed(ActionEvent ev) {
                    if (c >= 10) {
                        ((javax.swing.Timer) ev.getSource()).stop();
                        bl.setText("Complete!");
                        return;
                    }
                    bl.setText(in ? "Breathe In..." : "Breathe Out...");
                    bl.setForeground(in ? OK : P);
                    in = !in;
                    c++;
                }
            }).start();
        });
        cp.add(bl);
        cp.add(Box.createVerticalStrut(30));
        cp.add(st);
        d.add(cp);
        d.setVisible(true);
    }

    void fJournal() {
        String e = JOptionPane.showInputDialog(fr, "Write your thoughts:", "Journal", 2);
        if (e != null && !e.trim().isEmpty()) {
            cu.jrn.add(e.trim());
            info("Saved!", "Journal");
        }
    }

    void fProgress() {
        StringBuilder sb = new StringBuilder("Progress:\n\nUser: " + cu.un + "\nAge: " + cu.age + "\nStreak: " + cu.stk
                + "\nMood entries: " + cu.mn.size() + "\nJournal: " + cu.jrn.size() + "\nGratitude: " + cu.grt.size()
                + "\nSleep: " + cu.slp.size() + "\nStress: " + cu.str + "/10\nAvg mood: " + cu.avg());
        info(sb.toString(), "Progress");
    }

    void fMeditate() {
        String[] d = { "5 min", "10 min", "15 min", "20 min" };
        int c = JOptionPane.showOptionDialog(fr, "Duration:", "Meditate", 0, 3, null, d, d[1]);
        if (c < 0)
            return;
        int mins = (c + 1) * 5;
        JDialog dl = dlg("Meditation", 400, 300);
        JPanel cp = new JPanel();
        cp.setLayout(new BoxLayout(cp, 1));
        cp.setBackground(BG);
        cp.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel tl = new JLabel(mins + ":00");
        tl.setFont(new Font("Arial", 1, 48));
        tl.setForeground(P);
        tl.setAlignmentX(.5f);
        JButton st = b("Stop", A);
        javax.swing.Timer tm = new javax.swing.Timer(1000, new ActionListener() {
            int r = mins * 60;

            public void actionPerformed(ActionEvent e) {
                if (r <= 0) {
                    ((javax.swing.Timer) e.getSource()).stop();
                    tl.setText("Done!");
                    tl.setForeground(OK);
                    st.setText("Close");
                    return;
                }
                tl.setText(String.format("%d:%02d", r / 60, r % 60));
                r--;
            }
        });
        st.addActionListener(e -> {
            tm.stop();
            dl.dispose();
        });
        cp.add(tl);
        cp.add(Box.createVerticalStrut(30));
        cp.add(st);
        dl.add(cp);
        tm.start();
        dl.setVisible(true);
    }

    void fGratitude() {
        String[] p = { "What made you smile?", "3 things you're thankful for", "Who helped you?",
                "What's going well?" };
        int c = JOptionPane.showOptionDialog(fr, "Choose prompt:", "Gratitude", 0, 3, null, p, p[0]);
        if (c >= 0) {
            String r = JOptionPane.showInputDialog(fr, p[c], "Gratitude", 2);
            if (r != null && !r.trim().isEmpty()) {
                cu.grt.add(r.trim());
                info("Saved!", "Gratitude");
            }
        }
    }

    void fSleep() {
        JDialog d = dlg("Sleep", 500, 350);
        JPanel cp = new JPanel();
        cp.setLayout(new BoxLayout(cp, 1));
        cp.setBackground(BG);
        cp.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JTextField bed = tf(), wake = tf();
        JSlider q = new JSlider(1, 10, 7);
        q.setMajorTickSpacing(1);
        q.setPaintTicks(true);
        q.setPaintLabels(true);
        JButton sv = b("Save", OK), cn = b("Cancel", new Color(150, 150, 150));
        sv.addActionListener(e -> {
            if (!bed.getText().isEmpty() && !wake.getText().isEmpty()) {
                cu.slp.add(bed.getText() + "|" + wake.getText() + "|" + q.getValue());
                info("Sleep saved!", "Done");
                d.dispose();
            }
        });
        cn.addActionListener(e -> d.dispose());
        cp.add(ir("Bedtime (HH:MM):", bed));
        cp.add(Box.createVerticalStrut(10));
        cp.add(ir("Wake (HH:MM):", wake));
        cp.add(Box.createVerticalStrut(10));
        cp.add(q);
        cp.add(Box.createVerticalStrut(15));
        cp.add(sv);
        cp.add(Box.createVerticalStrut(10));
        cp.add(cn);
        d.add(cp);
        d.setVisible(true);
    }

    void fActivity() {
        String[] a = { "Walk in nature", "Listen to music", "Read a book", "Try drawing", "Cook a recipe",
                "Practice yoga", "Call a friend", "Play a game" };
        int c = JOptionPane.showOptionDialog(fr, "Boost your mood:", "Activities", 0, 1, null, a, a[0]);
        if (c >= 0)
            info("Great choice! " + a[c], "Selected");
    }

    void fGames() {
        JDialog d = dlg("Games Hub", 700, 500);
        d.add(hd("Games", "Have fun!"), BorderLayout.NORTH);
        JPanel g = new JPanel(new GridLayout(2, 2, 20, 20));
        g.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        g.setBackground(BG);
        JButton r = fb("Reaction Test"), n = fb("Number Tap"), cm = fb("Color Match"), m = fb("Memory (soon)");
        r.addActionListener(e -> gReact());
        n.addActionListener(e -> gNum());
        cm.addActionListener(e -> gColor());
        g.add(r);
        g.add(n);
        g.add(cm);
        g.add(m);
        d.add(g);
        JButton c = b("Close", A);
        c.addActionListener(e -> d.dispose());
        JPanel bp = new JPanel();
        bp.setBackground(BG);
        bp.add(c);
        d.add(bp, BorderLayout.SOUTH);
        d.setVisible(true);
    }

    void gColor() {
        JDialog d = dlg("Color Match", 650, 400);
        d.add(hd("Color Match", "Word match font color?"), BorderLayout.NORTH);
        JPanel c = new JPanel();
        c.setLayout(new BoxLayout(c, 1));
        c.setBackground(BG);
        c.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel pr = new JLabel("Ready...");
        pr.setFont(new Font("Arial", 1, 42));
        pr.setAlignmentX(.5f);
        JLabel sc = new JLabel("Score: 0/10");
        sc.setFont(new Font("Arial", 1, 18));
        sc.setAlignmentX(.5f);
        JPanel bt = new JPanel(new FlowLayout(1, 20, 10));
        bt.setOpaque(false);
        JButton mb = b("Match", OK), mi = b("Mismatch", A);
        bt.add(mb);
        bt.add(mi);
        c.add(pr);
        c.add(Box.createVerticalStrut(15));
        c.add(sc);
        c.add(Box.createVerticalStrut(20));
        c.add(bt);
        d.add(c);
        String[] nm = { "RED", "GREEN", "BLUE", "YELLOW", "ORANGE", "PURPLE" };
        Color[] cl = { Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.ORANGE, new Color(128, 0, 128) };
        int[] rd = { 0 }, s = { 0 };
        boolean[] im = { false };
        Random rn = new Random();
        Runnable nx = () -> {
            int wi = rn.nextInt(6), ci = rn.nextBoolean() ? wi : rn.nextInt(6);
            im[0] = (wi == ci);
            pr.setText(nm[wi]);
            pr.setForeground(cl[ci]);
            sc.setText("Score: " + s[0] + "/10");
        };
        ActionListener av = e -> {
            rd[0]++;
            if (rd[0] > 10) {
                info("Final: " + s[0] + "/10", "Done");
                d.dispose();
                return;
            }
            nx.run();
        };
        javax.swing.Timer t = new javax.swing.Timer(1200, av);
        t.setInitialDelay(500);
        t.start();
        mb.addActionListener(e -> {
            if (im[0])
                s[0]++;
            av.actionPerformed(new ActionEvent(mb, 0, ""));
        });
        mi.addActionListener(e -> {
            if (!im[0])
                s[0]++;
            av.actionPerformed(new ActionEvent(mi, 0, ""));
        });
        d.setVisible(true);
    }

    void gReact() {
        JDialog d = dlg("Reaction Test", 600, 350);
        JPanel a = new JPanel();
        a.setLayout(new BoxLayout(a, 1));
        a.setBackground(BG);
        a.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel st = new JLabel("Get Ready...");
        st.setFont(new Font("Arial", 1, 32));
        st.setForeground(W);
        st.setAlignmentX(.5f);
        JButton go = b("Start", OK), ck = b("Click!", OK);
        go.setAlignmentX(.5f);
        ck.setAlignmentX(.5f);
        ck.setVisible(false);
        final long[] sg = { 0 };
        go.addActionListener(e -> {
            go.setEnabled(false);
            st.setText("Wait...");
            javax.swing.Timer wt = new javax.swing.Timer(1500 + new Random().nextInt(2000), ev -> {
                ck.setVisible(true);
                st.setText("NOW!");
                st.setForeground(OK);
                sg[0] = System.nanoTime();
            });
            wt.setRepeats(false);
            wt.start();
        });
        ck.addActionListener(e -> {
            if (sg[0] == 0)
                return;
            info(String.format("%.1f ms", (System.nanoTime() - sg[0]) / 1e6), "Reaction");
            ck.setVisible(false);
            go.setEnabled(true);
            st.setText("Get Ready...");
            st.setForeground(W);
            sg[0] = 0;
        });
        a.add(st);
        a.add(Box.createVerticalStrut(30));
        a.add(go);
        a.add(Box.createVerticalStrut(15));
        a.add(ck);
        d.add(a);
        d.setVisible(true);
    }

    void gNum() {
        int T = 16;
        java.util.List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= T; i++)
            nums.add(i);
        Collections.shuffle(nums);
        JDialog d = dlg("Number Tap", 700, 600);
        d.add(hd("Number Tap", "Tap 1-" + T + " fast!"), BorderLayout.NORTH);
        JPanel g = new JPanel(new GridLayout(4, 4, 12, 12));
        g.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        g.setBackground(BG);
        JLabel pg = new JLabel("Next: 1");
        pg.setFont(new Font("Arial", 1, 18));
        pg.setHorizontalAlignment(0);
        final int[] nx = { 1 };
        final long[] st = { 0 };
        for (int n : nums) {
            JButton bt = fb(String.valueOf(n));
            bt.addActionListener(e -> {
                int v = Integer.parseInt(((JButton) e.getSource()).getText());
                if (v == nx[0]) {
                    if (nx[0] == 1)
                        st[0] = System.nanoTime();
                    ((JButton) e.getSource()).setEnabled(false);
                    ((JButton) e.getSource()).setBackground(new Color(200, 230, 201));
                    nx[0]++;
                    pg.setText("Next: " + (nx[0] <= T ? nx[0] : "Done"));
                    if (nx[0] > T) {
                        info(String.format("%.2fs", (System.nanoTime() - st[0]) / 1e9), "Great!");
                        d.dispose();
                    }
                }
            });
            g.add(bt);
        }
        d.add(g);
        d.add(pg, BorderLayout.SOUTH);
        d.setVisible(true);
    }

    void save() {
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("users.dat"))) {
            o.writeObject(users);
        } catch (Exception e) {
        }
    }

    @SuppressWarnings("unchecked")
    void load() {
        try (ObjectInputStream i = new ObjectInputStream(new FileInputStream("users.dat"))) {
            users = (Map<String, User>) i.readObject();
        } catch (Exception e) {
            users = new HashMap<>();
        }
    }

    static class User implements Serializable {
        private static final long serialVersionUID = 3L;
        String un;
        int age, str = 5, stk = 0;
        ArrayList<String> mn = new ArrayList<>(), jrn = new ArrayList<>(), grt = new ArrayList<>(),
                slp = new ArrayList<>();
        ArrayList<Integer> ms = new ArrayList<>();

        User(String u, int a) {
            un = u;
            age = a;
        }

        static class M {
            String n;
            int s;

            M(String n, int s) {
                this.n = n;
                this.s = s;
            }
        }

        M mood() {
            return mn.isEmpty() ? new M("Neutral", 5) : new M(mn.get(mn.size() - 1), ms.get(ms.size() - 1));
        }

        void addMood(String n, int s) {
            mn.add(n);
            ms.add(s);
            stk++;
        }

        double avg() {
            if (ms.isEmpty())
                return 0;
            double s = 0;
            for (int v : ms)
                s += v;
            return Math.round(s / ms.size() * 10.0) / 10.0;
        }
    }
}

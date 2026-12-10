package sdams.util;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.text.JTextComponent;

/**
 * One shared look for every screen in SDAMS.
 *
 * install() is called once, when the program starts (LoginForm.main).
 * apply(this) is called in every JFrame's constructor, right after initComponents().
 * It walks through every component on the screen and gives it the team's
 * fonts and colours, so all roles look the same without redesigning any screen.
 */
public final class UITheme {

    // ---- Team colours ----
    public static final Color BACKGROUND = new Color(243, 244, 246);  // window background
    public static final Color SURFACE    = Color.WHITE;               // tables, text boxes
    public static final Color TEXT       = new Color(30, 41, 59);     // normal text
    public static final Color PRIMARY    = new Color(51, 65, 85);     // main buttons
    public static final Color NEUTRAL    = new Color(226, 232, 240);  // Back, Clear, Logout...
    public static final Color DANGER     = new Color(180, 83, 83);    // Delete, Cancel
    public static final Color BORDER     = new Color(203, 213, 225);
    public static final Color HEADER     = new Color(232, 237, 243);  // table headers
    public static final Color SELECTED   = new Color(219, 234, 254);  // selected table row
    public static final Color STRIPE     = new Color(248, 250, 252);  // every second table row

    // ---- Team fonts ----
    private static final String FAMILY = pickFamily();
    public static final Font TITLE   = new Font(FAMILY, Font.BOLD, 24);
    public static final Font HEADING = new Font(FAMILY, Font.BOLD, 16);
    public static final Font BODY    = new Font(FAMILY, Font.PLAIN, 14);
    public static final Font BUTTON  = new Font(FAMILY, Font.BOLD, 13);
    public static final Font SMALL   = new Font(FAMILY, Font.PLAIN, 13);

    private UITheme() { }   // only static methods, so no objects are needed

    /** Called once at start-up: built-in Java look-and-feel plus default fonts for pop-up messages. */
    public static void install() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); // "Metal", part of Java
        } catch (Exception e) {
            // keep whatever look-and-feel is already active
        }
        UIManager.put("OptionPane.messageFont", BODY);
        UIManager.put("OptionPane.buttonFont", BUTTON);
        UIManager.put("OptionPane.background", BACKGROUND);
        UIManager.put("Panel.background", BACKGROUND);
    }

    /**
     * Gives a whole window the team look, then resizes and centres it.
     * The window never becomes smaller than the size its owner gave it in the designer.
     */
    public static void apply(JFrame frame) {
        int designedWidth = frame.getWidth();
        int designedHeight = frame.getHeight();
        Container content = frame.getContentPane();
        content.setBackground(BACKGROUND);
        styleAll(content);
        frame.pack();                          // fonts changed size, so recalculate the window size
        if (!hasTitle(content)) {
            makeTopLabelTitle(content);        // screens whose heading was small still get a proper title
            frame.pack();
        }
        shrinkCutOffText(content);
        frame.pack();
        // Keep the designer's size, only growing the window if the new fonts need more room
        frame.setSize(Math.max(designedWidth, frame.getWidth()), Math.max(designedHeight, frame.getHeight()));
        frame.setLocationRelativeTo(null);     // centre on screen
    }

    // ---- Size shared by every role's main menu ----
    public static final int MENU_WIDTH = 480;
    public static final int MENU_HEIGHT = 400;

    /**
     * Same as apply(), but for a role's main menu: every menu opens at exactly the same size.
     * The menu keeps exactly the layout drawn in the designer, placed in the middle of the window.
     * If a menu ever needs more room than that, it gets the room instead of cutting buttons off.
     */
    public static void applyMenu(JFrame frame) {
        apply(frame);

        // Put the designed menu inside a GridBagLayout panel: a single component in a
        // GridBagLayout keeps its own size and is centred, so extra space goes evenly around it.
        Container designed = frame.getContentPane();
        JPanel centred = new JPanel(new GridBagLayout());
        centred.setBackground(BACKGROUND);
        centred.add(designed);
        frame.setContentPane(centred);

        int needWidth = frame.getPreferredSize().width;
        int needHeight = frame.getPreferredSize().height;
        frame.setSize(Math.max(MENU_WIDTH, needWidth), Math.max(MENU_HEIGHT, needHeight));
        frame.setLocationRelativeTo(null);
    }

    /** Goes through every component inside the container, including nested panels. */
    private static void styleAll(Container container) {
        for (Component c : container.getComponents()) {
            style(c);
            // Drop-down lists and scroll bars contain their own small arrow buttons: leave those alone
            boolean hasOwnParts = c instanceof JComboBox || c instanceof JScrollBar || c instanceof JSpinner;
            if (c instanceof Container && !hasOwnParts) {
                styleAll((Container) c);
            }
        }
    }

    private static boolean hasTitle(Container container) {
        for (Component c : container.getComponents()) {
            if (c instanceof JLabel && TITLE.equals(c.getFont())) {
                return true;
            }
            if (c instanceof Container && hasTitle((Container) c)) {
                return true;
            }
        }
        return false;
    }

    /** If the highest label sits in the top quarter of the window, it is the screen's heading. */
    private static void makeTopLabelTitle(Container content) {
        JLabel top = null;
        int topY = Integer.MAX_VALUE;
        for (JLabel label : allLabels(content, new ArrayList<>())) {
            int y = SwingUtilities.convertPoint(label.getParent(), label.getLocation(), content).y;
            if (label.isVisible() && y < topY) {
                top = label;
                topY = y;
            }
        }
        if (top != null && topY < content.getHeight() / 4) {
            top.setFont(TITLE);
        }
    }

    private static List<JLabel> allLabels(Container container, List<JLabel> found) {
        for (Component c : container.getComponents()) {
            if (c instanceof JLabel) {
                found.add((JLabel) c);
            } else if (c instanceof Container) {
                allLabels((Container) c, found);
            }
        }
        return found;
    }

    /** Where the designer gave a label or button a fixed width, make its text a little smaller instead of cutting it off. */
    private static void shrinkCutOffText(Container container) {
        for (Component c : container.getComponents()) {
            if ((c instanceof JLabel || c instanceof JButton) && c.getWidth() > 0) {
                Font font = c.getFont();
                while (c.getWidth() < c.getPreferredSize().width && font.getSize() > 11) {
                    font = font.deriveFont(font.getSize2D() - 1);
                    c.setFont(font);
                }
            }
            if (c instanceof Container) {
                shrinkCutOffText((Container) c);
            }
        }
    }

    private static void style(Component c) {
        if (c instanceof JLabel) {
            styleLabel((JLabel) c);
        } else if (c instanceof JButton) {
            styleButton((JButton) c);
        } else if (c instanceof JRadioButton || c instanceof JCheckBox) {
            c.setFont(BODY);
            c.setForeground(TEXT);
            ((AbstractButton) c).setOpaque(false);
        } else if (c instanceof JTable) {
            styleTable((JTable) c);
        } else if (c instanceof JTextArea) {
            c.setFont(BODY);
            c.setForeground(TEXT);
            c.setBackground(SURFACE);
        } else if (c instanceof JTextComponent) {          // JTextField, JPasswordField
            JTextComponent field = (JTextComponent) c;
            field.setFont(BODY);
            field.setForeground(TEXT);
            field.setCaretColor(TEXT);
            if (field.isEditable()) {
                field.setBackground(SURFACE);
            }
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER),
                    BorderFactory.createEmptyBorder(3, 6, 3, 6)));
        } else if (c instanceof JComboBox) {
            c.setFont(BODY);
            c.setForeground(TEXT);
            c.setBackground(SURFACE);
        } else if (c instanceof JTabbedPane) {
            c.setFont(BUTTON);
            c.setForeground(TEXT);
            c.setBackground(HEADER);
        } else if (c instanceof JScrollPane) {
            JScrollPane pane = (JScrollPane) c;
            pane.setBorder(BorderFactory.createLineBorder(BORDER));
            pane.getViewport().setBackground(SURFACE);
        } else if (c instanceof JPanel) {
            c.setBackground(BACKGROUND);
        }
        if (c instanceof JComponent) {
            styleTitledBorder(((JComponent) c).getBorder());
        }
    }

    /** Big labels become titles, bold ones become headings, the rest normal text. */
    private static void styleLabel(JLabel label) {
        Font old = label.getFont();
        if (old != null && old.getSize() >= 20) {
            label.setFont(TITLE);
        } else if (old != null && (old.isBold() || old.getSize() >= 17)) {
            label.setFont(HEADING);
        } else {
            label.setFont(BODY);
        }
        label.setForeground(TEXT);
    }

    /** Flat buttons. The colour depends on what the button does. */
    private static void styleButton(JButton button) {
        String text = button.getText() == null ? "" : button.getText().toLowerCase();
        Color background = PRIMARY;
        Color foreground = Color.WHITE;
        if (containsAny(text, "back", "logout", "clear", "reset", "refresh", "view all", "show all")) {
            background = NEUTRAL;
            foreground = TEXT;
        } else if (containsAny(text, "delete", "cancel", "remove")) {
            background = DANGER;
        }

        // Remove hover effects that a screen added itself, so every button behaves the same
        for (MouseListener listener : button.getMouseListeners()) {
            if (listener.getClass().getName().startsWith("sdams.")) {
                button.removeMouseListener(listener);
            }
        }

        button.setUI(new BasicButtonUI());     // plain flat button, same on every computer
        button.setFont(BUTTON);
        button.setBackground(background);
        button.setForeground(foreground);
        button.setOpaque(true);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        final Color normal = background;
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(normal.darker());
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(normal);
            }
        });
    }

    private static void styleTable(JTable table) {
        table.setFont(SMALL);
        table.setForeground(TEXT);
        table.setBackground(SURFACE);
        table.setRowHeight(26);
        table.setGridColor(BORDER);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setSelectionBackground(SELECTED);
        table.setSelectionForeground(TEXT);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setFont(BUTTON);
        table.getTableHeader().setBackground(HEADER);
        table.getTableHeader().setForeground(TEXT);

        // Every second row slightly grey, so long tables are easier to read
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component cell = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    cell.setBackground(row % 2 == 0 ? SURFACE : STRIPE);
                }
                setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6));
                return cell;
            }
        });
    }

    private static void styleTitledBorder(Border border) {
        if (border instanceof TitledBorder) {
            ((TitledBorder) border).setTitleFont(HEADING);
            ((TitledBorder) border).setTitleColor(TEXT);
        }
    }

    private static boolean containsAny(String text, String... words) {
        for (String word : words) {
            if (text.contains(word)) {
                return true;
            }
        }
        return false;
    }

    /** Segoe UI on Windows; any computer without it falls back to Java's standard sans-serif font. */
    private static String pickFamily() {
        String[] installed = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        return Arrays.asList(installed).contains("Segoe UI") ? "Segoe UI" : Font.SANS_SERIF;
    }
}

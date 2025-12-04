package noteapp;

import javax.swing.SwingUtilities;

public class NoteApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NoteEditorFrame frame = new NoteEditorFrame();
            frame.setVisible(true);
        });
    }
}

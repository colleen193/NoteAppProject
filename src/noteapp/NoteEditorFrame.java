package noteapp;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class NoteEditorFrame extends JFrame {

    private final JTextArea textArea;
    private File currentFile;
    private boolean modified;

    public NoteEditorFrame() {
        super("Note App");

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        textArea.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                setModified(true);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                setModified(true);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                setModified(true);
            }
        });

        setJMenuBar(createMenuBar());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (confirmDiscardOrSaveChanges()) {
                    dispose();
                }
            }
        });
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        newItem.addActionListener(e -> newNote());

        JMenuItem openItem = new JMenuItem("Open");
        openItem.addActionListener(e -> openNote());

        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(e -> saveNote());

        JMenuItem saveAsItem = new JMenuItem("Save As");
        saveAsItem.addActionListener(e -> saveNoteAs());

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> {
            if (confirmDiscardOrSaveChanges()) {
                dispose();
            }
        });

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.addSeparator();
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        return menuBar;
    }

    private void newNote() {
        if (!confirmDiscardOrSaveChanges()) {
            return;
        }
        textArea.setText("");
        currentFile = null;
        setModified(false);
        updateTitle();
    }

    private void openNote() {
        if (!confirmDiscardOrSaveChanges()) {
            return;
        }

        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                String content = NoteFileManager.openFile(file);
                textArea.setText(content);
                currentFile = file;
                setModified(false);
                updateTitle();
            } catch (IOException ex) {
                showError("Could not open file: " + ex.getMessage());
            }
        }
    }

    private void saveNote() {
        if (currentFile == null) {
            saveNoteAs();
            return;
        }

        try {
            NoteFileManager.saveFile(currentFile, textArea.getText());
            setModified(false);
        } catch (IOException ex) {
            showError("Could not save file: " + ex.getMessage());
        }
    }

    private void saveNoteAs() {
        JFileChooser chooser = new JFileChooser();
        if (currentFile != null) {
            chooser.setSelectedFile(currentFile);
        }

        int result = chooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                NoteFileManager.saveFile(file, textArea.getText());
                currentFile = file;
                setModified(false);
                updateTitle();
            } catch (IOException ex) {
                showError("Could not save file: " + ex.getMessage());
            }
        }
    }

    private boolean confirmDiscardOrSaveChanges() {
        if (!modified) {
            return true;
        }

        int option = JOptionPane.showConfirmDialog(
                this,
                "You have unsaved changes. Do you want to save them?",
                "Unsaved changes",
                JOptionPane.YES_NO_CANCEL_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (option == JOptionPane.CANCEL_OPTION || option == JOptionPane.CLOSED_OPTION) {
            return false;
        }

        if (option == JOptionPane.YES_OPTION) {
            saveNote();
            return !modified;
        }

        return true;
    }

    private void setModified(boolean modified) {
        this.modified = modified;
        updateTitle();
    }

    private void updateTitle() {
        String fileName = (currentFile != null) ? currentFile.getName() : "Untitled";
        String modifiedMark = modified ? "*" : "";
        setTitle(fileName + modifiedMark + " - Note App");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}


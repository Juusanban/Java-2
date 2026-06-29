public class JobHuntingMemoEditor extends javax.swing.JFrame implements java.awt.event.ActionListener {
    private javax.swing.JTextArea memoArea;
    private javax.swing.JButton openButton;
    private javax.swing.JButton saveButton;
    private javax.swing.JButton templateButton;
    private javax.swing.JButton clearButton;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JFileChooser fileChooser;
    private java.io.File currentFile;

    public JobHuntingMemoEditor() {
        setTitle("Job Hunting Memo Editor");
        setSize(750, 550);
        setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
        setLayout(new java.awt.BorderLayout());

        titleLabel = new javax.swing.JLabel("Job Hunting Memo Editor", javax.swing.SwingConstants.CENTER);
        titleLabel.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 22));

        memoArea = new javax.swing.JTextArea();
        memoArea.setFont(new java.awt.Font("Dialog", java.awt.Font.PLAIN, 16));
        memoArea.setLineWrap(true);
        memoArea.setWrapStyleWord(true);

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(memoArea);

        openButton = new javax.swing.JButton("Open");
        saveButton = new javax.swing.JButton("Save");
        templateButton = new javax.swing.JButton("Template");
        clearButton = new javax.swing.JButton("Clear");

        openButton.addActionListener(this);
        saveButton.addActionListener(this);
        templateButton.addActionListener(this);
        clearButton.addActionListener(this);

        javax.swing.JPanel buttonPanel = new javax.swing.JPanel();
        buttonPanel.add(openButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(templateButton);
        buttonPanel.add(clearButton);

        javax.swing.JPanel topPanel = new javax.swing.JPanel();
        topPanel.setLayout(new java.awt.BorderLayout());
        topPanel.add(titleLabel, java.awt.BorderLayout.NORTH);
        topPanel.add(buttonPanel, java.awt.BorderLayout.SOUTH);

        statusLabel = new javax.swing.JLabel("No file selected.");
        fileChooser = new javax.swing.JFileChooser();

        add(topPanel, java.awt.BorderLayout.NORTH);
        add(scrollPane, java.awt.BorderLayout.CENTER);
        add(statusLabel, java.awt.BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(java.awt.event.ActionEvent event) {
        Object source = event.getSource();

        if (source == openButton) {
            openFile();
        } else if (source == saveButton) {
            saveFile();
        } else if (source == templateButton) {
            insertTemplate();
        } else if (source == clearButton) {
            clearMemo();
        }
    }

    private void openFile() {
        int result = fileChooser.showOpenDialog(this);

        if (result != javax.swing.JFileChooser.APPROVE_OPTION) {
            return;
        }

        currentFile = fileChooser.getSelectedFile();
        StringBuilder text = new StringBuilder();

        try {
            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(currentFile));

            String line;
            while ((line = reader.readLine()) != null) {
                text.append(line);
                text.append(System.lineSeparator());
            }

            reader.close();
            memoArea.setText(text.toString());
            statusLabel.setText("Opened: " + currentFile.getName());
        } catch (java.io.IOException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "File open error.");
        }
    }

    private void saveFile() {
        if (currentFile == null) {
            int result = fileChooser.showSaveDialog(this);

            if (result != javax.swing.JFileChooser.APPROVE_OPTION) {
                return;
            }

            currentFile = fileChooser.getSelectedFile();
        }

        try {
            java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(currentFile));
            writer.print(memoArea.getText());
            writer.close();

            statusLabel.setText("Saved: " + currentFile.getName());
            javax.swing.JOptionPane.showMessageDialog(this, "File saved.");
        } catch (java.io.IOException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "File save error.");
        }
    }

    private void insertTemplate() {
        String template =
                "会社名:\n" +
                        "職種:\n" +
                        "面接日:\n" +
                        "給与:\n" +
                        "勤務地:\n" +
                        "使用技術:\n" +
                        "選考状況:\n" +
                        "メモ:\n";

        memoArea.setText(template);
        statusLabel.setText("Template inserted.");
    }

    private void clearMemo() {
        memoArea.setText("");
        currentFile = null;
        statusLabel.setText("Memo cleared.");
    }

    public static void main(String[] args) {
        new JobHuntingMemoEditor();
    }
}
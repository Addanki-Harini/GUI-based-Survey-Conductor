 
import javax.swing.*; 
import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.util.HashMap; 
 
public class SurveyProgram extends JFrame implements ActionListener { 
private JLabel titleLabel, categoryLabel, modelLabel; 
private JComboBox<String> categoryComboBox, modelComboBox; 
private JButton submitButton; 
private HashMap<String, String[]> modelsMap; 
private HashMap<String, Integer> ratingsMap; 
 
public SurveyProgram() { 
setTitle("Product Survey"); 
setSize(600, 400); // Increase the size of the JFrame 
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
getContentPane().setBackground(Color.YELLOW); 
 
// Set layout to GridBagLayout 
setLayout(new GridBagLayout()); 
GridBagConstraints gbc = new GridBagConstraints(); 
13  
gbc.fill = GridBagConstraints.HORIZONTAL; 
 
 
gbc.insets = new Insets(10, 10, 10, 10); // Add some padding 
 
 
// Title Label 
 
titleLabel = new JLabel("Please take the survey:"); 
 
titleLabel.setFont(new Font("Arial", Font.BOLD, 24)); // Increase font size for emphasis 
gbc.gridx = 0; 
gbc.gridy = 0; 
 
gbc.gridwidth = 2; // Span two columns 
 
gbc.anchor = GridBagConstraints.CENTER; // Center horizontally 
add(titleLabel, gbc); 
 
// Category Label and ComboBox 
gbc.gridx = 0; 
gbc.gridy = 1; 
 
gbc.gridwidth = 1; 
 
gbc.anchor = GridBagConstraints.LINE_END; 
add(new JLabel("Select category:"), gbc); 
 
gbc.gridx = 1; 
 
gbc.anchor = GridBagConstraints.LINE_START; 
 
categoryComboBox = new JComboBox<>(new String[]{"AC", "Mobile Phone", 
"Laptop"}); 
categoryComboBox.setFont(new Font("Arial", Font.PLAIN, 18)); // Increase font size by 
80% 
 
add(categoryComboBox, gbc); 
// Model Label and ComboBox 
 
 
gbc.gridx = 0; 
 
gbc.gridy = 2; 
 
gbc.anchor = GridBagConstraints.LINE_END; 
add(new JLabel("Select model:"), gbc); 
 
 
 
 
 
 
 
 
80% 
 
gbc.gridx = 1; 
 
gbc.anchor = GridBagConstraints.LINE_START; 
modelComboBox = new JComboBox<>(); 
modelComboBox.setFont(new Font("Arial", Font.PLAIN, 18)); // Increase font size by 
 
 
add(modelComboBox, gbc); 
 
 
// Submit Button 
gbc.gridx = 0; 
gbc.gridy = 3; 
 
gbc.gridwidth = 2; // Span two columns 
 
gbc.anchor = GridBagConstraints.CENTER; // Center horizontally 
submitButton = new JButton("Submit"); 
submitButton.setBackground(Color.RED); 
submitButton.setFont(new Font("Arial", Font.BOLD, 18)); // Increase font size by 80% 
submitButton.addActionListener(this); 
add(submitButton, gbc); 
 
 
// Initialize models map and ratings map 
modelsMap = new HashMap<>(); 
15  
modelsMap.put("AC", new String[]{"Model 1", "Model 2", "Model 3", "Model 4", 
"Model 5"}); 
 
 
modelsMap.put("Mobile Phone", new String[]{"Model A", "Model B", "Model C", 
"Model D", "Model E"}); 
modelsMap.put("Laptop", new String[]{"Model X", "Model Y", "Model Z", "Model W", 
"Model V"}); 
ratingsMap = new HashMap<>(); 
 
 
// Action listener for categoryComboBox 
categoryComboBox.addActionListener(new ActionListener() { 
@Override 
 
public void actionPerformed(ActionEvent e) { 
 
String category = (String) categoryComboBox.getSelectedItem(); 
String[] models = modelsMap.get(category); 
modelComboBox.removeAllItems(); 
for (String model : models) { 
modelComboBox.addItem(model); 
} 
 
} 
 
}); 
 
} 
 
@Override 
 
public void actionPerformed(ActionEvent e) { 
 
String selectedModel = (String) modelComboBox.getSelectedItem(); 
 
String rating = JOptionPane.showInputDialog(this, "How do you rate " + selectedModel 
+ "? (Good/Bad)"); 
 
if (rating != null && (rating.equalsIgnoreCase("good") || 
rating.equalsIgnoreCase("bad"))) { 
16  
int currentRating = ratingsMap.getOrDefault(selectedModel, 0); 
 
 
if (rating.equalsIgnoreCase("good")) { 
currentRating++; 
} else { 
 
currentRating--; 
 
} 
 
ratingsMap.put(selectedModel, currentRating); 
JOptionPane.showMessageDialog(this, "Thank you for your rating!"); 
} else { 
 
JOptionPane.showMessageDialog(this, "Invalid rating. Please enter either 'Good' or 
'Bad'."); 
} 
 
} 
 
 
public static void main(String[] args) { 
SwingUtilities.invokeLater(() -> { 
SurveyProgram surveyProgram = new SurveyProgram(); 
surveyProgram.setVisible(true); 
}); 
 
} 
 
} 

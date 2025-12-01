import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
public class SortedList extends JFrame {
    ArrayList<String> list = new ArrayList<String>();
    private JTextArea itemArea = new JTextArea();
    private JTextArea searchArea = new JTextArea();
    private JTextField itemField = new JTextField();
    private JTextField searchField = new JTextField();
    private JButton searchButton = new JButton("Search");
    private JButton addButton = new JButton("Add");
    public SortedList() {
        super("Sorted List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 1000);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.X_AXIS));
        topPanel.add(new JLabel("Enter an item:"));
        topPanel.add(itemField);
        topPanel.add(addButton);
        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);
        add(topPanel, BorderLayout.NORTH);

        JPanel listPanel = new JPanel();
        itemArea.setPreferredSize(new Dimension(750, 750));
        listPanel.add(itemArea);
        add(listPanel, BorderLayout.WEST);

        JPanel searchPanel = new JPanel();
        searchArea.setPreferredSize(new Dimension(750, 750));
        searchPanel.add(searchArea);
        add(searchPanel, BorderLayout.EAST);
        setVisible(true);
        addButton.addActionListener(e -> addItem());
        searchButton.addActionListener(e -> search());
    }
    public int binarySearch(String item) {
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = list.get(mid).compareTo(item);
            if (cmp == 0) {
                return mid;
            }
            if (cmp < 0) {
                low = mid + 1;
            }
            if (cmp > 0) {
                high = mid - 1;
            }
        }
        return low;
    }
    public void addItem() {
        String item = itemField.getText().toLowerCase();
        if(item.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an item");
            return;
        }
        int index = binarySearch(item);
        list.add(index, item);
        itemArea.append("Item: " + item + " added at index: " + index + "\n" + list + "\n");
        itemField.setText("");
    }
    public void search() {
        String search = searchField.getText().toLowerCase();
        if(search.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an item to search");
            return;
        }
        int index = binarySearch(search);
        if(list.get(index).equals(search)) {
            searchArea.setText("Item: " + search + " found at index: " + index + "\n");
        }
        else{
            JOptionPane.showMessageDialog(this, "Item not found");
        }
        searchField.setText("");
    }
    public static void main(String[] args) {
        new SortedList();
    }
}

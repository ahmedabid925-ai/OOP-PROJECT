import java.awt.FlowLayout;
import javax.swing.*;

/** One radio button for every value of an enum. */
public class RadioGroup<E extends Enum<E>> extends JPanel {
    private final E[] values;
    private final JRadioButton[] buttons;

    public RadioGroup(E[] values) {
        super(new FlowLayout(FlowLayout.LEFT, 0, 0));
        this.values = values;
        buttons = new JRadioButton[values.length];
        ButtonGroup group = new ButtonGroup(); // only one can be selected
        for (int i = 0; i < values.length; i++) {
            buttons[i] = new JRadioButton(values[i].toString());
            group.add(buttons[i]);
            add(buttons[i]);
        }
        buttons[0].setSelected(true);
    }

    public E getValue() {
        for (int i = 0; i < values.length; i++) {
            if (buttons[i].isSelected()) {
                return values[i];
            }
        }
        return values[0];
    }

    public void setValue(E value) {
        buttons[value.ordinal()].setSelected(true);
    }
}

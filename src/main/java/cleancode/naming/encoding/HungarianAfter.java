package cleancode.naming.encoding;

import java.util.ArrayList;
import java.util.List;

public class HungarianAfter {

    public List<String> buildLabels(List<String> tags) {
        List<String> labels = new ArrayList<>();
        for (String tag : tags) {
            labels.add("#" + tag);
        }
        return labels;
    }
}

package cleancode.naming.encoding;

import java.util.ArrayList;
import java.util.List;

public class HungarianBefore {

    public List<String> buildLabels(List<String> strList) {
        List<String> strResultList = new ArrayList<>();
        for (String strItem : strList) {
            strResultList.add("#" + strItem);
        }
        return strResultList;
    }
}

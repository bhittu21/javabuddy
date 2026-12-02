/* Built By SpiderX */

package javabuddy;

import java.util.ArrayList;
import java.util.List;


public class ActionRegistry<T extends MaintenanceAction> {

    private final List<T> actions = new ArrayList<>();

    public void add(T action) {

        if (action != null) {
            actions.add(action);
        }
    }


    public void addAll(List<? extends T> newActions) {

        for (T action : newActions) {
            add(action);
        }
    }

    public List<T> getAll() {

        return new ArrayList<>(actions);
    }


    public void copyTo(List<? super T> destination) {

        destination.addAll(actions);
    }

   
    public String getActionNames(
            List<? extends MaintenanceAction> actionList) {

        StringBuilder result = new StringBuilder();

        for (MaintenanceAction action : actionList) {
            result.append(action.getName()).append(", ");
        }

        return result.toString();
    }
}

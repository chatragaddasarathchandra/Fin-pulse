package com.finpulse.greedy_dp;

import com.finpulse.model.AuditOperation;
import java.util.*;

public class ActivitySelection {
    // Selects the maximum number of non-overlapping audit operations using Greedy strategy
    public static List<AuditOperation> scheduleAudits(List<AuditOperation> audits) {
        if (audits == null || audits.isEmpty()) {
            return Collections.emptyList();
        }

        // Sort activities by end time in ascending order
        List<AuditOperation> sortedAudits = new ArrayList<>(audits);
        sortedAudits.sort(Comparator.comparingInt(AuditOperation::getEndTime));

        List<AuditOperation> selected = new ArrayList<>();
        // Select the first activity
        AuditOperation lastSelected = sortedAudits.get(0);
        selected.add(lastSelected);

        for (int i = 1; i < sortedAudits.size(); i++) {
            AuditOperation curr = sortedAudits.get(i);
            // If this activity starts after or at the end of the last selected activity
            if (curr.getStartTime() >= lastSelected.getEndTime()) {
                selected.add(curr);
                lastSelected = curr;
            }
        }

        return selected;
    }
}

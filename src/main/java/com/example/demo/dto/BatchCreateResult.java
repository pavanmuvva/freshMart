package com.example.demo.dto;

import com.example.demo.entity.HouseholdItem;
import java.util.List;

public class BatchCreateResult {
    private List<HouseholdItem> created;
    private List<String> skipped;

    public BatchCreateResult() {}

    public BatchCreateResult(List<HouseholdItem> created, List<String> skipped) {
        this.created = created;
        this.skipped = skipped;
    }

    public List<HouseholdItem> getCreated() { return created; }
    public void setCreated(List<HouseholdItem> created) { this.created = created; }

    public List<String> getSkipped() { return skipped; }
    public void setSkipped(List<String> skipped) { this.skipped = skipped; }
}

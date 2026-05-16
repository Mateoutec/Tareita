package com.flyaway.dto;

import java.util.List;

public class NewFlightManyResponseDTO {
    private Integer count;
    private Integer created;
    private List<String> ids;

    public NewFlightManyResponseDTO() {
    }

    public NewFlightManyResponseDTO(List<String> ids) {
        this.ids = ids;
        this.count = ids.size();
        this.created = ids.size();
    }

    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
    public Integer getCreated() { return created; }
    public void setCreated(Integer created) { this.created = created; }
    public List<String> getIds() { return ids; }
    public void setIds(List<String> ids) { this.ids = ids; }
}

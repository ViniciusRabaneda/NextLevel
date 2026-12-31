package com.vortexstudios.backend.entities;

import java.util.Objects;

import jakarta.persistence.Embeddable;
@Embeddable
public class MinimumRequirements {
    private String so;
    private String processor;
    private String memory;
    private String graphics;
    private String directX;
    private String storage;
    private String notes;

    public MinimumRequirements() {

    }

    public MinimumRequirements(String so, String processor, String memory, String graphics, String directX,
            String storage,
            String notes) {
        this.so = so;
        this.processor = processor;
        this.memory = memory;
        this.graphics = graphics;
        this.directX = directX;
        this.storage = storage;
        this.notes = notes;
    }

    public String getSo() {
        return so;
    }

    public void setSo(String so) {
        this.so = so;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public String getMemory() {
        return memory;
    }

    public void setMemory(String memory) {
        this.memory = memory;
    }

    public String getGraphics() {
        return graphics;
    }

    public void setGraphics(String graphics) {
        this.graphics = graphics;
    }

    public String getDirectX() {
        return directX;
    }

    public void setDirectX(String directX) {
        this.directX = directX;
    }

    public String getStorage() {
        return storage;
    }

    public void setStorage(String storage) {
        this.storage = storage;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(so, processor, memory, graphics, directX, storage, notes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        MinimumRequirements other = (MinimumRequirements) obj;
        return Objects.equals(so, other.so)
                && Objects.equals(processor, other.processor)
                && Objects.equals(memory, other.memory)
                && Objects.equals(graphics, other.graphics)
                && Objects.equals(directX, other.directX)
                && Objects.equals(storage, other.storage)
                && Objects.equals(notes, other.notes);
    }

}

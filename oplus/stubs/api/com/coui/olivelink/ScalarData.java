package com.coui.olivelink;

import java.util.Objects;

public final class ScalarData {
    private final String group;
    private final String name;
    private final Number value;
    private final String description;
    private final String scene;
    private Number minimum;
    private Number maximum;
    private Number increment;

    public ScalarData(String group, String name, Number value, String description, String scene) {
        this.group = group;
        this.name = name;
        this.value = Objects.requireNonNull(value);
        this.description = description;
        this.scene = scene;
    }

    public ScalarData min(Number minimum) {
        this.minimum = minimum;
        return this;
    }

    public ScalarData max(Number maximum) {
        this.maximum = maximum;
        return this;
    }

    public ScalarData step(Number increment) {
        this.increment = increment;
        return this;
    }

    public ScalarData build() {
        return this;
    }

    public float floatValue() {
        return value.floatValue();
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ScalarData)) return false;
        ScalarData other = (ScalarData) object;
        return Objects.equals(group, other.group) && Objects.equals(name, other.name)
                && value.equals(other.value) && Objects.equals(description, other.description)
                && Objects.equals(scene, other.scene) && Objects.equals(minimum, other.minimum)
                && Objects.equals(maximum, other.maximum) && Objects.equals(increment, other.increment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(group, name, value, description, scene, minimum, maximum, increment);
    }

    public void setValue(java.lang.Number arg0) {  }

    public int intValue() { return 0; }
}

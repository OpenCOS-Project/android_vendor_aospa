package com.coui.olivelink;

import java.util.Objects;

public final class SpringData {
    private final String group;
    private final String name;
    private final String description;
    private final String scene;
    private float bounce = 0.1f;
    private float response = 0.5f;
    private float velocity;

    public SpringData(String group, String name, String description, String scene) {
        this.group = group;
        this.name = name;
        this.description = description;
        this.scene = scene;
    }

    public SpringData bounce(float bounce) {
        this.bounce = bounce;
        return this;
    }

    public SpringData response(float response) {
        this.response = response;
        return this;
    }

    public SpringData velocity(float velocity) {
        this.velocity = velocity;
        return this;
    }

    public SpringData build() {
        return this;
    }

    public float getBounce() {
        return bounce;
    }

    public float getResponse() {
        return response;
    }

    public float getVelocity() {
        return velocity;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof SpringData)) return false;
        SpringData other = (SpringData) object;
        return Objects.equals(group, other.group) && Objects.equals(name, other.name)
                && Objects.equals(description, other.description) && Objects.equals(scene, other.scene)
                && Float.compare(bounce, other.bounce) == 0
                && Float.compare(response, other.response) == 0
                && Float.compare(velocity, other.velocity) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(group, name, description, scene, bounce, response, velocity);
    }
}

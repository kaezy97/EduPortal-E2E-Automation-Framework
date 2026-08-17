package com.tka.model;

import java.util.List;
import java.util.Objects;

public class Operator {

    private String id;
    private String person;
    private String purpose;
    private List<String> connectMethods;
    private String contact;
    private String timings;

    public Operator(String id,
                    String person,
                    String purpose,
                    List<String> connectMethods,
                    String contact,
                    String timings) {

        this.id = id;
        this.person = person;
        this.purpose = purpose;
        this.connectMethods = connectMethods;
        this.contact = contact;
        this.timings = timings;
    }

    public String getId() {
        return id;
    }

    public String getPerson() {
        return person;
    }

    public String getPurpose() {
        return purpose;
    }

    public List<String> getConnectMethods() {
        return connectMethods;
    }

    public String getContact() {
        return contact;
    }

    public String getTimings() {
        return timings;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Operator)) return false;

        Operator operator = (Operator) o;

        return Objects.equals(id, operator.id)
                && Objects.equals(person, operator.person)
                && Objects.equals(purpose, operator.purpose)
                && Objects.equals(connectMethods, operator.connectMethods)
                && Objects.equals(contact, operator.contact)
                && Objects.equals(timings, operator.timings);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                id,
                person,
                purpose,
                connectMethods,
                contact,
                timings);
    }

    @Override
    public String toString() {
        return "Operator{" +
                "id='" + id + '\'' +
                ", person='" + person + '\'' +
                ", purpose='" + purpose + '\'' +
                ", connectMethods=" + connectMethods +
                ", contact='" + contact + '\'' +
                ", timings='" + timings + '\'' +
                '}';
    }
}
package com.fabricate.modules.notification.model;

public enum NotificationSection {
    SOURCING("Sourcing & RFQs"),
    MARKETPLACE("Supplier Marketplace"),
    FACILITY("Facility Profile"),
    INQUIRIES("Brand Inquiries");

    private final String label;

    NotificationSection(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

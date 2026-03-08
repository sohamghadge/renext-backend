package com.renext.model;

/**
 * Represents all 18 user types in the ReNEXT platform.
 * Each type maps to a primary and optional secondary classification.
 */
public enum UserType {

    // Admin
    RENEXT_ADMIN(PrimaryClassification.ADMIN, null),

    // Administration – State level
    CCLA(PrimaryClassification.ADMINISTRATION, "State"),
    SPECIAL_CHIEF_SECRETARY(PrimaryClassification.ADMINISTRATION, "State"),

    // Administration – District level
    DISTRICT_COLLECTOR(PrimaryClassification.ADMINISTRATION, "District"),
    ADDITIONAL_COLLECTOR(PrimaryClassification.ADMINISTRATION, "District"),

    // Administration – Revenue Division level
    RDO(PrimaryClassification.ADMINISTRATION, "Revenue Division"),

    // Administration – Mandal level
    TAHSILDAR(PrimaryClassification.ADMINISTRATION, "Mandal"),
    DEPUTY_TAHSILDAR(PrimaryClassification.ADMINISTRATION, "Mandal"),

    // Administration – Village level
    VRO(PrimaryClassification.ADMINISTRATION, "Village"),
    VILLAGE_SURVEYOR(PrimaryClassification.ADMINISTRATION, "Village"),

    // Citizens
    OWNER(PrimaryClassification.CITIZENS, null),
    PROXY(PrimaryClassification.CITIZENS, null),

    // Commercial
    MANAGER(PrimaryClassification.COMMERCIAL, null),
    AGENT(PrimaryClassification.COMMERCIAL, null),
    TENANT(PrimaryClassification.COMMERCIAL, null),
    REAL_ESTATE_DEVELOPER(PrimaryClassification.COMMERCIAL, null),
    REAL_ESTATE_ANALYST(PrimaryClassification.COMMERCIAL, null),
    REAL_ESTATE_INVESTOR(PrimaryClassification.COMMERCIAL, null);

    private final PrimaryClassification primaryClassification;
    private final String secondaryClassification;

    UserType(PrimaryClassification primaryClassification, String secondaryClassification) {
        this.primaryClassification = primaryClassification;
        this.secondaryClassification = secondaryClassification;
    }

    public PrimaryClassification getPrimaryClassification() {
        return primaryClassification;
    }

    public String getSecondaryClassification() {
        return secondaryClassification;
    }
}

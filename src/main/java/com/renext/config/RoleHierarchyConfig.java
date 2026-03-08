package com.renext.config;

import com.renext.model.UserType;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/**
 * Defines which user types each role is allowed to create/manage.
 *
 * The hierarchy is:
 *   RENEXT_ADMIN            → all 18 types
 *   CCLA / SPECIAL_CHIEF_SECRETARY → all ADMINISTRATION types below state level + CITIZENS + COMMERCIAL
 *   DISTRICT_COLLECTOR / ADDITIONAL_COLLECTOR → district-level and below + CITIZENS + COMMERCIAL
 *   RDO                    → mandal-level and below + CITIZENS + COMMERCIAL
 *   TAHSILDAR / DEPUTY_TAHSILDAR → village-level + CITIZENS + COMMERCIAL
 *   VRO / VILLAGE_SURVEYOR → CITIZENS + COMMERCIAL only
 *   CITIZENS / COMMERCIAL roles → none (cannot create users)
 */
public final class RoleHierarchyConfig {

    private RoleHierarchyConfig() {}

    private static final Map<UserType, Set<UserType>> MANAGEABLE_TYPES = Map.ofEntries(

        Map.entry(UserType.RENEXT_ADMIN, EnumSet.allOf(UserType.class)),

        Map.entry(UserType.CCLA, EnumSet.of(
                UserType.SPECIAL_CHIEF_SECRETARY,
                UserType.DISTRICT_COLLECTOR,
                UserType.ADDITIONAL_COLLECTOR,
                UserType.RDO,
                UserType.TAHSILDAR,
                UserType.DEPUTY_TAHSILDAR,
                UserType.VRO,
                UserType.VILLAGE_SURVEYOR,
                UserType.OWNER,
                UserType.PROXY,
                UserType.MANAGER,
                UserType.AGENT,
                UserType.TENANT,
                UserType.REAL_ESTATE_DEVELOPER,
                UserType.REAL_ESTATE_ANALYST,
                UserType.REAL_ESTATE_INVESTOR
        )),

        Map.entry(UserType.SPECIAL_CHIEF_SECRETARY, EnumSet.of(
                UserType.DISTRICT_COLLECTOR,
                UserType.ADDITIONAL_COLLECTOR,
                UserType.RDO,
                UserType.TAHSILDAR,
                UserType.DEPUTY_TAHSILDAR,
                UserType.VRO,
                UserType.VILLAGE_SURVEYOR,
                UserType.OWNER,
                UserType.PROXY,
                UserType.MANAGER,
                UserType.AGENT,
                UserType.TENANT,
                UserType.REAL_ESTATE_DEVELOPER,
                UserType.REAL_ESTATE_ANALYST,
                UserType.REAL_ESTATE_INVESTOR
        )),

        Map.entry(UserType.DISTRICT_COLLECTOR, EnumSet.of(
                UserType.ADDITIONAL_COLLECTOR,
                UserType.RDO,
                UserType.TAHSILDAR,
                UserType.DEPUTY_TAHSILDAR,
                UserType.VRO,
                UserType.VILLAGE_SURVEYOR,
                UserType.OWNER,
                UserType.PROXY,
                UserType.MANAGER,
                UserType.AGENT,
                UserType.TENANT,
                UserType.REAL_ESTATE_DEVELOPER,
                UserType.REAL_ESTATE_ANALYST,
                UserType.REAL_ESTATE_INVESTOR
        )),

        Map.entry(UserType.ADDITIONAL_COLLECTOR, EnumSet.of(
                UserType.RDO,
                UserType.TAHSILDAR,
                UserType.DEPUTY_TAHSILDAR,
                UserType.VRO,
                UserType.VILLAGE_SURVEYOR,
                UserType.OWNER,
                UserType.PROXY,
                UserType.MANAGER,
                UserType.AGENT,
                UserType.TENANT,
                UserType.REAL_ESTATE_DEVELOPER,
                UserType.REAL_ESTATE_ANALYST,
                UserType.REAL_ESTATE_INVESTOR
        )),

        Map.entry(UserType.RDO, EnumSet.of(
                UserType.TAHSILDAR,
                UserType.DEPUTY_TAHSILDAR,
                UserType.VRO,
                UserType.VILLAGE_SURVEYOR,
                UserType.OWNER,
                UserType.PROXY,
                UserType.MANAGER,
                UserType.AGENT,
                UserType.TENANT,
                UserType.REAL_ESTATE_DEVELOPER,
                UserType.REAL_ESTATE_ANALYST,
                UserType.REAL_ESTATE_INVESTOR
        )),

        Map.entry(UserType.TAHSILDAR, EnumSet.of(
                UserType.DEPUTY_TAHSILDAR,
                UserType.VRO,
                UserType.VILLAGE_SURVEYOR,
                UserType.OWNER,
                UserType.PROXY,
                UserType.MANAGER,
                UserType.AGENT,
                UserType.TENANT,
                UserType.REAL_ESTATE_DEVELOPER,
                UserType.REAL_ESTATE_ANALYST,
                UserType.REAL_ESTATE_INVESTOR
        )),

        Map.entry(UserType.DEPUTY_TAHSILDAR, EnumSet.of(
                UserType.VRO,
                UserType.VILLAGE_SURVEYOR,
                UserType.OWNER,
                UserType.PROXY,
                UserType.MANAGER,
                UserType.AGENT,
                UserType.TENANT,
                UserType.REAL_ESTATE_DEVELOPER,
                UserType.REAL_ESTATE_ANALYST,
                UserType.REAL_ESTATE_INVESTOR
        )),

        Map.entry(UserType.VRO, EnumSet.of(
                UserType.VILLAGE_SURVEYOR,
                UserType.OWNER,
                UserType.PROXY,
                UserType.MANAGER,
                UserType.AGENT,
                UserType.TENANT,
                UserType.REAL_ESTATE_DEVELOPER,
                UserType.REAL_ESTATE_ANALYST,
                UserType.REAL_ESTATE_INVESTOR
        )),

        Map.entry(UserType.VILLAGE_SURVEYOR, EnumSet.of(
                UserType.OWNER,
                UserType.PROXY,
                UserType.MANAGER,
                UserType.AGENT,
                UserType.TENANT,
                UserType.REAL_ESTATE_DEVELOPER,
                UserType.REAL_ESTATE_ANALYST,
                UserType.REAL_ESTATE_INVESTOR
        )),

        // Citizen / Commercial roles — cannot manage any users
        Map.entry(UserType.OWNER,                 EnumSet.noneOf(UserType.class)),
        Map.entry(UserType.PROXY,                 EnumSet.noneOf(UserType.class)),
        Map.entry(UserType.MANAGER,               EnumSet.noneOf(UserType.class)),
        Map.entry(UserType.AGENT,                 EnumSet.noneOf(UserType.class)),
        Map.entry(UserType.TENANT,                EnumSet.noneOf(UserType.class)),
        Map.entry(UserType.REAL_ESTATE_DEVELOPER, EnumSet.noneOf(UserType.class)),
        Map.entry(UserType.REAL_ESTATE_ANALYST,   EnumSet.noneOf(UserType.class)),
        Map.entry(UserType.REAL_ESTATE_INVESTOR,  EnumSet.noneOf(UserType.class))
    );

    /**
     * Returns the set of UserTypes that the given actor can create or manage.
     */
    public static Set<UserType> getManageableTypes(UserType actorType) {
        return MANAGEABLE_TYPES.getOrDefault(actorType, EnumSet.noneOf(UserType.class));
    }

    /**
     * Returns true if the given actor is allowed to manage (create/update/delete)
     * a user of the given target type.
     */
    public static boolean canManage(UserType actorType, UserType targetType) {
        return getManageableTypes(actorType).contains(targetType);
    }
}

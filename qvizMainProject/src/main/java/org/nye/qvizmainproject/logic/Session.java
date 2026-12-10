package org.nye.qvizmainproject.logic;

import org.nye.qvizmainproject.model.Profile;

/**
 * A bejelentkezett felhasználó tárolása, hogy minden képernyő elérje.
 */
public final class Session {

    private static Profile currentProfile;

    private Session() {
    }

    public static Profile getCurrentProfile() {
        return currentProfile;
    }

    public static void login(Profile profile) {
        currentProfile = profile;
    }

    public static void logout() {
        currentProfile = null;
    }

    public static boolean isLoggedIn() {
        return currentProfile != null;
    }

    public static boolean isAdmin() {
        return currentProfile != null && currentProfile.isAdmin();
    }
}

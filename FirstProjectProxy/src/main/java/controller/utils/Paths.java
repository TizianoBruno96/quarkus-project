package controller.utils;

/**
 * This class provides centralized paths for the API endpoints.
 * The paths are organized into absolute and relative paths for cars, cities, and drivers.
 */
public class Paths {
    public static class AbsolutePaths {
        /**
         * Absolute path for car-related endpoints.
         */
        public static final String CAR = "/car";

        /**
         * Absolute path for city-related endpoints.
         */
        public static final String CITY = "/city";

        /**
         * Absolute path for driver-related endpoints.
         */
        public static final String DRIVER = "/driver";

        /**
         * Absolute path for user-related endpoints.
         */
        public static final String USER = "/user";

        /**
         * Absolute path for role-related endpoints.
         */
        public static final String ROLE = "/role";

        /**
         * Absolute path for profile-related endpoints.
         */
        public static final String USERPROFILE = "/profile";
    }

    public static class RelativePaths {
        /**
         * Relative path for saving entities.
         */
        public static final String SAVE = "/save";

        /**
         * Relative path for updating entities.
         */
        public static final String UPDATE = "/update";

        /**
         * Relative path for deleting entities by ID.
         */
        public static final String DELETEID = "/delete/id";

        /**
         * Relative path for deleting entities by plate.
         */
        public static final String DELETEPLATE = "/delete/plate";

        /**
         * Relative path for deleting entities by CAP.
         */
        public static final String DELETECAP = "/delete/cap";

        /**
         * Relative path for deleting entities by email.
         */
        public static final String DELETEEMAIL = "/delete/email";

        public static final String DELETEUSERNAME = "/delete/username";

        public static final String DELETENAME = "/delete/name";

        /**
         * Relative path for finding entities by ID.
         */
        public static final String FINDID = "/find/id";

        /**
         * Relative path for finding entities by plate.
         */
        public static final String FINDPLATE = "/find/plate";

        /**
         * Relative path for finding entities by CAP.
         */
        public static final String FINDCAP = "/find/cap";

        /**
         * Relative path for finding entities by email.
         */
        public static final String FINDEMAIL = "/find/email";

        public static final String FINDUSERNAME = "/find/username";

        public static final String FINDNAME = "/find/name";

        /**
         * Relative path for finding all entities.
         */
        public static final String FIND = "/find";

        /**
         * Relative path for connecting a driver to a city.
         */
        public static final String CONNECT = "/connect";

        /**
         * Relative path for removing a driver from a city.
         */
        public static final String REMOVE = "/remove";

        /**
         * Relative path for checking if an entity exists by ID.
         */
        public static final String EXISTSID = "/exists/id";

        /**
         * Relative path for checking if an entity exists by plate.
         */
        public static final String EXISTSPLATE = "/exists/plate";

        /**
         * Relative path for checking if an entity exists by CAP.
         */
        public static final String EXISTSCAP = "/exists/cap";

        /**
         * Relative path for checking if an entity exists by email.
         */
        public static final String EXISTSEMAIL = "/exists/email";

        public static final String EXISTSUSERNAME = "/exists/username";

        public static final String EXISTSNAME = "/exists/name";

        /**
         * Relative path for counting the number of entities.
         */
        public static final String COUNT = "/count";

        /**
         * Relative path for searching entities.
         */
        public static final String SEARCH = "/search";

        /**
         * Relative path for checking passwords.
         */
        public static final String CHECK = "/checkPassword";
    }
}

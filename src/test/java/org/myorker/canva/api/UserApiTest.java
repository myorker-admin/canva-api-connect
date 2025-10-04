

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.GetUserCapabilitiesResponse;
import org.myorker.canva.model.UserProfileResponse;
import org.myorker.canva.model.UsersMeResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for UserApi
 */
@Disabled
public class UserApiTest {

    private final UserApi api = new UserApi();

    /**
     * Lists the API capabilities for the user account associated with the provided access token. For more information, see [Capabilities](https://www.canva.dev/docs/connect/capabilities/).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getUserCapabilitiesTest() throws ApiException {
        GetUserCapabilitiesResponse response = api.getUserCapabilities();
        // TODO: test validations
    }

    /**
     * Currently, this returns the display name of the user account associated with the provided access token. More user information is expected to be included in the future.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getUserProfileTest() throws ApiException {
        UserProfileResponse response = api.getUserProfile();
        // TODO: test validations
    }

    /**
     * Returns the User ID and Team ID of the user account associated with the provided access token.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void usersMeTest() throws ApiException {
        UsersMeResponse response = api.usersMe();
        // TODO: test validations
    }

}

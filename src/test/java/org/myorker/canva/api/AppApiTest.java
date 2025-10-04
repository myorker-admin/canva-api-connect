

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.GetAppJwksResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for AppApi
 */
@Disabled
public class AppApiTest {

    private final AppApi api = new AppApi();

    /**
     * Returns the Json Web Key Set (public keys) of an app. These keys are used to verify JWTs sent to app backends.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getAppJwksTest() throws ApiException {
        String appId = null;
        GetAppJwksResponse response = api.getAppJwks(appId);
        // TODO: test validations
    }

}

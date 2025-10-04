

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.GetSigningPublicKeysResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for ConnectApi
 */
@Disabled
public class ConnectApiTest {

    private final ConnectApi api = new ConnectApi();

    /**
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  The Keys API (&#x60;connect/keys&#x60;) is a security measure you can use to verify the authenticity of webhooks you receive from Canva Connect. The Keys API returns a [JSON Web Key (JWK)](https://www.rfc-editor.org/rfc/rfc7517#section-2), which you can use to decrypt the webhook signature and verify it came from Canva and not a potentially malicious actor. This helps to protect your systems from [Replay attacks](https://owasp.org/Top10/A08_2021-Software_and_Data_Integrity_Failures/).  The keys returned by the Keys API can rotate. We recommend you cache the keys you receive from this API where possible, and only access this API when you receive a webhook signed with an unrecognized key. This allows you to verify webhooks quicker than accessing this API every time you receive a webhook.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getSigningPublicKeysTest() throws ApiException {
        GetSigningPublicKeysResponse response = api.getSigningPublicKeys();
        // TODO: test validations
    }

}



package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.CreateCommentRequest;
import org.myorker.canva.model.CreateCommentResponse;
import org.myorker.canva.model.CreateReplyRequest;
import org.myorker.canva.model.CreateReplyResponse;
import org.myorker.canva.model.CreateReplyV2Request;
import org.myorker.canva.model.CreateReplyV2Response;
import org.myorker.canva.model.CreateThreadRequest;
import org.myorker.canva.model.CreateThreadResponse;
import org.myorker.canva.model.GetReplyResponse;
import org.myorker.canva.model.GetThreadResponse;
import org.myorker.canva.model.ListRepliesResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for CommentApi
 */
@Disabled
public class CommentApiTest {

    private final CommentApi api = new CommentApi();

    /**
     * &lt;Warning&gt;  This API is deprecated, so you should use the [Create thread](https://www.canva.dev/docs/connect/api-reference/comments/create-thread/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Create a new top-level comment on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/). A design can have a maximum of 1000 comments.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createCommentTest() throws ApiException {
        CreateCommentRequest createCommentRequest = null;
        CreateCommentResponse response = api.createComment(createCommentRequest);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment or suggestion thread on a design. To reply to an existing thread, you must provide the ID of the thread which is returned when a thread is created, or from the &#x60;thread_id&#x60; value of an existing reply in the thread. Each thread can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createReplyTest() throws ApiException {
        String designId = null;
        String threadId = null;
        CreateReplyV2Request createReplyV2Request = null;
        CreateReplyV2Response response = api.createReply(designId, threadId, createReplyV2Request);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  This API is deprecated, so you should use the [Create reply](https://www.canva.dev/docs/connect/api-reference/comments/create-reply/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment in a design. To reply to an existing thread of comments, you can use either the &#x60;id&#x60; of the parent (original) comment, or the &#x60;thread_id&#x60; of a comment in the thread. Each comment can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createReplyDeprecatedTest() throws ApiException {
        String commentId = null;
        CreateReplyRequest createReplyRequest = null;
        CreateReplyResponse response = api.createReplyDeprecated(commentId, createReplyRequest);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Creates a new comment thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createThreadTest() throws ApiException {
        String designId = null;
        CreateThreadRequest createThreadRequest = null;
        CreateThreadResponse response = api.createThread(designId, createThreadRequest);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a reply to a comment or suggestion thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getReplyTest() throws ApiException {
        String designId = null;
        String threadId = null;
        String replyId = null;
        GetReplyResponse response = api.getReply(designId, threadId, replyId);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a comment or suggestion thread on a design. To retrieve a reply to a comment thread, use the [Get reply](https://www.canva.dev/docs/connect/api-reference/comments/get-reply/) API. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getThreadTest() throws ApiException {
        String designId = null;
        String threadId = null;
        GetThreadResponse response = api.getThread(designId, threadId);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Retrieves a list of replies for a comment or suggestion thread on a design.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void listRepliesTest() throws ApiException {
        String designId = null;
        String threadId = null;
        Integer limit = null;
        String continuation = null;
        ListRepliesResponse response = api.listReplies(designId, threadId, limit, continuation);
        // TODO: test validations
    }

}

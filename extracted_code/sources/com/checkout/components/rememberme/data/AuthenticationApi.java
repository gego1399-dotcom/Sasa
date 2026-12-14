package com.checkout.components.rememberme.data;

import Em.V;
import Hm.a;
import Hm.i;
import Hm.o;
import Hm.s;
import com.checkout.components.rememberme.model.authentication.CreateChallengeRequestBody;
import com.checkout.components.rememberme.model.authentication.CreateChallengeResponse;
import com.checkout.components.rememberme.model.authentication.CreateHintRequest;
import com.checkout.components.rememberme.model.authentication.CreateHintResponse;
import com.checkout.components.rememberme.model.authentication.RespondChallengeRequest;
import com.checkout.components.rememberme.model.authentication.RespondChallengeResponse;
import com.checkout.components.wallet.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J>\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\n\u0010\u000bJ4\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\fH§@¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/checkout/components/rememberme/data/AuthenticationApi;", "", "", "challengeId", "ckoServiceName", "ckoServiceVersion", "Lcom/checkout/components/rememberme/model/authentication/RespondChallengeRequest;", "body", "LEm/V;", "Lcom/checkout/components/rememberme/model/authentication/RespondChallengeResponse;", "respondChallenge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/rememberme/model/authentication/RespondChallengeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/checkout/components/rememberme/model/authentication/CreateChallengeRequestBody;", "Lcom/checkout/components/rememberme/model/authentication/CreateChallengeResponse;", "createChallenge", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/rememberme/model/authentication/CreateChallengeRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/checkout/components/rememberme/model/authentication/CreateHintRequest;", "Lcom/checkout/components/rememberme/model/authentication/CreateHintResponse;", "createHint", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/rememberme/model/authentication/CreateHintRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface AuthenticationApi {
    static /* synthetic */ Object createChallenge$default(AuthenticationApi authenticationApi, String str, String str2, CreateChallengeRequestBody createChallengeRequestBody, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createChallenge");
        }
        if ((i10 & 1) != 0) {
            str = BuildConfig.SERVICE_NAME;
        }
        if ((i10 & 2) != 0) {
            str2 = BuildConfig.PRODUCT_VERSION;
        }
        return authenticationApi.createChallenge(str, str2, createChallengeRequestBody, continuation);
    }

    static /* synthetic */ Object createHint$default(AuthenticationApi authenticationApi, String str, String str2, CreateHintRequest createHintRequest, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createHint");
        }
        if ((i10 & 1) != 0) {
            str = BuildConfig.SERVICE_NAME;
        }
        if ((i10 & 2) != 0) {
            str2 = BuildConfig.PRODUCT_VERSION;
        }
        return authenticationApi.createHint(str, str2, createHintRequest, continuation);
    }

    static /* synthetic */ Object respondChallenge$default(AuthenticationApi authenticationApi, String str, String str2, String str3, RespondChallengeRequest respondChallengeRequest, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: respondChallenge");
        }
        if ((i10 & 2) != 0) {
            str2 = BuildConfig.SERVICE_NAME;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            str3 = BuildConfig.PRODUCT_VERSION;
        }
        return authenticationApi.respondChallenge(str, str4, str3, respondChallengeRequest, continuation);
    }

    @o("/authentication/challenges")
    Object createChallenge(@i("Cko-Service-Name") String str, @i("Cko-Service-Version") String str2, @a CreateChallengeRequestBody createChallengeRequestBody, Continuation<? super V<CreateChallengeResponse>> continuation);

    @o("/authentication/hints")
    Object createHint(@i("Cko-Service-Name") String str, @i("Cko-Service-Version") String str2, @a CreateHintRequest createHintRequest, Continuation<? super V<CreateHintResponse>> continuation);

    @o("/authentication/challenges/{challengeId}/respond")
    Object respondChallenge(@s("challengeId") String str, @i("Cko-Service-Name") String str2, @i("Cko-Service-Version") String str3, @a RespondChallengeRequest respondChallengeRequest, Continuation<? super V<RespondChallengeResponse>> continuation);
}

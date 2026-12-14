package com.checkout.components.core.data.remote;

import Em.V;
import Hm.a;
import Hm.i;
import Hm.o;
import com.checkout.components.core.network.model.request.CardCvvTokenPayload;
import com.checkout.components.core.network.model.response.CardCvvTokenResponse;
import com.checkout.components.wallet.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001JH\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/checkout/components/core/data/remote/CardCvvTokenizeApi;", "", "", "contentType", "ckoServiceName", "ckoServiceVersion", "authorization", "Lcom/checkout/components/core/network/model/request/CardCvvTokenPayload;", "body", "LEm/V;", "Lcom/checkout/components/core/network/model/response/CardCvvTokenResponse;", "createCvvToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/core/network/model/request/CardCvvTokenPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface CardCvvTokenizeApi {
    static /* synthetic */ Object createCvvToken$default(CardCvvTokenizeApi cardCvvTokenizeApi, String str, String str2, String str3, String str4, CardCvvTokenPayload cardCvvTokenPayload, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCvvToken");
        }
        if ((i10 & 1) != 0) {
            str = "application/json";
        }
        if ((i10 & 2) != 0) {
            str2 = BuildConfig.SERVICE_NAME;
        }
        if ((i10 & 4) != 0) {
            str3 = BuildConfig.PRODUCT_VERSION;
        }
        return cardCvvTokenizeApi.createCvvToken(str, str2, str3, str4, cardCvvTokenPayload, continuation);
    }

    @o("/tokens")
    Object createCvvToken(@i("Content-Type") String str, @i("Cko-Service-Name") String str2, @i("Cko-Service-Version") String str3, @i("Authorization") String str4, @a CardCvvTokenPayload cardCvvTokenPayload, Continuation<? super V<CardCvvTokenResponse>> continuation);
}

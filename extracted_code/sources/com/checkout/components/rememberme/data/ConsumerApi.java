package com.checkout.components.rememberme.data;

import Em.V;
import Hm.a;
import Hm.f;
import Hm.i;
import Hm.o;
import Hm.s;
import com.checkout.components.interfaces.model.TokenDetailsResponse;
import com.checkout.components.rememberme.model.CreateMerchantTokenRequest;
import com.checkout.components.rememberme.model.GetWalletResponse;
import com.checkout.components.wallet.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J>\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\nJR\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/checkout/components/rememberme/data/ConsumerApi;", "", "", "jwtToken", "consumerId", "ckoServiceName", "ckoServiceVersion", "LEm/V;", "Lcom/checkout/components/rememberme/model/GetWalletResponse;", "getWallet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/checkout/components/rememberme/model/CreateMerchantTokenRequest;", "body", "paymentMethodId", "Lcom/checkout/components/interfaces/model/TokenDetailsResponse;", "createMerchantToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/rememberme/model/CreateMerchantTokenRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface ConsumerApi {
    static /* synthetic */ Object createMerchantToken$default(ConsumerApi consumerApi, String str, String str2, String str3, CreateMerchantTokenRequest createMerchantTokenRequest, String str4, String str5, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMerchantToken");
        }
        if ((i10 & 2) != 0) {
            str2 = BuildConfig.SERVICE_NAME;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = BuildConfig.PRODUCT_VERSION;
        }
        return consumerApi.createMerchantToken(str, str6, str3, createMerchantTokenRequest, str4, str5, continuation);
    }

    static /* synthetic */ Object getWallet$default(ConsumerApi consumerApi, String str, String str2, String str3, String str4, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWallet");
        }
        if ((i10 & 4) != 0) {
            str3 = BuildConfig.SERVICE_NAME;
        }
        String str5 = str3;
        if ((i10 & 8) != 0) {
            str4 = BuildConfig.PRODUCT_VERSION;
        }
        return consumerApi.getWallet(str, str2, str5, str4, continuation);
    }

    @o("/consumers/{consumer_id}/payment-methods/{payment_method_id}/merchant-token")
    Object createMerchantToken(@i("Authorization") String str, @i("Cko-Service-Name") String str2, @i("Cko-Service-Version") String str3, @a CreateMerchantTokenRequest createMerchantTokenRequest, @s("consumer_id") String str4, @s("payment_method_id") String str5, Continuation<? super V<TokenDetailsResponse>> continuation);

    @f("/consumers/{consumer_id}")
    Object getWallet(@i("Authorization") String str, @s("consumer_id") String str2, @i("Cko-Service-Name") String str3, @i("Cko-Service-Version") String str4, Continuation<? super V<GetWalletResponse>> continuation);
}

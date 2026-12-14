package com.checkout.risk;

import Em.V;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\br\u0018\u00002\u00020\u0001JA\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ7\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u000bH§@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/checkout/risk/a;", "", "", "authHeader", "integrationType", "riskSdkVersion", "timezone", "LEm/V;", "Lcom/checkout/risk/b;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/checkout/risk/q;", "fingerprintData", "Lcom/checkout/risk/r;", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/risk/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Risk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.checkout.risk.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
interface InterfaceC1697a {
    @Hm.f("/collect/configuration")
    Object a(@Hm.i("Authorization") String str, @Hm.t("integrationType") String str2, @Hm.t("riskSdkVersion") String str3, @Hm.t("timezone") String str4, Continuation<? super V<C1698b>> continuation);

    @Hm.p("/collect/fingerprint")
    Object b(@Hm.i("Authorization") String str, @Hm.t("riskSdkVersion") String str2, @Hm.a q qVar, Continuation<? super V<r>> continuation);
}

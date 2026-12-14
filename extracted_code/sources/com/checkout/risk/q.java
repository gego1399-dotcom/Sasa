package com.checkout.risk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/checkout/risk/q;", "", "", "a", "Ljava/lang/String;", "getFpRequestId", "()Ljava/lang/String;", "fpRequestId", "b", "getIntegrationType", "integrationType", "c", "getCardToken", "cardToken", "Risk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class q {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Ne.c("fp_request_id")
    private final String fpRequestId;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Ne.c("integration_type")
    private final String integrationType;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Ne.c("card_token")
    private final String cardToken;

    public q(String fpRequestId, String integrationType, String str) {
        Intrinsics.d(fpRequestId, "fpRequestId");
        Intrinsics.d(integrationType, "integrationType");
        this.fpRequestId = fpRequestId;
        this.integrationType = integrationType;
        this.cardToken = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.areEqual(this.fpRequestId, qVar.fpRequestId) && Intrinsics.areEqual(this.integrationType, qVar.integrationType) && Intrinsics.areEqual(this.cardToken, qVar.cardToken);
    }

    public final int hashCode() {
        int e10 = Rh.C.e(this.fpRequestId.hashCode() * 31, 31, this.integrationType);
        String str = this.cardToken;
        return e10 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersistFingerprintDataRequest(fpRequestId=");
        sb2.append(this.fpRequestId);
        sb2.append(", integrationType=");
        sb2.append(this.integrationType);
        sb2.append(", cardToken=");
        return Rh.C.s(sb2, this.cardToken, ')');
    }
}

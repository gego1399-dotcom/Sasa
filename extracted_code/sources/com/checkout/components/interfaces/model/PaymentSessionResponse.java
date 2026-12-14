package com.checkout.components.interfaces.model;

import A.B;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.c;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\tJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/checkout/components/interfaces/model/PaymentSessionResponse;", "", User.JsonKeys.ID, "", "secret", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "paymentSessionToken", "paymentSessionSecret", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSecret", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaymentSessionResponse {
    public static final int $stable = 0;
    private final String id;
    private final String secret;

    public PaymentSessionResponse(String id2, String secret) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(secret, "secret");
        this.id = id2;
        this.secret = secret;
    }

    public static /* synthetic */ PaymentSessionResponse copy$default(PaymentSessionResponse paymentSessionResponse, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = paymentSessionResponse.id;
        }
        if ((i10 & 2) != 0) {
            str2 = paymentSessionResponse.secret;
        }
        return paymentSessionResponse.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSecret() {
        return this.secret;
    }

    public final PaymentSessionResponse copy(String id2, String secret) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(secret, "secret");
        return new PaymentSessionResponse(id2, secret);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSessionResponse)) {
            return false;
        }
        PaymentSessionResponse paymentSessionResponse = (PaymentSessionResponse) other;
        return Intrinsics.areEqual(this.id, paymentSessionResponse.id) && Intrinsics.areEqual(this.secret, paymentSessionResponse.secret);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSecret() {
        return this.secret;
    }

    public int hashCode() {
        return this.secret.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        return B.o("PaymentSessionResponse(id=", this.id, ", secret=", this.secret, ")");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @c
    public PaymentSessionResponse(String id2, String paymentSessionToken, String paymentSessionSecret) {
        this(id2, paymentSessionSecret);
        Intrinsics.d(id2, "id");
        Intrinsics.d(paymentSessionToken, "paymentSessionToken");
        Intrinsics.d(paymentSessionSecret, "paymentSessionSecret");
    }
}

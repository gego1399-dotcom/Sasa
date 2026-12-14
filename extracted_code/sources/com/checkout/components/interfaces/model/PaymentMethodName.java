package com.checkout.components.interfaces.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/PaymentMethodName;", "Lcom/checkout/components/interfaces/model/ComponentName;", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "<init>", "(Ljava/lang/String;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "getValue", "Companion", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentMethodName implements ComponentName {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b, reason: collision with root package name */
    private static final PaymentMethodName f26063b;

    /* renamed from: c, reason: collision with root package name */
    private static final PaymentMethodName f26064c;

    /* renamed from: d, reason: collision with root package name */
    private static final PaymentMethodName f26065d;

    /* renamed from: e, reason: collision with root package name */
    private static final PaymentMethodName f26066e;

    /* renamed from: f, reason: collision with root package name */
    private static final List f26067f;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String value;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/checkout/components/interfaces/model/PaymentMethodName$Companion;", "", "Lcom/checkout/components/interfaces/model/PaymentMethodName;", "Card", "Lcom/checkout/components/interfaces/model/PaymentMethodName;", "getCard", "()Lcom/checkout/components/interfaces/model/PaymentMethodName;", "GooglePay", "getGooglePay", "RememberMe", "getRememberMe", "StoredCard", "getStoredCard", "", "entries", "Ljava/util/List;", "getEntries", "()Ljava/util/List;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final PaymentMethodName getCard() {
            return PaymentMethodName.f26063b;
        }

        public final List<PaymentMethodName> getEntries() {
            return PaymentMethodName.f26067f;
        }

        public final PaymentMethodName getGooglePay() {
            return PaymentMethodName.f26064c;
        }

        public final PaymentMethodName getRememberMe() {
            return PaymentMethodName.f26065d;
        }

        public final PaymentMethodName getStoredCard() {
            return PaymentMethodName.f26066e;
        }
    }

    static {
        PaymentMethodName paymentMethodName = new PaymentMethodName("card");
        f26063b = paymentMethodName;
        PaymentMethodName paymentMethodName2 = new PaymentMethodName("googlepay");
        f26064c = paymentMethodName2;
        PaymentMethodName paymentMethodName3 = new PaymentMethodName("remember_me");
        f26065d = paymentMethodName3;
        PaymentMethodName paymentMethodName4 = new PaymentMethodName("stored_card");
        f26066e = paymentMethodName4;
        f26067f = CollectionsKt.listOf(paymentMethodName, paymentMethodName2, paymentMethodName3, paymentMethodName4);
    }

    public PaymentMethodName(String value) {
        Intrinsics.d(value, "value");
        this.value = value;
    }

    public final boolean equals(Object other) {
        if (this != other) {
            return (other instanceof PaymentMethodName) && Intrinsics.areEqual(this.value, ((PaymentMethodName) other).value);
        }
        return true;
    }

    @Override // com.checkout.components.interfaces.model.ComponentName
    public final String getValue() {
        return this.value;
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    public final String toString() {
        return this.value;
    }
}

package com.checkout.components.interfaces.error;

import com.checkout.components.interfaces.model.ComponentName;
import j0.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u000e\u000f\u0010\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0001\u0005\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/checkout/components/interfaces/error/CheckoutErrorDetails;", "", "<init>", "()V", "mobileSessionId", "", "getMobileSessionId", "()Ljava/lang/String;", "paymentSessionId", "getPaymentSessionId", "type", "Lcom/checkout/components/interfaces/model/ComponentName;", "getType", "()Lcom/checkout/components/interfaces/model/ComponentName;", "Integration", "Request", "PaymentMethod", "Submit", "Internal", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$Integration;", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$Internal;", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$PaymentMethod;", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$Request;", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$Submit;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class CheckoutErrorDetails {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$Integration;", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails;", "mobileSessionId", "", "paymentSessionId", "type", "Lcom/checkout/components/interfaces/model/ComponentName;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/ComponentName;)V", "getMobileSessionId", "()Ljava/lang/String;", "getPaymentSessionId", "getType", "()Lcom/checkout/components/interfaces/model/ComponentName;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Integration extends CheckoutErrorDetails {
        public static final int $stable = 8;
        private final String mobileSessionId;
        private final String paymentSessionId;
        private final ComponentName type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Integration(String mobileSessionId, String paymentSessionId, ComponentName componentName) {
            super(null);
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            this.mobileSessionId = mobileSessionId;
            this.paymentSessionId = paymentSessionId;
            this.type = componentName;
        }

        public static /* synthetic */ Integration copy$default(Integration integration, String str, String str2, ComponentName componentName, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = integration.mobileSessionId;
            }
            if ((i10 & 2) != 0) {
                str2 = integration.paymentSessionId;
            }
            if ((i10 & 4) != 0) {
                componentName = integration.type;
            }
            return integration.copy(str, str2, componentName);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMobileSessionId() {
            return this.mobileSessionId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        /* renamed from: component3, reason: from getter */
        public final ComponentName getType() {
            return this.type;
        }

        public final Integration copy(String mobileSessionId, String paymentSessionId, ComponentName type) {
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            return new Integration(mobileSessionId, paymentSessionId, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Integration)) {
                return false;
            }
            Integration integration = (Integration) other;
            return Intrinsics.areEqual(this.mobileSessionId, integration.mobileSessionId) && Intrinsics.areEqual(this.paymentSessionId, integration.paymentSessionId) && Intrinsics.areEqual(this.type, integration.type);
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getMobileSessionId() {
            return this.mobileSessionId;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public ComponentName getType() {
            return this.type;
        }

        public int hashCode() {
            int e10 = android.support.v4.media.session.a.e(this.paymentSessionId, this.mobileSessionId.hashCode() * 31);
            ComponentName componentName = this.type;
            return e10 + (componentName == null ? 0 : componentName.hashCode());
        }

        public String toString() {
            String str = this.mobileSessionId;
            String str2 = this.paymentSessionId;
            ComponentName componentName = this.type;
            StringBuilder p10 = f.p("Integration(mobileSessionId=", str, ", paymentSessionId=", str2, ", type=");
            p10.append(componentName);
            p10.append(")");
            return p10.toString();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$Internal;", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails;", "mobileSessionId", "", "paymentSessionId", "type", "Lcom/checkout/components/interfaces/model/ComponentName;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/ComponentName;)V", "getMobileSessionId", "()Ljava/lang/String;", "getPaymentSessionId", "getType", "()Lcom/checkout/components/interfaces/model/ComponentName;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Internal extends CheckoutErrorDetails {
        public static final int $stable = 8;
        private final String mobileSessionId;
        private final String paymentSessionId;
        private final ComponentName type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Internal(String mobileSessionId, String paymentSessionId, ComponentName type) {
            super(null);
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            Intrinsics.d(type, "type");
            this.mobileSessionId = mobileSessionId;
            this.paymentSessionId = paymentSessionId;
            this.type = type;
        }

        public static /* synthetic */ Internal copy$default(Internal internal, String str, String str2, ComponentName componentName, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = internal.mobileSessionId;
            }
            if ((i10 & 2) != 0) {
                str2 = internal.paymentSessionId;
            }
            if ((i10 & 4) != 0) {
                componentName = internal.type;
            }
            return internal.copy(str, str2, componentName);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMobileSessionId() {
            return this.mobileSessionId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        /* renamed from: component3, reason: from getter */
        public final ComponentName getType() {
            return this.type;
        }

        public final Internal copy(String mobileSessionId, String paymentSessionId, ComponentName type) {
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            Intrinsics.d(type, "type");
            return new Internal(mobileSessionId, paymentSessionId, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.mobileSessionId, internal.mobileSessionId) && Intrinsics.areEqual(this.paymentSessionId, internal.paymentSessionId) && Intrinsics.areEqual(this.type, internal.type);
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getMobileSessionId() {
            return this.mobileSessionId;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public ComponentName getType() {
            return this.type;
        }

        public int hashCode() {
            return this.type.hashCode() + android.support.v4.media.session.a.e(this.paymentSessionId, this.mobileSessionId.hashCode() * 31);
        }

        public String toString() {
            String str = this.mobileSessionId;
            String str2 = this.paymentSessionId;
            ComponentName componentName = this.type;
            StringBuilder p10 = f.p("Internal(mobileSessionId=", str, ", paymentSessionId=", str2, ", type=");
            p10.append(componentName);
            p10.append(")");
            return p10.toString();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$PaymentMethod;", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails;", "mobileSessionId", "", "paymentSessionId", "type", "Lcom/checkout/components/interfaces/model/ComponentName;", "paymentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/ComponentName;Ljava/lang/String;)V", "getMobileSessionId", "()Ljava/lang/String;", "getPaymentSessionId", "getType", "()Lcom/checkout/components/interfaces/model/ComponentName;", "getPaymentId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentMethod extends CheckoutErrorDetails {
        public static final int $stable = 8;
        private final String mobileSessionId;
        private final String paymentId;
        private final String paymentSessionId;
        private final ComponentName type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentMethod(String mobileSessionId, String paymentSessionId, ComponentName type, String str) {
            super(null);
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            Intrinsics.d(type, "type");
            this.mobileSessionId = mobileSessionId;
            this.paymentSessionId = paymentSessionId;
            this.type = type;
            this.paymentId = str;
        }

        public static /* synthetic */ PaymentMethod copy$default(PaymentMethod paymentMethod, String str, String str2, ComponentName componentName, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = paymentMethod.mobileSessionId;
            }
            if ((i10 & 2) != 0) {
                str2 = paymentMethod.paymentSessionId;
            }
            if ((i10 & 4) != 0) {
                componentName = paymentMethod.type;
            }
            if ((i10 & 8) != 0) {
                str3 = paymentMethod.paymentId;
            }
            return paymentMethod.copy(str, str2, componentName, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMobileSessionId() {
            return this.mobileSessionId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        /* renamed from: component3, reason: from getter */
        public final ComponentName getType() {
            return this.type;
        }

        /* renamed from: component4, reason: from getter */
        public final String getPaymentId() {
            return this.paymentId;
        }

        public final PaymentMethod copy(String mobileSessionId, String paymentSessionId, ComponentName type, String paymentId) {
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            Intrinsics.d(type, "type");
            return new PaymentMethod(mobileSessionId, paymentSessionId, type, paymentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentMethod)) {
                return false;
            }
            PaymentMethod paymentMethod = (PaymentMethod) other;
            return Intrinsics.areEqual(this.mobileSessionId, paymentMethod.mobileSessionId) && Intrinsics.areEqual(this.paymentSessionId, paymentMethod.paymentSessionId) && Intrinsics.areEqual(this.type, paymentMethod.type) && Intrinsics.areEqual(this.paymentId, paymentMethod.paymentId);
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getMobileSessionId() {
            return this.mobileSessionId;
        }

        public final String getPaymentId() {
            return this.paymentId;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public ComponentName getType() {
            return this.type;
        }

        public int hashCode() {
            int hashCode = (this.type.hashCode() + android.support.v4.media.session.a.e(this.paymentSessionId, this.mobileSessionId.hashCode() * 31)) * 31;
            String str = this.paymentId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            String str = this.mobileSessionId;
            String str2 = this.paymentSessionId;
            ComponentName componentName = this.type;
            String str3 = this.paymentId;
            StringBuilder p10 = f.p("PaymentMethod(mobileSessionId=", str, ", paymentSessionId=", str2, ", type=");
            p10.append(componentName);
            p10.append(", paymentId=");
            p10.append(str3);
            p10.append(")");
            return p10.toString();
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0019Jd\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\fHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$Request;", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails;", "mobileSessionId", "", "paymentSessionId", "type", "Lcom/checkout/components/interfaces/model/ComponentName;", "paymentId", "requestErrorCodes", "", "requestId", "status", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/ComponentName;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "getMobileSessionId", "()Ljava/lang/String;", "getPaymentSessionId", "getType", "()Lcom/checkout/components/interfaces/model/ComponentName;", "getPaymentId", "getRequestErrorCodes", "()Ljava/util/List;", "getRequestId", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/ComponentName;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$Request;", "equals", "", "other", "", "hashCode", "toString", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Request extends CheckoutErrorDetails {
        public static final int $stable = 8;
        private final String mobileSessionId;
        private final String paymentId;
        private final String paymentSessionId;
        private final List<String> requestErrorCodes;
        private final String requestId;
        private final Integer status;
        private final ComponentName type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(String mobileSessionId, String paymentSessionId, ComponentName componentName, String str, List<String> list, String str2, Integer num) {
            super(null);
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            this.mobileSessionId = mobileSessionId;
            this.paymentSessionId = paymentSessionId;
            this.type = componentName;
            this.paymentId = str;
            this.requestErrorCodes = list;
            this.requestId = str2;
            this.status = num;
        }

        public static /* synthetic */ Request copy$default(Request request, String str, String str2, ComponentName componentName, String str3, List list, String str4, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = request.mobileSessionId;
            }
            if ((i10 & 2) != 0) {
                str2 = request.paymentSessionId;
            }
            if ((i10 & 4) != 0) {
                componentName = request.type;
            }
            if ((i10 & 8) != 0) {
                str3 = request.paymentId;
            }
            if ((i10 & 16) != 0) {
                list = request.requestErrorCodes;
            }
            if ((i10 & 32) != 0) {
                str4 = request.requestId;
            }
            if ((i10 & 64) != 0) {
                num = request.status;
            }
            String str5 = str4;
            Integer num2 = num;
            List list2 = list;
            ComponentName componentName2 = componentName;
            return request.copy(str, str2, componentName2, str3, list2, str5, num2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMobileSessionId() {
            return this.mobileSessionId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        /* renamed from: component3, reason: from getter */
        public final ComponentName getType() {
            return this.type;
        }

        /* renamed from: component4, reason: from getter */
        public final String getPaymentId() {
            return this.paymentId;
        }

        public final List<String> component5() {
            return this.requestErrorCodes;
        }

        /* renamed from: component6, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        /* renamed from: component7, reason: from getter */
        public final Integer getStatus() {
            return this.status;
        }

        public final Request copy(String mobileSessionId, String paymentSessionId, ComponentName type, String paymentId, List<String> requestErrorCodes, String requestId, Integer status) {
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            return new Request(mobileSessionId, paymentSessionId, type, paymentId, requestErrorCodes, requestId, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            Request request = (Request) other;
            return Intrinsics.areEqual(this.mobileSessionId, request.mobileSessionId) && Intrinsics.areEqual(this.paymentSessionId, request.paymentSessionId) && Intrinsics.areEqual(this.type, request.type) && Intrinsics.areEqual(this.paymentId, request.paymentId) && Intrinsics.areEqual(this.requestErrorCodes, request.requestErrorCodes) && Intrinsics.areEqual(this.requestId, request.requestId) && Intrinsics.areEqual(this.status, request.status);
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getMobileSessionId() {
            return this.mobileSessionId;
        }

        public final String getPaymentId() {
            return this.paymentId;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        public final List<String> getRequestErrorCodes() {
            return this.requestErrorCodes;
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public final Integer getStatus() {
            return this.status;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public ComponentName getType() {
            return this.type;
        }

        public int hashCode() {
            int e10 = android.support.v4.media.session.a.e(this.paymentSessionId, this.mobileSessionId.hashCode() * 31);
            ComponentName componentName = this.type;
            int hashCode = (e10 + (componentName == null ? 0 : componentName.hashCode())) * 31;
            String str = this.paymentId;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<String> list = this.requestErrorCodes;
            int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.requestId;
            int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.status;
            return hashCode4 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            String str = this.mobileSessionId;
            String str2 = this.paymentSessionId;
            ComponentName componentName = this.type;
            String str3 = this.paymentId;
            List<String> list = this.requestErrorCodes;
            String str4 = this.requestId;
            Integer num = this.status;
            StringBuilder p10 = f.p("Request(mobileSessionId=", str, ", paymentSessionId=", str2, ", type=");
            p10.append(componentName);
            p10.append(", paymentId=");
            p10.append(str3);
            p10.append(", requestErrorCodes=");
            p10.append(list);
            p10.append(", requestId=");
            p10.append(str4);
            p10.append(", status=");
            p10.append(num);
            p10.append(")");
            return p10.toString();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/checkout/components/interfaces/error/CheckoutErrorDetails$Submit;", "Lcom/checkout/components/interfaces/error/CheckoutErrorDetails;", "mobileSessionId", "", "paymentSessionId", "type", "Lcom/checkout/components/interfaces/model/ComponentName;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/ComponentName;)V", "getMobileSessionId", "()Ljava/lang/String;", "getPaymentSessionId", "getType", "()Lcom/checkout/components/interfaces/model/ComponentName;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Submit extends CheckoutErrorDetails {
        public static final int $stable = 8;
        private final String mobileSessionId;
        private final String paymentSessionId;
        private final ComponentName type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Submit(String mobileSessionId, String paymentSessionId, ComponentName type) {
            super(null);
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            Intrinsics.d(type, "type");
            this.mobileSessionId = mobileSessionId;
            this.paymentSessionId = paymentSessionId;
            this.type = type;
        }

        public static /* synthetic */ Submit copy$default(Submit submit, String str, String str2, ComponentName componentName, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = submit.mobileSessionId;
            }
            if ((i10 & 2) != 0) {
                str2 = submit.paymentSessionId;
            }
            if ((i10 & 4) != 0) {
                componentName = submit.type;
            }
            return submit.copy(str, str2, componentName);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMobileSessionId() {
            return this.mobileSessionId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        /* renamed from: component3, reason: from getter */
        public final ComponentName getType() {
            return this.type;
        }

        public final Submit copy(String mobileSessionId, String paymentSessionId, ComponentName type) {
            Intrinsics.d(mobileSessionId, "mobileSessionId");
            Intrinsics.d(paymentSessionId, "paymentSessionId");
            Intrinsics.d(type, "type");
            return new Submit(mobileSessionId, paymentSessionId, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Submit)) {
                return false;
            }
            Submit submit = (Submit) other;
            return Intrinsics.areEqual(this.mobileSessionId, submit.mobileSessionId) && Intrinsics.areEqual(this.paymentSessionId, submit.paymentSessionId) && Intrinsics.areEqual(this.type, submit.type);
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getMobileSessionId() {
            return this.mobileSessionId;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public String getPaymentSessionId() {
            return this.paymentSessionId;
        }

        @Override // com.checkout.components.interfaces.error.CheckoutErrorDetails
        public ComponentName getType() {
            return this.type;
        }

        public int hashCode() {
            return this.type.hashCode() + android.support.v4.media.session.a.e(this.paymentSessionId, this.mobileSessionId.hashCode() * 31);
        }

        public String toString() {
            String str = this.mobileSessionId;
            String str2 = this.paymentSessionId;
            ComponentName componentName = this.type;
            StringBuilder p10 = f.p("Submit(mobileSessionId=", str, ", paymentSessionId=", str2, ", type=");
            p10.append(componentName);
            p10.append(")");
            return p10.toString();
        }
    }

    public /* synthetic */ CheckoutErrorDetails(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getMobileSessionId();

    public abstract String getPaymentSessionId();

    public abstract ComponentName getType();

    private CheckoutErrorDetails() {
    }
}

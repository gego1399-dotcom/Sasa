package com.checkout.components.interfaces.model;

import G8.a;
import G8.j;
import com.checkout.components.interfaces.api.StandaloneComponent;
import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.interfaces.component.CardCvvTokenizeResult;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/model/ComponentName;", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "getValue", "()Ljava/lang/String;", "Flow", "Address", "CardCvv", "Lcom/checkout/components/interfaces/model/ComponentName$Flow;", "Lcom/checkout/components/interfaces/model/PaymentMethodName;", "Lcom/checkout/components/interfaces/model/StandaloneComponentName;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface ComponentName {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/checkout/components/interfaces/model/ComponentName$Address;", "Lcom/checkout/components/interfaces/model/StandaloneComponentName;", "Lcom/checkout/components/interfaces/api/StandaloneComponent;", "LG8/a;", "configuration", "<init>", "(LG8/a;)V", "component1", "()LG8/a;", "copy", "(LG8/a;)Lcom/checkout/components/interfaces/model/ComponentName$Address;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "LG8/a;", "getConfiguration", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Address extends StandaloneComponentName<StandaloneComponent> {
        public static final int $stable = 8;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final a configuration;

        public Address(a configuration) {
            Intrinsics.d(configuration, "configuration");
            throw null;
        }

        public static Address copy$default(Address address, a configuration, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                address.getClass();
                configuration = null;
            }
            address.getClass();
            Intrinsics.d(configuration, "configuration");
            throw null;
        }

        public final a component1() {
            return null;
        }

        public final Address copy(a configuration) {
            Intrinsics.d(configuration, "configuration");
            throw null;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Address) && Intrinsics.areEqual(null, null);
        }

        public final a getConfiguration() {
            return null;
        }

        public final int hashCode() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/checkout/components/interfaces/model/ComponentName$CardCvv;", "Lcom/checkout/components/interfaces/model/StandaloneComponentName;", "Lcom/checkout/components/interfaces/api/TokenizableComponent;", "Lcom/checkout/components/interfaces/component/CardCvvTokenizeResult;", "LG8/j;", "configuration", "<init>", "(LG8/j;)V", "component1", "()LG8/j;", "copy", "(LG8/j;)Lcom/checkout/components/interfaces/model/ComponentName$CardCvv;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "LG8/j;", "getConfiguration", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CardCvv extends StandaloneComponentName<TokenizableComponent<CardCvvTokenizeResult>> {
        public static final int $stable = 8;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final j configuration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardCvv(j configuration) {
            super("card_cvv", configuration, null);
            Intrinsics.d(configuration, "configuration");
            this.configuration = configuration;
        }

        public static CardCvv copy$default(CardCvv cardCvv, j configuration, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                configuration = cardCvv.configuration;
            }
            cardCvv.getClass();
            Intrinsics.d(configuration, "configuration");
            return new CardCvv(configuration);
        }

        /* renamed from: component1, reason: from getter */
        public final j getConfiguration() {
            return this.configuration;
        }

        public final CardCvv copy(j configuration) {
            Intrinsics.d(configuration, "configuration");
            return new CardCvv(configuration);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CardCvv) && Intrinsics.areEqual(this.configuration, ((CardCvv) other).configuration);
        }

        public final j getConfiguration() {
            return this.configuration;
        }

        public final int hashCode() {
            return this.configuration.f5610a.hashCode();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/checkout/components/interfaces/model/ComponentName$Flow;", "Lcom/checkout/components/interfaces/model/ComponentName;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Ljava/lang/String;", "getValue", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Flow implements ComponentName {
        public static final int $stable = 0;
        public static final Flow INSTANCE = new Flow();

        private Flow() {
        }

        public final boolean equals(Object other) {
            return this == other || (other instanceof Flow);
        }

        @Override // com.checkout.components.interfaces.model.ComponentName
        /* renamed from: getValue */
        public final String getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String() {
            return "flow";
        }

        public final int hashCode() {
            return 1029944272;
        }

        public final String toString() {
            return "Flow";
        }
    }

    /* renamed from: getValue */
    String getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String();
}

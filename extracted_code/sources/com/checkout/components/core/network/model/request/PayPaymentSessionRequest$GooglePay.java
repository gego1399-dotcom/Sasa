package com.checkout.components.core.network.model.request;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import Rh.C;
import android.support.v4.media.session.a;
import com.checkout.components.interfaces.model.PaymentMethodName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001:\u0001#BE\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJP\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0018\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"com/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay", "Landroid/support/v4/media/session/a;", "Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay$GooglePayMetadata;", "metadata", "Lcom/checkout/components/core/network/model/request/SessionMetaData;", "sessionMetaData", "Lcom/checkout/components/core/network/model/request/ConfigurationOverrides;", "configurationOverrides", "Lcom/checkout/components/core/network/model/request/Source;", "source", "", "type", "Lcom/checkout/components/core/network/model/request/Risk;", "risk", "<init>", "(Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay$GooglePayMetadata;Lcom/checkout/components/core/network/model/request/SessionMetaData;Lcom/checkout/components/core/network/model/request/ConfigurationOverrides;Lcom/checkout/components/core/network/model/request/Source;Ljava/lang/String;Lcom/checkout/components/core/network/model/request/Risk;)V", "Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay;", "copy", "(Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay$GooglePayMetadata;Lcom/checkout/components/core/network/model/request/SessionMetaData;Lcom/checkout/components/core/network/model/request/ConfigurationOverrides;Lcom/checkout/components/core/network/model/request/Source;Ljava/lang/String;Lcom/checkout/components/core/network/model/request/Risk;)Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay;", "b", "Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay$GooglePayMetadata;", "getMetadata", "()Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay$GooglePayMetadata;", "getMetadata$annotations", "()V", "c", "Lcom/checkout/components/core/network/model/request/SessionMetaData;", "getSessionMetaData", "()Lcom/checkout/components/core/network/model/request/SessionMetaData;", "getSessionMetaData$annotations", "d", "Lcom/checkout/components/core/network/model/request/ConfigurationOverrides;", "getConfigurationOverrides", "()Lcom/checkout/components/core/network/model/request/ConfigurationOverrides;", "getConfigurationOverrides$annotations", "GooglePayMetadata", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PayPaymentSessionRequest$GooglePay extends a {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final GooglePayMetadata metadata;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final SessionMetaData sessionMetaData;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final ConfigurationOverrides configurationOverrides;

    /* renamed from: e, reason: collision with root package name */
    public final Source f25742e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25743f;

    /* renamed from: g, reason: collision with root package name */
    public final Risk f25744g;

    @InterfaceC0532s(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay$GooglePayMetadata;", "", "", "gatewayMerchantID", "<init>", "(Ljava/lang/String;)V", "copy", "(Ljava/lang/String;)Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay$GooglePayMetadata;", "a", "Ljava/lang/String;", "getGatewayMerchantID", "()Ljava/lang/String;", "getGatewayMerchantID$annotations", "()V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GooglePayMetadata {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final String gatewayMerchantID;

        public GooglePayMetadata(@InterfaceC0529o(name = "gateway_merchant_id") String gatewayMerchantID) {
            Intrinsics.d(gatewayMerchantID, "gatewayMerchantID");
            this.gatewayMerchantID = gatewayMerchantID;
        }

        @InterfaceC0529o(name = "gateway_merchant_id")
        public static /* synthetic */ void getGatewayMerchantID$annotations() {
        }

        public final GooglePayMetadata copy(@InterfaceC0529o(name = "gateway_merchant_id") String gatewayMerchantID) {
            Intrinsics.d(gatewayMerchantID, "gatewayMerchantID");
            return new GooglePayMetadata(gatewayMerchantID);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GooglePayMetadata) && Intrinsics.areEqual(this.gatewayMerchantID, ((GooglePayMetadata) obj).gatewayMerchantID);
        }

        public final int hashCode() {
            return this.gatewayMerchantID.hashCode();
        }

        public final String toString() {
            return B.m("GooglePayMetadata(gatewayMerchantID=", this.gatewayMerchantID, ")");
        }
    }

    public PayPaymentSessionRequest$GooglePay(@InterfaceC0529o(name = "googlepay_metadata") GooglePayMetadata metadata, @InterfaceC0529o(name = "session_metadata") SessionMetaData sessionMetaData, @InterfaceC0529o(name = "configuration_overrides") ConfigurationOverrides configurationOverrides, Source source, String type, Risk risk) {
        Intrinsics.d(metadata, "metadata");
        Intrinsics.d(sessionMetaData, "sessionMetaData");
        Intrinsics.d(source, "source");
        Intrinsics.d(type, "type");
        this.metadata = metadata;
        this.sessionMetaData = sessionMetaData;
        this.configurationOverrides = configurationOverrides;
        this.f25742e = source;
        this.f25743f = type;
        this.f25744g = risk;
    }

    @InterfaceC0529o(name = "configuration_overrides")
    public static /* synthetic */ void getConfigurationOverrides$annotations() {
    }

    @InterfaceC0529o(name = "googlepay_metadata")
    public static /* synthetic */ void getMetadata$annotations() {
    }

    @InterfaceC0529o(name = "session_metadata")
    public static /* synthetic */ void getSessionMetaData$annotations() {
    }

    public final PayPaymentSessionRequest$GooglePay copy(@InterfaceC0529o(name = "googlepay_metadata") GooglePayMetadata metadata, @InterfaceC0529o(name = "session_metadata") SessionMetaData sessionMetaData, @InterfaceC0529o(name = "configuration_overrides") ConfigurationOverrides configurationOverrides, Source source, String type, Risk risk) {
        Intrinsics.d(metadata, "metadata");
        Intrinsics.d(sessionMetaData, "sessionMetaData");
        Intrinsics.d(source, "source");
        Intrinsics.d(type, "type");
        return new PayPaymentSessionRequest$GooglePay(metadata, sessionMetaData, configurationOverrides, source, type, risk);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayPaymentSessionRequest$GooglePay)) {
            return false;
        }
        PayPaymentSessionRequest$GooglePay payPaymentSessionRequest$GooglePay = (PayPaymentSessionRequest$GooglePay) obj;
        return Intrinsics.areEqual(this.metadata, payPaymentSessionRequest$GooglePay.metadata) && Intrinsics.areEqual(this.sessionMetaData, payPaymentSessionRequest$GooglePay.sessionMetaData) && Intrinsics.areEqual(this.configurationOverrides, payPaymentSessionRequest$GooglePay.configurationOverrides) && Intrinsics.areEqual(this.f25742e, payPaymentSessionRequest$GooglePay.f25742e) && Intrinsics.areEqual(this.f25743f, payPaymentSessionRequest$GooglePay.f25743f) && Intrinsics.areEqual(this.f25744g, payPaymentSessionRequest$GooglePay.f25744g);
    }

    public final int hashCode() {
        int hashCode = (this.sessionMetaData.hashCode() + (this.metadata.gatewayMerchantID.hashCode() * 31)) * 31;
        ConfigurationOverrides configurationOverrides = this.configurationOverrides;
        int e10 = C.e((this.f25742e.hashCode() + ((hashCode + (configurationOverrides == null ? 0 : configurationOverrides.hashCode())) * 31)) * 31, 31, this.f25743f);
        Risk risk = this.f25744g;
        return e10 + (risk != null ? risk.deviceSessionId.hashCode() : 0);
    }

    public final String toString() {
        return "GooglePay(metadata=" + this.metadata + ", sessionMetaData=" + this.sessionMetaData + ", configurationOverrides=" + this.configurationOverrides + ", source=" + this.f25742e + ", type=" + this.f25743f + ", risk=" + this.f25744g + ")";
    }

    public /* synthetic */ PayPaymentSessionRequest$GooglePay(GooglePayMetadata googlePayMetadata, SessionMetaData sessionMetaData, ConfigurationOverrides configurationOverrides, Source source, String str, Risk risk, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(googlePayMetadata, sessionMetaData, (i10 & 4) != 0 ? null : configurationOverrides, source, (i10 & 16) != 0 ? PaymentMethodName.INSTANCE.getGooglePay().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String() : str, (i10 & 32) != 0 ? null : risk);
    }
}

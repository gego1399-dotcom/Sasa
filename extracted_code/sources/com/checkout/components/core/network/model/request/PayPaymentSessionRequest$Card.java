package com.checkout.components.core.network.model.request;

import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import Rh.C;
import android.support.v4.media.session.a;
import com.checkout.components.interfaces.model.PaymentMethodName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJP\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"com/checkout/components/core/network/model/request/PayPaymentSessionRequest$Card", "Landroid/support/v4/media/session/a;", "Lcom/checkout/components/core/network/model/request/CardMetadata;", "cardMetadata", "Lcom/checkout/components/core/network/model/request/SessionMetaData;", "sessionMetaData", "Lcom/checkout/components/core/network/model/request/Processing;", "processing", "Lcom/checkout/components/core/network/model/request/Source;", "source", "", "type", "Lcom/checkout/components/core/network/model/request/Risk;", "risk", "<init>", "(Lcom/checkout/components/core/network/model/request/CardMetadata;Lcom/checkout/components/core/network/model/request/SessionMetaData;Lcom/checkout/components/core/network/model/request/Processing;Lcom/checkout/components/core/network/model/request/Source;Ljava/lang/String;Lcom/checkout/components/core/network/model/request/Risk;)V", "Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$Card;", "copy", "(Lcom/checkout/components/core/network/model/request/CardMetadata;Lcom/checkout/components/core/network/model/request/SessionMetaData;Lcom/checkout/components/core/network/model/request/Processing;Lcom/checkout/components/core/network/model/request/Source;Ljava/lang/String;Lcom/checkout/components/core/network/model/request/Risk;)Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$Card;", "b", "Lcom/checkout/components/core/network/model/request/CardMetadata;", "getCardMetadata", "()Lcom/checkout/components/core/network/model/request/CardMetadata;", "getCardMetadata$annotations", "()V", "c", "Lcom/checkout/components/core/network/model/request/SessionMetaData;", "getSessionMetaData", "()Lcom/checkout/components/core/network/model/request/SessionMetaData;", "getSessionMetaData$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PayPaymentSessionRequest$Card extends a {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final CardMetadata cardMetadata;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final SessionMetaData sessionMetaData;

    /* renamed from: d, reason: collision with root package name */
    public final Processing f25735d;

    /* renamed from: e, reason: collision with root package name */
    public final Source f25736e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25737f;

    /* renamed from: g, reason: collision with root package name */
    public final Risk f25738g;

    public PayPaymentSessionRequest$Card(@InterfaceC0529o(name = "card_metadata") CardMetadata cardMetadata, @InterfaceC0529o(name = "session_metadata") SessionMetaData sessionMetaData, Processing processing, Source source, String type, Risk risk) {
        Intrinsics.d(cardMetadata, "cardMetadata");
        Intrinsics.d(sessionMetaData, "sessionMetaData");
        Intrinsics.d(source, "source");
        Intrinsics.d(type, "type");
        this.cardMetadata = cardMetadata;
        this.sessionMetaData = sessionMetaData;
        this.f25735d = processing;
        this.f25736e = source;
        this.f25737f = type;
        this.f25738g = risk;
    }

    @InterfaceC0529o(name = "card_metadata")
    public static /* synthetic */ void getCardMetadata$annotations() {
    }

    @InterfaceC0529o(name = "session_metadata")
    public static /* synthetic */ void getSessionMetaData$annotations() {
    }

    public final PayPaymentSessionRequest$Card copy(@InterfaceC0529o(name = "card_metadata") CardMetadata cardMetadata, @InterfaceC0529o(name = "session_metadata") SessionMetaData sessionMetaData, Processing processing, Source source, String type, Risk risk) {
        Intrinsics.d(cardMetadata, "cardMetadata");
        Intrinsics.d(sessionMetaData, "sessionMetaData");
        Intrinsics.d(source, "source");
        Intrinsics.d(type, "type");
        return new PayPaymentSessionRequest$Card(cardMetadata, sessionMetaData, processing, source, type, risk);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayPaymentSessionRequest$Card)) {
            return false;
        }
        PayPaymentSessionRequest$Card payPaymentSessionRequest$Card = (PayPaymentSessionRequest$Card) obj;
        return Intrinsics.areEqual(this.cardMetadata, payPaymentSessionRequest$Card.cardMetadata) && Intrinsics.areEqual(this.sessionMetaData, payPaymentSessionRequest$Card.sessionMetaData) && Intrinsics.areEqual(this.f25735d, payPaymentSessionRequest$Card.f25735d) && Intrinsics.areEqual(this.f25736e, payPaymentSessionRequest$Card.f25736e) && Intrinsics.areEqual(this.f25737f, payPaymentSessionRequest$Card.f25737f) && Intrinsics.areEqual(this.f25738g, payPaymentSessionRequest$Card.f25738g);
    }

    public final int hashCode() {
        int hashCode = (this.sessionMetaData.hashCode() + (this.cardMetadata.f25723a.hashCode() * 31)) * 31;
        Processing processing = this.f25735d;
        int e10 = C.e((this.f25736e.hashCode() + ((hashCode + (processing == null ? 0 : processing.preferredScheme.hashCode())) * 31)) * 31, 31, this.f25737f);
        Risk risk = this.f25738g;
        return e10 + (risk != null ? risk.deviceSessionId.hashCode() : 0);
    }

    public final String toString() {
        return "Card(cardMetadata=" + this.cardMetadata + ", sessionMetaData=" + this.sessionMetaData + ", processing=" + this.f25735d + ", source=" + this.f25736e + ", type=" + this.f25737f + ", risk=" + this.f25738g + ")";
    }

    public /* synthetic */ PayPaymentSessionRequest$Card(CardMetadata cardMetadata, SessionMetaData sessionMetaData, Processing processing, Source source, String str, Risk risk, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cardMetadata, sessionMetaData, (i10 & 4) != 0 ? null : processing, source, (i10 & 16) != 0 ? PaymentMethodName.INSTANCE.getCard().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String() : str, (i10 & 32) != 0 ? null : risk);
    }
}

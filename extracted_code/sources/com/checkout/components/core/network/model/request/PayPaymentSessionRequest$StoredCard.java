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
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJF\u0010\u000f\u001a\u00020\u000e2\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"com/checkout/components/core/network/model/request/PayPaymentSessionRequest$StoredCard", "Landroid/support/v4/media/session/a;", "Lcom/checkout/components/core/network/model/request/CardMetadata;", "cardMetadata", "Lcom/checkout/components/core/network/model/request/SessionMetaData;", "sessionMetaData", "Lcom/checkout/components/core/network/model/request/StoredCardSource;", "source", "", "type", "Lcom/checkout/components/core/network/model/request/Risk;", "risk", "<init>", "(Lcom/checkout/components/core/network/model/request/CardMetadata;Lcom/checkout/components/core/network/model/request/SessionMetaData;Lcom/checkout/components/core/network/model/request/StoredCardSource;Ljava/lang/String;Lcom/checkout/components/core/network/model/request/Risk;)V", "Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$StoredCard;", "copy", "(Lcom/checkout/components/core/network/model/request/CardMetadata;Lcom/checkout/components/core/network/model/request/SessionMetaData;Lcom/checkout/components/core/network/model/request/StoredCardSource;Ljava/lang/String;Lcom/checkout/components/core/network/model/request/Risk;)Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$StoredCard;", "b", "Lcom/checkout/components/core/network/model/request/CardMetadata;", "getCardMetadata", "()Lcom/checkout/components/core/network/model/request/CardMetadata;", "getCardMetadata$annotations", "()V", "c", "Lcom/checkout/components/core/network/model/request/SessionMetaData;", "getSessionMetaData", "()Lcom/checkout/components/core/network/model/request/SessionMetaData;", "getSessionMetaData$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PayPaymentSessionRequest$StoredCard extends a {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final CardMetadata cardMetadata;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final SessionMetaData sessionMetaData;

    /* renamed from: d, reason: collision with root package name */
    public final StoredCardSource f25754d;

    /* renamed from: e, reason: collision with root package name */
    public final String f25755e;

    /* renamed from: f, reason: collision with root package name */
    public final Risk f25756f;

    public PayPaymentSessionRequest$StoredCard(@InterfaceC0529o(name = "card_metadata") CardMetadata cardMetadata, @InterfaceC0529o(name = "session_metadata") SessionMetaData sessionMetaData, StoredCardSource source, String type, Risk risk) {
        Intrinsics.d(sessionMetaData, "sessionMetaData");
        Intrinsics.d(source, "source");
        Intrinsics.d(type, "type");
        this.cardMetadata = cardMetadata;
        this.sessionMetaData = sessionMetaData;
        this.f25754d = source;
        this.f25755e = type;
        this.f25756f = risk;
    }

    @InterfaceC0529o(name = "card_metadata")
    public static /* synthetic */ void getCardMetadata$annotations() {
    }

    @InterfaceC0529o(name = "session_metadata")
    public static /* synthetic */ void getSessionMetaData$annotations() {
    }

    public final PayPaymentSessionRequest$StoredCard copy(@InterfaceC0529o(name = "card_metadata") CardMetadata cardMetadata, @InterfaceC0529o(name = "session_metadata") SessionMetaData sessionMetaData, StoredCardSource source, String type, Risk risk) {
        Intrinsics.d(sessionMetaData, "sessionMetaData");
        Intrinsics.d(source, "source");
        Intrinsics.d(type, "type");
        return new PayPaymentSessionRequest$StoredCard(cardMetadata, sessionMetaData, source, type, risk);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayPaymentSessionRequest$StoredCard)) {
            return false;
        }
        PayPaymentSessionRequest$StoredCard payPaymentSessionRequest$StoredCard = (PayPaymentSessionRequest$StoredCard) obj;
        return Intrinsics.areEqual(this.cardMetadata, payPaymentSessionRequest$StoredCard.cardMetadata) && Intrinsics.areEqual(this.sessionMetaData, payPaymentSessionRequest$StoredCard.sessionMetaData) && Intrinsics.areEqual(this.f25754d, payPaymentSessionRequest$StoredCard.f25754d) && Intrinsics.areEqual(this.f25755e, payPaymentSessionRequest$StoredCard.f25755e) && Intrinsics.areEqual(this.f25756f, payPaymentSessionRequest$StoredCard.f25756f);
    }

    public final int hashCode() {
        CardMetadata cardMetadata = this.cardMetadata;
        int e10 = C.e((this.f25754d.hashCode() + ((this.sessionMetaData.hashCode() + ((cardMetadata == null ? 0 : cardMetadata.f25723a.hashCode()) * 31)) * 31)) * 31, 31, this.f25755e);
        Risk risk = this.f25756f;
        return e10 + (risk != null ? risk.deviceSessionId.hashCode() : 0);
    }

    public final String toString() {
        return "StoredCard(cardMetadata=" + this.cardMetadata + ", sessionMetaData=" + this.sessionMetaData + ", source=" + this.f25754d + ", type=" + this.f25755e + ", risk=" + this.f25756f + ")";
    }

    public /* synthetic */ PayPaymentSessionRequest$StoredCard(CardMetadata cardMetadata, SessionMetaData sessionMetaData, StoredCardSource storedCardSource, String str, Risk risk, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cardMetadata, sessionMetaData, storedCardSource, (i10 & 8) != 0 ? PaymentMethodName.INSTANCE.getStoredCard().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String() : str, (i10 & 16) != 0 ? null : risk);
    }
}

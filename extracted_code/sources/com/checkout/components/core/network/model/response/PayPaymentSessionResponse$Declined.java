package com.checkout.components.core.network.model.response;

import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import com.checkout.components.interfaces.model.PaymentMethodName;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l8.EnumC4145a;
import l8.b;
import l8.e;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ8\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"com/checkout/components/core/network/model/response/PayPaymentSessionResponse$Declined", "Ll8/b;", "", User.JsonKeys.ID, "Lcom/checkout/components/interfaces/model/PaymentMethodName;", "type", "Ll8/a;", "declineReason", "Ll8/e;", "status", "<init>", "(Ljava/lang/String;Lcom/checkout/components/interfaces/model/PaymentMethodName;Ll8/a;Ll8/e;)V", "Lcom/checkout/components/core/network/model/response/PayPaymentSessionResponse$Declined;", "copy", "(Ljava/lang/String;Lcom/checkout/components/interfaces/model/PaymentMethodName;Ll8/a;Ll8/e;)Lcom/checkout/components/core/network/model/response/PayPaymentSessionResponse$Declined;", "c", "Ll8/a;", "getDeclineReason", "()Ll8/a;", "getDeclineReason$annotations", "()V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PayPaymentSessionResponse$Declined extends b {

    /* renamed from: a, reason: collision with root package name */
    public final String f25839a;

    /* renamed from: b, reason: collision with root package name */
    public final PaymentMethodName f25840b;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final EnumC4145a declineReason;

    /* renamed from: d, reason: collision with root package name */
    public final e f25842d;

    static {
        PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
    }

    public PayPaymentSessionResponse$Declined(String id2, PaymentMethodName type, @InterfaceC0529o(name = "decline_reason") EnumC4145a declineReason, e status) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(type, "type");
        Intrinsics.d(declineReason, "declineReason");
        Intrinsics.d(status, "status");
        this.f25839a = id2;
        this.f25840b = type;
        this.declineReason = declineReason;
        this.f25842d = status;
    }

    @InterfaceC0529o(name = "decline_reason")
    public static /* synthetic */ void getDeclineReason$annotations() {
    }

    @Override // l8.b
    /* renamed from: a, reason: from getter */
    public final String getF25839a() {
        return this.f25839a;
    }

    @Override // l8.b
    /* renamed from: b, reason: from getter */
    public final e getF25842d() {
        return this.f25842d;
    }

    public final PayPaymentSessionResponse$Declined copy(String id2, PaymentMethodName type, @InterfaceC0529o(name = "decline_reason") EnumC4145a declineReason, e status) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(type, "type");
        Intrinsics.d(declineReason, "declineReason");
        Intrinsics.d(status, "status");
        return new PayPaymentSessionResponse$Declined(id2, type, declineReason, status);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayPaymentSessionResponse$Declined)) {
            return false;
        }
        PayPaymentSessionResponse$Declined payPaymentSessionResponse$Declined = (PayPaymentSessionResponse$Declined) obj;
        return Intrinsics.areEqual(this.f25839a, payPaymentSessionResponse$Declined.f25839a) && Intrinsics.areEqual(this.f25840b, payPaymentSessionResponse$Declined.f25840b) && this.declineReason == payPaymentSessionResponse$Declined.declineReason && this.f25842d == payPaymentSessionResponse$Declined.f25842d;
    }

    public final int hashCode() {
        return this.f25842d.hashCode() + ((this.declineReason.hashCode() + ((this.f25840b.hashCode() + (this.f25839a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Declined(id=" + this.f25839a + ", type=" + this.f25840b + ", declineReason=" + this.declineReason + ", status=" + this.f25842d + ")";
    }
}

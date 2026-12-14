package com.checkout.components.core.network.model.response;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import Rh.C;
import io.sentry.protocol.User;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJF\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/checkout/components/core/network/model/response/PaymentContextResponse;", "", "", User.JsonKeys.ID, "status", "type", "declineReason", "Lcom/checkout/components/core/network/model/response/PartnerMetadata;", "partnerMetadata", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/core/network/model/response/PartnerMetadata;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/core/network/model/response/PartnerMetadata;)Lcom/checkout/components/core/network/model/response/PaymentContextResponse;", "d", "Ljava/lang/String;", "getDeclineReason", "()Ljava/lang/String;", "getDeclineReason$annotations", "()V", "e", "Lcom/checkout/components/core/network/model/response/PartnerMetadata;", "getPartnerMetadata", "()Lcom/checkout/components/core/network/model/response/PartnerMetadata;", "getPartnerMetadata$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaymentContextResponse {

    /* renamed from: a, reason: collision with root package name */
    public final String f25860a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25861b;

    /* renamed from: c, reason: collision with root package name */
    public final String f25862c;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String declineReason;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final PartnerMetadata partnerMetadata;

    public PaymentContextResponse(String id2, String status, String type, @InterfaceC0529o(name = "decline_reason") String str, @InterfaceC0529o(name = "partner_metadata") PartnerMetadata partnerMetadata) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(status, "status");
        Intrinsics.d(type, "type");
        this.f25860a = id2;
        this.f25861b = status;
        this.f25862c = type;
        this.declineReason = str;
        this.partnerMetadata = partnerMetadata;
    }

    @InterfaceC0529o(name = "decline_reason")
    public static /* synthetic */ void getDeclineReason$annotations() {
    }

    @InterfaceC0529o(name = "partner_metadata")
    public static /* synthetic */ void getPartnerMetadata$annotations() {
    }

    public final PaymentContextResponse copy(String id2, String status, String type, @InterfaceC0529o(name = "decline_reason") String declineReason, @InterfaceC0529o(name = "partner_metadata") PartnerMetadata partnerMetadata) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(status, "status");
        Intrinsics.d(type, "type");
        return new PaymentContextResponse(id2, status, type, declineReason, partnerMetadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentContextResponse)) {
            return false;
        }
        PaymentContextResponse paymentContextResponse = (PaymentContextResponse) obj;
        return Intrinsics.areEqual(this.f25860a, paymentContextResponse.f25860a) && Intrinsics.areEqual(this.f25861b, paymentContextResponse.f25861b) && Intrinsics.areEqual(this.f25862c, paymentContextResponse.f25862c) && Intrinsics.areEqual(this.declineReason, paymentContextResponse.declineReason) && Intrinsics.areEqual(this.partnerMetadata, paymentContextResponse.partnerMetadata);
    }

    public final int hashCode() {
        int e10 = C.e(C.e(this.f25860a.hashCode() * 31, 31, this.f25861b), 31, this.f25862c);
        String str = this.declineReason;
        int hashCode = (e10 + (str == null ? 0 : str.hashCode())) * 31;
        PartnerMetadata partnerMetadata = this.partnerMetadata;
        return hashCode + (partnerMetadata != null ? partnerMetadata.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = f.p("PaymentContextResponse(id=", this.f25860a, ", status=", this.f25861b, ", type=");
        B.z(p10, this.f25862c, ", declineReason=", this.declineReason, ", partnerMetadata=");
        p10.append(this.partnerMetadata);
        p10.append(")");
        return p10.toString();
    }

    public /* synthetic */ PaymentContextResponse(String str, String str2, String str3, String str4, PartnerMetadata partnerMetadata, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : partnerMetadata);
    }
}

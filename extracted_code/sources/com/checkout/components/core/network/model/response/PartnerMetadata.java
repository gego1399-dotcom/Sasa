package com.checkout.components.core.network.model.response;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u0007\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/checkout/components/core/network/model/response/PartnerMetadata;", "", "", "sessionId", "clientToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/checkout/components/core/network/model/response/PartnerMetadata;", "a", "Ljava/lang/String;", "getSessionId", "()Ljava/lang/String;", "getSessionId$annotations", "()V", "b", "getClientToken", "getClientToken$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PartnerMetadata {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String sessionId;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String clientToken;

    public PartnerMetadata(@InterfaceC0529o(name = "session_id") String str, @InterfaceC0529o(name = "client_token") String str2) {
        this.sessionId = str;
        this.clientToken = str2;
    }

    @InterfaceC0529o(name = "client_token")
    public static /* synthetic */ void getClientToken$annotations() {
    }

    @InterfaceC0529o(name = PerseusUserLocalDataStoreImpl.SESSION_ID_KEY)
    public static /* synthetic */ void getSessionId$annotations() {
    }

    public final PartnerMetadata copy(@InterfaceC0529o(name = "session_id") String sessionId, @InterfaceC0529o(name = "client_token") String clientToken) {
        return new PartnerMetadata(sessionId, clientToken);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerMetadata)) {
            return false;
        }
        PartnerMetadata partnerMetadata = (PartnerMetadata) obj;
        return Intrinsics.areEqual(this.sessionId, partnerMetadata.sessionId) && Intrinsics.areEqual(this.clientToken, partnerMetadata.clientToken);
    }

    public final int hashCode() {
        String str = this.sessionId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clientToken;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return B.o("PartnerMetadata(sessionId=", this.sessionId, ", clientToken=", this.clientToken, ")");
    }

    public /* synthetic */ PartnerMetadata(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}

package com.checkout.components.card.operations.network.model;

import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import j0.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\t\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\f\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\u000eR(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/checkout/components/card/operations/network/model/ErrorResponse;", "", "", "requestId", "errorType", "", "errorCodes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/checkout/components/card/operations/network/model/ErrorResponse;", "a", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", "getRequestId$annotations", "()V", "b", "getErrorType", "getErrorType$annotations", "c", "Ljava/util/List;", "getErrorCodes", "()Ljava/util/List;", "getErrorCodes$annotations", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ErrorResponse {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String requestId;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String errorType;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final List errorCodes;

    public ErrorResponse(@InterfaceC0529o(name = "request_id") String str, @InterfaceC0529o(name = "error_type") String str2, @InterfaceC0529o(name = "error_codes") List<String> list) {
        this.requestId = str;
        this.errorType = str2;
        this.errorCodes = list;
    }

    @InterfaceC0529o(name = "error_codes")
    public static /* synthetic */ void getErrorCodes$annotations() {
    }

    @InterfaceC0529o(name = "error_type")
    public static /* synthetic */ void getErrorType$annotations() {
    }

    @InterfaceC0529o(name = "request_id")
    public static /* synthetic */ void getRequestId$annotations() {
    }

    public final ErrorResponse copy(@InterfaceC0529o(name = "request_id") String requestId, @InterfaceC0529o(name = "error_type") String errorType, @InterfaceC0529o(name = "error_codes") List<String> errorCodes) {
        return new ErrorResponse(requestId, errorType, errorCodes);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorResponse)) {
            return false;
        }
        ErrorResponse errorResponse = (ErrorResponse) obj;
        return Intrinsics.areEqual(this.requestId, errorResponse.requestId) && Intrinsics.areEqual(this.errorType, errorResponse.errorType) && Intrinsics.areEqual(this.errorCodes, errorResponse.errorCodes);
    }

    public final int hashCode() {
        String str = this.requestId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorType;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.errorCodes;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = f.p("ErrorResponse(requestId=", this.requestId, ", errorType=", this.errorType, ", errorCodes=");
        p10.append(this.errorCodes);
        p10.append(")");
        return p10.toString();
    }
}

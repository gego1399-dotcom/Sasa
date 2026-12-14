package com.checkout.components.insight.data.dto;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import j0.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4630b;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0013B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJH\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/insight/data/dto/ErrorDetails;", "", "", "name", "message", "stack", "Lcom/checkout/components/insight/data/dto/ErrorDetails$Details;", "details", "errorType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/insight/data/dto/ErrorDetails$Details;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/insight/data/dto/ErrorDetails$Details;Ljava/lang/String;)Lcom/checkout/components/insight/data/dto/ErrorDetails;", "e", "Ljava/lang/String;", "getErrorType", "()Ljava/lang/String;", "getErrorType$annotations", "()V", "Details", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ErrorDetails {

    /* renamed from: a, reason: collision with root package name */
    public final String f25884a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25885b;

    /* renamed from: c, reason: collision with root package name */
    public final String f25886c;

    /* renamed from: d, reason: collision with root package name */
    public final Details f25887d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String errorType;

    public ErrorDetails(String name, String message, String str, Details details, @InterfaceC0529o(name = "type") String str2) {
        Intrinsics.d(name, "name");
        Intrinsics.d(message, "message");
        this.f25884a = name;
        this.f25885b = message;
        this.f25886c = str;
        this.f25887d = details;
        this.errorType = str2;
    }

    @InterfaceC0529o(name = "type")
    public static /* synthetic */ void getErrorType$annotations() {
    }

    public final ErrorDetails copy(String name, String message, String stack, Details details, @InterfaceC0529o(name = "type") String errorType) {
        Intrinsics.d(name, "name");
        Intrinsics.d(message, "message");
        return new ErrorDetails(name, message, stack, details, errorType);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorDetails)) {
            return false;
        }
        ErrorDetails errorDetails = (ErrorDetails) obj;
        return Intrinsics.areEqual(this.f25884a, errorDetails.f25884a) && Intrinsics.areEqual(this.f25885b, errorDetails.f25885b) && Intrinsics.areEqual(this.f25886c, errorDetails.f25886c) && Intrinsics.areEqual(this.f25887d, errorDetails.f25887d) && Intrinsics.areEqual(this.errorType, errorDetails.errorType);
    }

    public final int hashCode() {
        int c2 = AbstractC4630b.c(this.f25885b, this.f25884a.hashCode() * 31);
        String str = this.f25886c;
        int hashCode = (c2 + (str == null ? 0 : str.hashCode())) * 31;
        Details details = this.f25887d;
        int hashCode2 = (hashCode + (details == null ? 0 : details.hashCode())) * 31;
        String str2 = this.errorType;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = f.p("ErrorDetails(name=", this.f25884a, ", message=", this.f25885b, ", stack=");
        p10.append(this.f25886c);
        p10.append(", details=");
        p10.append(this.f25887d);
        p10.append(", errorType=");
        return B.q(p10, this.errorType, ")");
    }

    @InterfaceC0532s(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJF\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/checkout/components/insight/data/dto/ErrorDetails$Details;", "", "", "type", "", "requestErrorCodes", "requestId", "", "status", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Lcom/checkout/components/insight/data/dto/ErrorDetails$Details;", "b", "Ljava/util/List;", "getRequestErrorCodes", "()Ljava/util/List;", "getRequestErrorCodes$annotations", "()V", "c", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", "getRequestId$annotations", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Details {

        /* renamed from: a, reason: collision with root package name */
        public final String f25889a;

        /* renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final List requestErrorCodes;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final String requestId;

        /* renamed from: d, reason: collision with root package name */
        public final Integer f25892d;

        public Details(String str, @InterfaceC0529o(name = "request_error_codes") List<String> list, @InterfaceC0529o(name = "request_id") String str2, Integer num) {
            this.f25889a = str;
            this.requestErrorCodes = list;
            this.requestId = str2;
            this.f25892d = num;
        }

        @InterfaceC0529o(name = "request_error_codes")
        public static /* synthetic */ void getRequestErrorCodes$annotations() {
        }

        @InterfaceC0529o(name = "request_id")
        public static /* synthetic */ void getRequestId$annotations() {
        }

        public final Details copy(String type, @InterfaceC0529o(name = "request_error_codes") List<String> requestErrorCodes, @InterfaceC0529o(name = "request_id") String requestId, Integer status) {
            return new Details(type, requestErrorCodes, requestId, status);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Details)) {
                return false;
            }
            Details details = (Details) obj;
            return Intrinsics.areEqual(this.f25889a, details.f25889a) && Intrinsics.areEqual(this.requestErrorCodes, details.requestErrorCodes) && Intrinsics.areEqual(this.requestId, details.requestId) && Intrinsics.areEqual(this.f25892d, details.f25892d);
        }

        public final int hashCode() {
            String str = this.f25889a;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            List list = this.requestErrorCodes;
            int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.requestId;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.f25892d;
            return hashCode3 + (num != null ? num.hashCode() : 0);
        }

        public final String toString() {
            return "Details(type=" + this.f25889a + ", requestErrorCodes=" + this.requestErrorCodes + ", requestId=" + this.requestId + ", status=" + this.f25892d + ")";
        }

        public /* synthetic */ Details(String str, List list, String str2, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : num);
        }
    }

    public /* synthetic */ ErrorDetails(String str, String str2, String str3, Details details, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : details, (i10 & 16) != 0 ? null : str4);
    }
}

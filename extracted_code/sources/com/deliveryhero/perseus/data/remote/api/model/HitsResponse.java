package com.deliveryhero.perseus.data.remote.api.model;

import Ne.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR&\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;", "", "status", "", "timestamp", "message", "errors", "", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponseErrorInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getTimestamp", "setTimestamp", "getMessage", "setMessage", "getErrors", "()Ljava/util/List;", "setErrors", "(Ljava/util/List;)V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HitsResponse {

    @c("errors")
    private List<HitsResponseErrorInfo> errors;

    @c("message")
    private String message;

    @c("status")
    private String status;

    @c("timestamp")
    private String timestamp;

    public HitsResponse(String status, String timestamp, String message, List<HitsResponseErrorInfo> list) {
        Intrinsics.d(status, "status");
        Intrinsics.d(timestamp, "timestamp");
        Intrinsics.d(message, "message");
        this.status = status;
        this.timestamp = timestamp;
        this.message = message;
        this.errors = list;
    }

    public final List<HitsResponseErrorInfo> getErrors() {
        return this.errors;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final void setErrors(List<HitsResponseErrorInfo> list) {
        this.errors = list;
    }

    public final void setMessage(String str) {
        Intrinsics.d(str, "<set-?>");
        this.message = str;
    }

    public final void setStatus(String str) {
        Intrinsics.d(str, "<set-?>");
        this.status = str;
    }

    public final void setTimestamp(String str) {
        Intrinsics.d(str, "<set-?>");
        this.timestamp = str;
    }

    public /* synthetic */ HitsResponse(String str, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : list);
    }
}

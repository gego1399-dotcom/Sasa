package com.deliveryhero.perseus.data.remote.api.model;

import Ne.c;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponseErrorInfo;", "", "title", "", "detail", "source", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponseErrorSource;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponseErrorSource;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getDetail", "setDetail", "getSource", "()Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponseErrorSource;", "setSource", "(Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponseErrorSource;)V", "toString", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HitsResponseErrorInfo {

    @c("detail")
    private String detail;

    @c("source")
    private HitsResponseErrorSource source;

    @c("title")
    private String title;

    public HitsResponseErrorInfo(String title, String detail, HitsResponseErrorSource source) {
        Intrinsics.d(title, "title");
        Intrinsics.d(detail, "detail");
        Intrinsics.d(source, "source");
        this.title = title;
        this.detail = detail;
        this.source = source;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final HitsResponseErrorSource getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDetail(String str) {
        Intrinsics.d(str, "<set-?>");
        this.detail = str;
    }

    public final void setSource(HitsResponseErrorSource hitsResponseErrorSource) {
        Intrinsics.d(hitsResponseErrorSource, "<set-?>");
        this.source = hitsResponseErrorSource;
    }

    public final void setTitle(String str) {
        Intrinsics.d(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return f.i(this.title, this.detail, this.source.getPointer());
    }
}

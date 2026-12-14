package com.deliveryhero.perseus.data.remote.api.model;

import Ne.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponseErrorSource;", "", "pointer", "", "<init>", "(Ljava/lang/String;)V", "getPointer", "()Ljava/lang/String;", "setPointer", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HitsResponseErrorSource {

    @c("pointer")
    private String pointer;

    public HitsResponseErrorSource(String pointer) {
        Intrinsics.d(pointer, "pointer");
        this.pointer = pointer;
    }

    public final String getPointer() {
        return this.pointer;
    }

    public final void setPointer(String str) {
        Intrinsics.d(str, "<set-?>");
        this.pointer = str;
    }
}

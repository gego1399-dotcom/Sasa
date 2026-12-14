package com.deliveryhero.perseus.data.remote.api.model;

import A.B;
import Ne.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;", "", "hits", "", "Lcom/deliveryhero/perseus/data/remote/api/model/HitDetails;", "<init>", "(Ljava/util/List;)V", "getHits", "()Ljava/util/List;", "setHits", "toString", "", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HitsRequest {

    @c("hits")
    private List<HitDetails> hits;

    public HitsRequest(List<HitDetails> hits) {
        Intrinsics.d(hits, "hits");
        this.hits = hits;
    }

    public final List<HitDetails> getHits() {
        return this.hits;
    }

    public final void setHits(List<HitDetails> list) {
        Intrinsics.d(list, "<set-?>");
        this.hits = list;
    }

    public String toString() {
        return B.m("hits: {", CollectionsKt.T(this.hits, "}, {", null, null, null, 62), "}");
    }
}

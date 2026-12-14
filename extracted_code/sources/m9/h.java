package m9;

import B5.A;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final W7.f f51725a;

    /* renamed from: b, reason: collision with root package name */
    public final A f51726b;

    /* renamed from: c, reason: collision with root package name */
    public final W7.g f51727c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f51728d;

    public h(W7.f fVar, A a2, W7.g gVar, Function1 function1) {
        this.f51725a = fVar;
        this.f51726b = a2;
        this.f51727c = gVar;
        this.f51728d = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f51725a, hVar.f51725a) && Intrinsics.areEqual(this.f51726b, hVar.f51726b) && Intrinsics.areEqual(this.f51727c, hVar.f51727c) && Intrinsics.areEqual(this.f51728d, hVar.f51728d);
    }

    public final int hashCode() {
        int hashCode = (this.f51727c.hashCode() + ((this.f51726b.hashCode() + (this.f51725a.hashCode() * 31)) * 31)) * 31;
        Function1 function1 = this.f51728d;
        return hashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public final String toString() {
        return "StoredCardCallbacks(onReady=" + this.f51725a + ", onChange=" + this.f51726b + ", onError=" + this.f51727c + ", onCardBinChanged=" + this.f51728d + ")";
    }
}

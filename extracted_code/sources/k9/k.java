package k9;

import A.B;
import h1.AbstractC3533l;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final h f50605a;

    /* renamed from: b, reason: collision with root package name */
    public final List f50606b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f50607c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f50608d;

    public k(h hVar, List list, Map rejectedBins, boolean z5) {
        Intrinsics.d(rejectedBins, "rejectedBins");
        this.f50605a = hVar;
        this.f50606b = list;
        this.f50607c = rejectedBins;
        this.f50608d = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
    public static k a(k kVar, LinkedHashMap linkedHashMap, int i10) {
        h hVar = h.f50579b;
        if ((i10 & 1) != 0) {
            hVar = kVar.f50605a;
        }
        List list = kVar.f50606b;
        LinkedHashMap rejectedBins = linkedHashMap;
        if ((i10 & 4) != 0) {
            rejectedBins = kVar.f50607c;
        }
        boolean z5 = (i10 & 8) != 0 ? kVar.f50608d : true;
        kVar.getClass();
        Intrinsics.d(rejectedBins, "rejectedBins");
        return new k(hVar, list, rejectedBins, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f50605a == kVar.f50605a && Intrinsics.areEqual(this.f50606b, kVar.f50606b) && Intrinsics.areEqual(this.f50607c, kVar.f50607c) && this.f50608d == kVar.f50608d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f50608d) + AbstractC3533l.j(B.g(this.f50605a.hashCode() * 31, 31, this.f50606b), 31, this.f50607c);
    }

    public final String toString() {
        return "StoredCardViewState(phase=" + this.f50605a + ", instruments=" + this.f50606b + ", rejectedBins=" + this.f50607c + ", savedCardsHidden=" + this.f50608d + ")";
    }
}

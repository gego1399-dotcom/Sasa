package m9;

import A.B;
import h1.AbstractC3533l;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: m9.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4219e {

    /* renamed from: a, reason: collision with root package name */
    public final String f51715a;

    /* renamed from: b, reason: collision with root package name */
    public final List f51716b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f51717c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f51718d;

    /* renamed from: e, reason: collision with root package name */
    public final W7.h f51719e;

    public C4219e(String str, List list, Map rejectedBins, Function1 gate, W7.h hVar) {
        Intrinsics.d(rejectedBins, "rejectedBins");
        Intrinsics.d(gate, "gate");
        this.f51715a = str;
        this.f51716b = list;
        this.f51717c = rejectedBins;
        this.f51718d = gate;
        this.f51719e = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4219e)) {
            return false;
        }
        C4219e c4219e = (C4219e) obj;
        return Intrinsics.areEqual(this.f51715a, c4219e.f51715a) && Intrinsics.areEqual(this.f51716b, c4219e.f51716b) && Intrinsics.areEqual(this.f51717c, c4219e.f51717c) && Intrinsics.areEqual(this.f51718d, c4219e.f51718d) && Intrinsics.areEqual(this.f51719e, c4219e.f51719e);
    }

    public final int hashCode() {
        return this.f51719e.hashCode() + ((this.f51718d.hashCode() + AbstractC3533l.j(B.g(this.f51715a.hashCode() * 31, 31, this.f51716b), 31, this.f51717c)) * 31);
    }

    public final String toString() {
        return "Request(startReference=" + this.f51715a + ", instruments=" + this.f51716b + ", rejectedBins=" + this.f51717c + ", gate=" + this.f51718d + ", nextPayable=" + this.f51719e + ")";
    }
}

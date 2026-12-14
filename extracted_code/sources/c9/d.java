package c9;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Ol.d f23617a;

    /* renamed from: b, reason: collision with root package name */
    public final k f23618b;

    /* renamed from: c, reason: collision with root package name */
    public final l f23619c;

    /* renamed from: d, reason: collision with root package name */
    public final int f23620d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f23621e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f23622f;

    public d(Ol.d dVar, k kVar, l lVar, int i10, Integer num, Integer num2) {
        this.f23617a = dVar;
        this.f23618b = kVar;
        this.f23619c = lVar;
        this.f23620d = i10;
        this.f23621e = num;
        this.f23622f = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f23617a, dVar.f23617a) && this.f23618b == dVar.f23618b && this.f23619c == dVar.f23619c && this.f23620d == dVar.f23620d && Intrinsics.areEqual(this.f23621e, dVar.f23621e) && Intrinsics.areEqual(this.f23622f, dVar.f23622f);
    }

    public final int hashCode() {
        int e10 = B.e(this.f23620d, (this.f23619c.hashCode() + ((this.f23618b.hashCode() + (this.f23617a.hashCode() * 31)) * 31)) * 31, 31);
        Integer num = this.f23621e;
        int hashCode = (e10 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f23622f;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Font(fontFamily=" + this.f23617a + ", fontStyle=" + this.f23618b + ", fontWeight=" + this.f23619c + ", fontSize=" + this.f23620d + ", lineHeight=" + this.f23621e + ", letterSpacing=" + this.f23622f + ")";
    }

    public /* synthetic */ d(l lVar, int i10) {
        this(i.f23633b, k.f23635a, lVar, i10, null, null);
    }
}

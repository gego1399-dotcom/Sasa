package Oi;

import A.B;
import Rh.C;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import sl.g;
import wl.AbstractC5155i0;

@g
/* loaded from: classes4.dex */
public final class d implements Comparable<d> {
    public static final c Companion = new c();

    /* renamed from: j, reason: collision with root package name */
    public static final Lazy[] f11454j;

    /* renamed from: a, reason: collision with root package name */
    public final int f11455a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11456b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11457c;

    /* renamed from: d, reason: collision with root package name */
    public final f f11458d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11459e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11460f;

    /* renamed from: g, reason: collision with root package name */
    public final e f11461g;

    /* renamed from: h, reason: collision with root package name */
    public final int f11462h;

    /* renamed from: i, reason: collision with root package name */
    public final long f11463i;

    static {
        j jVar = j.f50883a;
        f11454j = new Lazy[]{null, null, null, LazyKt.a(jVar, new N5.a(7)), null, null, LazyKt.a(jVar, new N5.a(8)), null, null};
        a.a(0L);
    }

    public /* synthetic */ d(int i10, int i11, int i12, int i13, f fVar, int i14, int i15, e eVar, int i16, long j10) {
        if (511 != (i10 & 511)) {
            AbstractC5155i0.j(i10, 511, b.f11453a.getDescriptor());
            throw null;
        }
        this.f11455a = i11;
        this.f11456b = i12;
        this.f11457c = i13;
        this.f11458d = fVar;
        this.f11459e = i14;
        this.f11460f = i15;
        this.f11461g = eVar;
        this.f11462h = i16;
        this.f11463i = j10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(d dVar) {
        d other = dVar;
        Intrinsics.d(other, "other");
        return Intrinsics.f(this.f11463i, other.f11463i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f11455a == dVar.f11455a && this.f11456b == dVar.f11456b && this.f11457c == dVar.f11457c && this.f11458d == dVar.f11458d && this.f11459e == dVar.f11459e && this.f11460f == dVar.f11460f && this.f11461g == dVar.f11461g && this.f11462h == dVar.f11462h && this.f11463i == dVar.f11463i;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11463i) + B.e(this.f11462h, (this.f11461g.hashCode() + B.e(this.f11460f, B.e(this.f11459e, (this.f11458d.hashCode() + B.e(this.f11457c, B.e(this.f11456b, Integer.hashCode(this.f11455a) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GMTDate(seconds=");
        sb2.append(this.f11455a);
        sb2.append(", minutes=");
        sb2.append(this.f11456b);
        sb2.append(", hours=");
        sb2.append(this.f11457c);
        sb2.append(", dayOfWeek=");
        sb2.append(this.f11458d);
        sb2.append(", dayOfMonth=");
        sb2.append(this.f11459e);
        sb2.append(", dayOfYear=");
        sb2.append(this.f11460f);
        sb2.append(", month=");
        sb2.append(this.f11461g);
        sb2.append(", year=");
        sb2.append(this.f11462h);
        sb2.append(", timestamp=");
        return C.r(sb2, this.f11463i, ')');
    }

    public d(int i10, int i11, int i12, f dayOfWeek, int i13, int i14, e month, int i15, long j10) {
        Intrinsics.d(dayOfWeek, "dayOfWeek");
        Intrinsics.d(month, "month");
        this.f11455a = i10;
        this.f11456b = i11;
        this.f11457c = i12;
        this.f11458d = dayOfWeek;
        this.f11459e = i13;
        this.f11460f = i14;
        this.f11461g = month;
        this.f11462h = i15;
        this.f11463i = j10;
    }
}

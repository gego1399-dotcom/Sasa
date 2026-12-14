package d1;

import A.AbstractC0032a;
import A0.C0076u;
import A0.P;
import androidx.recyclerview.widget.LinearLayoutManager;
import h1.AbstractC3530i;
import kotlin.jvm.internal.Intrinsics;
import o1.C4464a;
import o1.C4466c;
import o1.C4467d;
import o1.C4468e;
import o1.C4472i;
import o1.C4474k;
import o1.C4475l;

/* loaded from: classes3.dex */
public final class M {

    /* renamed from: d, reason: collision with root package name */
    public static final M f41648d = new M(0, 0, null, null, null, 0, 0, 0, 0, 16777215);

    /* renamed from: a, reason: collision with root package name */
    public final E f41649a;

    /* renamed from: b, reason: collision with root package name */
    public final s f41650b;

    /* renamed from: c, reason: collision with root package name */
    public final w f41651c;

    public M(E e10, s sVar, w wVar) {
        this.f41649a = e10;
        this.f41650b = sVar;
        this.f41651c = wVar;
    }

    public static M a(M m, long j10, long j11, h1.s sVar, AbstractC3530i abstractC3530i, long j12, int i10, long j13, w wVar, C4472i c4472i, int i11) {
        long a2 = (i11 & 1) != 0 ? m.f41649a.f41604a.a() : j10;
        long j14 = (i11 & 2) != 0 ? m.f41649a.f41605b : j11;
        h1.s sVar2 = (i11 & 4) != 0 ? m.f41649a.f41606c : sVar;
        E e10 = m.f41649a;
        h1.o oVar = e10.f41607d;
        h1.p pVar = e10.f41608e;
        AbstractC3530i abstractC3530i2 = (i11 & 32) != 0 ? e10.f41609f : abstractC3530i;
        String str = e10.f41610g;
        long j15 = (i11 & 128) != 0 ? e10.f41611h : j12;
        C4464a c4464a = e10.f41612i;
        o1.p pVar2 = e10.f41613j;
        k1.b bVar = e10.f41614k;
        long j16 = e10.f41615l;
        C4475l c4475l = (i11 & 4096) != 0 ? e10.m : C4475l.f53340c;
        P p10 = e10.n;
        C0.e eVar = e10.f41617p;
        int i12 = (i11 & 32768) != 0 ? m.f41650b.f41709a : i10;
        s sVar3 = m.f41650b;
        int i13 = sVar3.f41710b;
        long j17 = (i11 & 131072) != 0 ? sVar3.f41711c : j13;
        o1.q qVar = sVar3.f41712d;
        w wVar2 = (i11 & 524288) != 0 ? m.f41651c : wVar;
        return new M(new E(C0076u.c(a2, e10.f41604a.a()) ? e10.f41604a : a2 != 16 ? new C4466c(a2) : o1.n.f53344a, j14, sVar2, oVar, pVar, abstractC3530i2, str, j15, c4464a, pVar2, bVar, j16, c4475l, p10, wVar2 != null ? wVar2.f41723a : null, eVar), new s(i12, i13, j17, qVar, wVar2 != null ? wVar2.f41724b : null, (i11 & 1048576) != 0 ? sVar3.f41714f : c4472i, sVar3.f41715g, sVar3.f41716h, sVar3.f41717i), wVar2);
    }

    public static M e(M m, long j10, long j11, h1.s sVar, h1.o oVar, AbstractC3530i abstractC3530i, long j12, C4475l c4475l, int i10, long j13, int i11) {
        long j14 = (i11 & 1) != 0 ? C0076u.f326h : j10;
        long j15 = (i11 & 2) != 0 ? q1.v.f54264c : j11;
        h1.s sVar2 = (i11 & 4) != 0 ? null : sVar;
        h1.o oVar2 = (i11 & 8) != 0 ? null : oVar;
        AbstractC3530i abstractC3530i2 = (i11 & 32) != 0 ? null : abstractC3530i;
        long j16 = (i11 & 128) != 0 ? q1.v.f54264c : j12;
        long j17 = C0076u.f326h;
        C4475l c4475l2 = (i11 & 4096) != 0 ? null : c4475l;
        int i12 = (32768 & i11) != 0 ? LinearLayoutManager.INVALID_OFFSET : i10;
        long j18 = (i11 & 131072) != 0 ? q1.v.f54264c : j13;
        E a2 = F.a(m.f41649a, j14, null, Float.NaN, j15, sVar2, oVar2, null, abstractC3530i2, null, j16, null, null, null, j17, c4475l2, null, null, null);
        s a10 = t.a(m.f41650b, i12, LinearLayoutManager.INVALID_OFFSET, j18, null, null, null, 0, LinearLayoutManager.INVALID_OFFSET, null);
        return (m.f41649a == a2 && m.f41650b == a10) ? m : new M(a2, a10);
    }

    public final long b() {
        return this.f41649a.f41604a.a();
    }

    public final boolean c(M m) {
        if (this != m) {
            return Intrinsics.areEqual(this.f41650b, m.f41650b) && this.f41649a.a(m.f41649a);
        }
        return true;
    }

    public final M d(M m) {
        return (m == null || Intrinsics.areEqual(m, f41648d)) ? this : new M(this.f41649a.c(m.f41649a), this.f41650b.a(m.f41650b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m = (M) obj;
        return Intrinsics.areEqual(this.f41649a, m.f41649a) && Intrinsics.areEqual(this.f41650b, m.f41650b) && Intrinsics.areEqual(this.f41651c, m.f41651c);
    }

    public final int hashCode() {
        int hashCode = (this.f41650b.hashCode() + (this.f41649a.hashCode() * 31)) * 31;
        w wVar = this.f41651c;
        return hashCode + (wVar != null ? wVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextStyle(color=");
        sb2.append((Object) C0076u.i(b()));
        sb2.append(", brush=");
        E e10 = this.f41649a;
        sb2.append(e10.f41604a.b());
        sb2.append(", alpha=");
        sb2.append(e10.f41604a.getAlpha());
        sb2.append(", fontSize=");
        sb2.append((Object) q1.v.d(e10.f41605b));
        sb2.append(", fontWeight=");
        sb2.append(e10.f41606c);
        sb2.append(", fontStyle=");
        sb2.append(e10.f41607d);
        sb2.append(", fontSynthesis=");
        sb2.append(e10.f41608e);
        sb2.append(", fontFamily=");
        sb2.append(e10.f41609f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(e10.f41610g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) q1.v.d(e10.f41611h));
        sb2.append(", baselineShift=");
        sb2.append(e10.f41612i);
        sb2.append(", textGeometricTransform=");
        sb2.append(e10.f41613j);
        sb2.append(", localeList=");
        sb2.append(e10.f41614k);
        sb2.append(", background=");
        AbstractC0032a.l(e10.f41615l, ", textDecoration=", sb2);
        sb2.append(e10.m);
        sb2.append(", shadow=");
        sb2.append(e10.n);
        sb2.append(", drawStyle=");
        sb2.append(e10.f41617p);
        sb2.append(", textAlign=");
        s sVar = this.f41650b;
        sb2.append((Object) C4474k.a(sVar.f41709a));
        sb2.append(", textDirection=");
        sb2.append((Object) o1.m.a(sVar.f41710b));
        sb2.append(", lineHeight=");
        sb2.append((Object) q1.v.d(sVar.f41711c));
        sb2.append(", textIndent=");
        sb2.append(sVar.f41712d);
        sb2.append(", platformStyle=");
        sb2.append(this.f41651c);
        sb2.append(", lineHeightStyle=");
        sb2.append(sVar.f41714f);
        sb2.append(", lineBreak=");
        sb2.append((Object) C4468e.a(sVar.f41715g));
        sb2.append(", hyphens=");
        sb2.append((Object) C4467d.a(sVar.f41716h));
        sb2.append(", textMotion=");
        sb2.append(sVar.f41717i);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public M(d1.E r4, d1.s r5) {
        /*
            r3 = this;
            d1.v r0 = r4.f41616o
            d1.u r1 = r5.f41713e
            if (r0 != 0) goto La
            if (r1 != 0) goto La
            r0 = 0
            goto L10
        La:
            d1.w r2 = new d1.w
            r2.<init>(r0, r1)
            r0 = r2
        L10:
            r3.<init>(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.M.<init>(d1.E, d1.s):void");
    }

    public M(long j10, long j11, h1.s sVar, h1.o oVar, AbstractC3530i abstractC3530i, long j12, int i10, long j13, int i11, int i12) {
        this(new E((i12 & 1) != 0 ? C0076u.f326h : j10, (i12 & 2) != 0 ? q1.v.f54264c : j11, (i12 & 4) != 0 ? null : sVar, (i12 & 8) != 0 ? null : oVar, (h1.p) null, (i12 & 32) != 0 ? null : abstractC3530i, (String) null, (i12 & 128) != 0 ? q1.v.f54264c : j12, (C4464a) null, (o1.p) null, (k1.b) null, C0076u.f326h, (C4475l) null, (P) null, (v) null), new s((32768 & i12) != 0 ? LinearLayoutManager.INVALID_OFFSET : i10, LinearLayoutManager.INVALID_OFFSET, (131072 & i12) != 0 ? q1.v.f54264c : j13, null, null, null, (i12 & 2097152) != 0 ? 0 : i11, LinearLayoutManager.INVALID_OFFSET, null), null);
    }
}

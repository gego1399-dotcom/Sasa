package d1;

import A.AbstractC0032a;
import A0.AbstractC0073q;
import A0.C0076u;
import A0.P;
import h1.AbstractC3530i;
import kotlin.jvm.internal.Intrinsics;
import o1.C4464a;
import o1.C4466c;
import o1.C4475l;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes3.dex */
public final class E implements InterfaceC2831b {

    /* renamed from: a, reason: collision with root package name */
    public final o1.o f41604a;

    /* renamed from: b, reason: collision with root package name */
    public final long f41605b;

    /* renamed from: c, reason: collision with root package name */
    public final h1.s f41606c;

    /* renamed from: d, reason: collision with root package name */
    public final h1.o f41607d;

    /* renamed from: e, reason: collision with root package name */
    public final h1.p f41608e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC3530i f41609f;

    /* renamed from: g, reason: collision with root package name */
    public final String f41610g;

    /* renamed from: h, reason: collision with root package name */
    public final long f41611h;

    /* renamed from: i, reason: collision with root package name */
    public final C4464a f41612i;

    /* renamed from: j, reason: collision with root package name */
    public final o1.p f41613j;

    /* renamed from: k, reason: collision with root package name */
    public final k1.b f41614k;

    /* renamed from: l, reason: collision with root package name */
    public final long f41615l;
    public final C4475l m;
    public final P n;

    /* renamed from: o, reason: collision with root package name */
    public final v f41616o;

    /* renamed from: p, reason: collision with root package name */
    public final C0.e f41617p;

    public E(long j10, long j11, h1.s sVar, h1.o oVar, h1.p pVar, AbstractC3530i abstractC3530i, String str, long j12, C4464a c4464a, o1.p pVar2, k1.b bVar, long j13, C4475l c4475l, P p10, v vVar) {
        this(j10 != 16 ? new C4466c(j10) : o1.n.f53344a, j11, sVar, oVar, pVar, abstractC3530i, str, j12, c4464a, pVar2, bVar, j13, c4475l, p10, vVar, null);
    }

    public final boolean a(E e10) {
        if (this == e10) {
            return true;
        }
        return q1.v.a(this.f41605b, e10.f41605b) && Intrinsics.areEqual(this.f41606c, e10.f41606c) && Intrinsics.areEqual(this.f41607d, e10.f41607d) && Intrinsics.areEqual(this.f41608e, e10.f41608e) && Intrinsics.areEqual(this.f41609f, e10.f41609f) && Intrinsics.areEqual(this.f41610g, e10.f41610g) && q1.v.a(this.f41611h, e10.f41611h) && Intrinsics.areEqual(this.f41612i, e10.f41612i) && Intrinsics.areEqual(this.f41613j, e10.f41613j) && Intrinsics.areEqual(this.f41614k, e10.f41614k) && C0076u.c(this.f41615l, e10.f41615l) && Intrinsics.areEqual(this.f41616o, e10.f41616o);
    }

    public final boolean b(E e10) {
        return Intrinsics.areEqual(this.f41604a, e10.f41604a) && Intrinsics.areEqual(this.m, e10.m) && Intrinsics.areEqual(this.n, e10.n) && Intrinsics.areEqual(this.f41617p, e10.f41617p);
    }

    public final E c(E e10) {
        if (e10 == null) {
            return this;
        }
        o1.o oVar = e10.f41604a;
        return F.a(this, oVar.a(), oVar.b(), oVar.getAlpha(), e10.f41605b, e10.f41606c, e10.f41607d, e10.f41608e, e10.f41609f, e10.f41610g, e10.f41611h, e10.f41612i, e10.f41613j, e10.f41614k, e10.f41615l, e10.m, e10.n, e10.f41616o, e10.f41617p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return a(e10) && b(e10);
    }

    public final int hashCode() {
        o1.o oVar = this.f41604a;
        long a2 = oVar.a();
        int i10 = C0076u.f327i;
        int hashCode = Long.hashCode(a2) * 31;
        AbstractC0073q b7 = oVar.b();
        int hashCode2 = (Float.hashCode(oVar.getAlpha()) + ((hashCode + (b7 != null ? b7.hashCode() : 0)) * 31)) * 31;
        q1.x[] xVarArr = q1.v.f54263b;
        int f6 = A.B.f(hashCode2, 31, this.f41605b);
        h1.s sVar = this.f41606c;
        int i11 = (f6 + (sVar != null ? sVar.f46071a : 0)) * 31;
        h1.o oVar2 = this.f41607d;
        int hashCode3 = (i11 + (oVar2 != null ? Integer.hashCode(oVar2.f46059a) : 0)) * 31;
        h1.p pVar = this.f41608e;
        int hashCode4 = (hashCode3 + (pVar != null ? Integer.hashCode(pVar.f46060a) : 0)) * 31;
        AbstractC3530i abstractC3530i = this.f41609f;
        int hashCode5 = (hashCode4 + (abstractC3530i != null ? abstractC3530i.hashCode() : 0)) * 31;
        String str = this.f41610g;
        int f10 = A.B.f((hashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f41611h);
        C4464a c4464a = this.f41612i;
        int hashCode6 = (f10 + (c4464a != null ? Float.hashCode(c4464a.f53319a) : 0)) * 31;
        o1.p pVar2 = this.f41613j;
        int hashCode7 = (hashCode6 + (pVar2 != null ? pVar2.hashCode() : 0)) * 31;
        k1.b bVar = this.f41614k;
        int f11 = A.B.f((hashCode7 + (bVar != null ? bVar.f50308a.hashCode() : 0)) * 31, 31, this.f41615l);
        C4475l c4475l = this.m;
        int i12 = (f11 + (c4475l != null ? c4475l.f53342a : 0)) * 31;
        P p10 = this.n;
        int hashCode8 = (i12 + (p10 != null ? p10.hashCode() : 0)) * 31;
        v vVar = this.f41616o;
        int hashCode9 = (hashCode8 + (vVar != null ? vVar.hashCode() : 0)) * 31;
        C0.e eVar = this.f41617p;
        return hashCode9 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanStyle(color=");
        o1.o oVar = this.f41604a;
        sb2.append((Object) C0076u.i(oVar.a()));
        sb2.append(", brush=");
        sb2.append(oVar.b());
        sb2.append(", alpha=");
        sb2.append(oVar.getAlpha());
        sb2.append(", fontSize=");
        sb2.append((Object) q1.v.d(this.f41605b));
        sb2.append(", fontWeight=");
        sb2.append(this.f41606c);
        sb2.append(", fontStyle=");
        sb2.append(this.f41607d);
        sb2.append(", fontSynthesis=");
        sb2.append(this.f41608e);
        sb2.append(", fontFamily=");
        sb2.append(this.f41609f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(this.f41610g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) q1.v.d(this.f41611h));
        sb2.append(", baselineShift=");
        sb2.append(this.f41612i);
        sb2.append(", textGeometricTransform=");
        sb2.append(this.f41613j);
        sb2.append(", localeList=");
        sb2.append(this.f41614k);
        sb2.append(", background=");
        AbstractC0032a.l(this.f41615l, ", textDecoration=", sb2);
        sb2.append(this.m);
        sb2.append(", shadow=");
        sb2.append(this.n);
        sb2.append(", platformStyle=");
        sb2.append(this.f41616o);
        sb2.append(", drawStyle=");
        sb2.append(this.f41617p);
        sb2.append(')');
        return sb2.toString();
    }

    public E(o1.o oVar, long j10, h1.s sVar, h1.o oVar2, h1.p pVar, AbstractC3530i abstractC3530i, String str, long j11, C4464a c4464a, o1.p pVar2, k1.b bVar, long j12, C4475l c4475l, P p10, v vVar, C0.e eVar) {
        this.f41604a = oVar;
        this.f41605b = j10;
        this.f41606c = sVar;
        this.f41607d = oVar2;
        this.f41608e = pVar;
        this.f41609f = abstractC3530i;
        this.f41610g = str;
        this.f41611h = j11;
        this.f41612i = c4464a;
        this.f41613j = pVar2;
        this.f41614k = bVar;
        this.f41615l = j12;
        this.m = c4475l;
        this.n = p10;
        this.f41616o = vVar;
        this.f41617p = eVar;
    }

    public E(long j10, long j11, h1.s sVar, h1.o oVar, h1.p pVar, AbstractC3530i abstractC3530i, String str, long j12, C4464a c4464a, o1.p pVar2, k1.b bVar, long j13, C4475l c4475l, P p10, int i10) {
        this((i10 & 1) != 0 ? C0076u.f326h : j10, (i10 & 2) != 0 ? q1.v.f54264c : j11, (i10 & 4) != 0 ? null : sVar, (i10 & 8) != 0 ? null : oVar, (i10 & 16) != 0 ? null : pVar, (i10 & 32) != 0 ? null : abstractC3530i, (i10 & 64) != 0 ? null : str, (i10 & 128) != 0 ? q1.v.f54264c : j12, (i10 & 256) != 0 ? null : c4464a, (i10 & 512) != 0 ? null : pVar2, (i10 & 1024) != 0 ? null : bVar, (i10 & 2048) != 0 ? C0076u.f326h : j13, (i10 & 4096) != 0 ? null : c4475l, (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? null : p10, (v) null);
    }
}

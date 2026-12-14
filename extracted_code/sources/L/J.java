package L;

import D4.AbstractC0257e;
import F.Z;
import Q0.l0;
import android.os.Trace;
import bl.C1543a;
import h1.AbstractC3533l;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class J implements x, K, y {

    /* renamed from: a, reason: collision with root package name */
    public final int f9425a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f9426b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f9427c;

    /* renamed from: d, reason: collision with root package name */
    public C4631c f9428d;

    /* renamed from: e, reason: collision with root package name */
    public l0 f9429e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9430f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9431g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f9432h;

    /* renamed from: i, reason: collision with root package name */
    public Object f9433i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9434j;

    /* renamed from: k, reason: collision with root package name */
    public I f9435k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f9436l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public long f9437o = bl.j.a();

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ A6.c f9438p;

    public J(A6.c cVar, int i10, com.google.android.gms.auth.api.signin.internal.i iVar, Z z5) {
        this.f9438p = cVar;
        this.f9425a = i10;
        this.f9426b = iVar;
        this.f9427c = z5;
    }

    @Override // L.x
    public final void a() {
        this.f9436l = true;
    }

    public final void b() {
        l0 l0Var = this.f9429e;
        if (l0Var != null) {
            l0Var.dispose();
        }
        this.f9429e = null;
        this.f9435k = null;
    }

    public final boolean c(C0558a c0558a) {
        boolean d7;
        if (!this.f9438p.f654a) {
            return false;
        }
        if (this.f9436l) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                d7 = d(c0558a);
            } finally {
                Trace.endSection();
            }
        } else {
            d7 = d(c0558a);
        }
        AbstractC0257e.p(-1L, "compose:lazy:prefetch:execute:item");
        return d7;
    }

    @Override // L.x
    public final void cancel() {
        if (this.f9431g) {
            return;
        }
        this.f9431g = true;
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0156, code lost:
    
        if (e() == false) goto L54;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x029f A[Catch: all -> 0x025f, LOOP:2: B:93:0x026d->B:104:0x029f, LOOP_END, TRY_ENTER, TryCatch #4 {all -> 0x025f, blocks: (B:81:0x01ce, B:83:0x01d6, B:85:0x01dc, B:88:0x01e8, B:90:0x01f4, B:91:0x025c, B:92:0x0266, B:93:0x026d, B:95:0x0275, B:97:0x027f, B:99:0x0283, B:101:0x028a, B:102:0x028f, B:104:0x029f, B:111:0x02a5, B:112:0x0200, B:114:0x020f, B:116:0x021a, B:121:0x0228, B:125:0x0247, B:126:0x0236, B:129:0x024e, B:136:0x02ba), top: B:80:0x01ce }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x029b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(L.C0558a r26) {
        /*
            Method dump skipped, instructions count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L.J.d(L.a):boolean");
    }

    public final boolean e() {
        return this.f9432h;
    }

    public final void f(long j10) {
        if (this.f9431g) {
            H.b.a("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if (this.f9430f) {
            H.b.a("Request was already measured!");
        }
        this.f9430f = true;
        l0 l0Var = this.f9429e;
        if (l0Var == null) {
            H.b.b("performComposition() must be called before performMeasure()");
            throw new KotlinNothingValueException();
        }
        int b7 = l0Var.b();
        for (int i10 = 0; i10 < b7; i10++) {
            l0Var.c(i10, j10);
        }
    }

    public final I g() {
        l0 l0Var = this.f9429e;
        if (l0Var == null) {
            H.b.b("Should precompose before resolving nested prefetch states");
            throw new KotlinNothingValueException();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        l0Var.a(new B9.e(18, objectRef));
        List list = (List) objectRef.f50892a;
        if (list != null) {
            return new I(this, list);
        }
        return null;
    }

    public final boolean h(long j10, long j11) {
        if (this.f9436l) {
            j11 = 0;
        }
        return j10 > j11;
    }

    public final void i() {
        long d7;
        long a2 = bl.j.a();
        long j10 = this.f9437o;
        bl.c unit = bl.c.f23219b;
        Intrinsics.d(unit, "unit");
        long j11 = Long.MAX_VALUE;
        if (((j10 - 1) | 1) != Long.MAX_VALUE) {
            d7 = (1 | (a2 - 1)) == Long.MAX_VALUE ? bl.f.d(a2) : bl.f.i(a2, j10, unit);
        } else if (a2 == j10) {
            io.sentry.util.g gVar = C1543a.f23213b;
            d7 = 0;
        } else {
            d7 = C1543a.i(bl.f.d(j10));
        }
        long j12 = d7 >> 1;
        io.sentry.util.g gVar2 = C1543a.f23213b;
        if ((((int) d7) & 1) == 0) {
            j11 = j12;
        } else if (j12 <= 9223372036854L) {
            j11 = j12 < -9223372036854L ? Long.MIN_VALUE : j12 * 1000000;
        }
        this.n = j11;
        long j13 = this.m - j11;
        this.m = j13;
        this.f9437o = a2;
        AbstractC0257e.p(j13, "compose:lazy:prefetch:available_time_nanos");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HandleAndRequestImpl { index = ");
        sb2.append(this.f9425a);
        sb2.append(", constraints = ");
        sb2.append(this.f9428d);
        sb2.append(", isComposed = ");
        sb2.append(e());
        sb2.append(", isMeasured = ");
        sb2.append(this.f9430f);
        sb2.append(", isCanceled = ");
        return AbstractC3533l.l(sb2, this.f9431g, " }");
    }
}

package l1;

import A0.AbstractC0073q;
import A0.C0065i;
import A0.C0076u;
import A0.M;
import A0.P;
import android.graphics.Paint;
import android.text.TextPaint;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.F;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import o1.C4475l;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class e extends TextPaint {

    /* renamed from: a, reason: collision with root package name */
    public C0065i f51200a;

    /* renamed from: b, reason: collision with root package name */
    public C4475l f51201b;

    /* renamed from: c, reason: collision with root package name */
    public int f51202c;

    /* renamed from: d, reason: collision with root package name */
    public P f51203d;

    /* renamed from: e, reason: collision with root package name */
    public C0076u f51204e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC0073q f51205f;

    /* renamed from: g, reason: collision with root package name */
    public F f51206g;

    /* renamed from: h, reason: collision with root package name */
    public C5367e f51207h;

    /* renamed from: i, reason: collision with root package name */
    public C0.e f51208i;

    public final C0065i a() {
        C0065i c0065i = this.f51200a;
        if (c0065i != null) {
            return c0065i;
        }
        C0065i c0065i2 = new C0065i(this);
        this.f51200a = c0065i2;
        return c0065i2;
    }

    public final void b(int i10) {
        if (i10 == this.f51202c) {
            return;
        }
        a().h(i10);
        this.f51202c = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if ((r1 == null ? false : z0.C5367e.a(r1.f58672a, r7)) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(A0.AbstractC0073q r6, long r7, float r9) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto Ld
            r5.f51206g = r0
            r5.f51205f = r0
            r5.f51207h = r0
            r5.setShader(r0)
            return
        Ld:
            boolean r1 = r6 instanceof A0.T
            if (r1 == 0) goto L1d
            A0.T r6 = (A0.T) r6
            long r6 = r6.f279a
            long r6 = Hf.c.O(r9, r6)
            r5.d(r6)
            return
        L1d:
            boolean r1 = r6 instanceof A0.O
            if (r1 == 0) goto L72
            A0.q r1 = r5.f51205f
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            r2 = 0
            if (r1 == 0) goto L38
            z0.e r1 = r5.f51207h
            if (r1 != 0) goto L30
            r1 = r2
            goto L36
        L30:
            long r3 = r1.f58672a
            boolean r1 = z0.C5367e.a(r3, r7)
        L36:
            if (r1 != 0) goto L59
        L38:
            r3 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 == 0) goto L42
            r2 = 1
        L42:
            if (r2 == 0) goto L59
            r5.f51205f = r6
            z0.e r1 = new z0.e
            r1.<init>(r7)
            r5.f51207h = r1
            B5.s r1 = new B5.s
            r2 = 5
            r1.<init>(r6, r7, r2)
            h0.F r6 = androidx.compose.runtime.d.e(r1)
            r5.f51206g = r6
        L59:
            A0.i r6 = r5.a()
            h0.F r7 = r5.f51206g
            if (r7 == 0) goto L68
            java.lang.Object r7 = r7.getValue()
            android.graphics.Shader r7 = (android.graphics.Shader) r7
            goto L69
        L68:
            r7 = r0
        L69:
            r6.l(r7)
            r5.f51204e = r0
            l1.j.b(r5, r9)
            return
        L72:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.e.c(A0.q, long, float):void");
    }

    public final void d(long j10) {
        C0076u c0076u = this.f51204e;
        if (c0076u == null ? false : C0076u.c(c0076u.f328a, j10)) {
            return;
        }
        if (j10 != 16) {
            this.f51204e = new C0076u(j10);
            setColor(M.y(j10));
            this.f51206g = null;
            this.f51205f = null;
            this.f51207h = null;
            setShader(null);
        }
    }

    public final void e(C0.e eVar) {
        if (eVar == null || Intrinsics.areEqual(this.f51208i, eVar)) {
            return;
        }
        this.f51208i = eVar;
        if (Intrinsics.areEqual(eVar, C0.g.f2206a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(eVar instanceof C0.h)) {
            throw new NoWhenBranchMatchedException();
        }
        a().p(1);
        C0.h hVar = (C0.h) eVar;
        a().o(hVar.f2207a);
        C0065i a2 = a();
        ((Paint) a2.f304b).setStrokeMiter(hVar.f2208b);
        a().n(hVar.f2210d);
        a().m(hVar.f2209c);
        ((Paint) a().f304b).setPathEffect(null);
    }

    public final void f(P p10) {
        if (p10 == null || Intrinsics.areEqual(this.f51203d, p10)) {
            return;
        }
        this.f51203d = p10;
        if (Intrinsics.areEqual(p10, P.f264d)) {
            clearShadowLayer();
            return;
        }
        P p11 = this.f51203d;
        float f6 = p11.f267c;
        if (f6 == BitmapDescriptorFactory.HUE_RED) {
            f6 = Float.MIN_VALUE;
        }
        setShadowLayer(f6, Float.intBitsToFloat((int) (p11.f266b >> 32)), Float.intBitsToFloat((int) (this.f51203d.f266b & 4294967295L)), M.y(this.f51203d.f265a));
    }

    public final void g(C4475l c4475l) {
        if (c4475l == null || Intrinsics.areEqual(this.f51201b, c4475l)) {
            return;
        }
        this.f51201b = c4475l;
        int i10 = c4475l.f53342a;
        setUnderlineText((i10 | 1) == i10);
        int i11 = this.f51201b.f53342a;
        setStrikeThruText((i11 | 2) == i11);
    }
}

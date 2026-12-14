package E3;

import android.os.Bundle;
import g3.C3352a;
import nc.AbstractC4427z;
import nc.C4390i0;
import nc.E0;
import nc.K1;
import nc.O0;
import nc.S;
import nc.Y0;
import nc.Z;
import nc.q1;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public long f3792a;

    /* renamed from: b, reason: collision with root package name */
    public long f3793b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3794c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3795d;

    public d(long j10, int i10) {
        P4.y.x(((C3352a) this.f3794c) == null);
        this.f3792a = j10;
        this.f3793b = j10 + i10;
    }

    public boolean a(long j10, boolean z5, boolean z6) {
        q1 q1Var = (q1) this.f3795d;
        q1Var.B();
        q1Var.C();
        C4390i0 c4390i0 = (C4390i0) q1Var.f50144b;
        boolean f6 = c4390i0.f();
        S s6 = c4390i0.f52673g;
        if (f6) {
            Z z10 = c4390i0.f52672f;
            C4390i0.k(z10);
            z10.f52547q.h(c4390i0.f52678l.currentTimeMillis());
        }
        long j11 = j10 - this.f3792a;
        if (!z5 && j11 < 1000) {
            C4390i0.m(s6);
            s6.f52434o.c(Long.valueOf(j11), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z6) {
            j11 = j10 - this.f3793b;
            this.f3793b = j10;
        }
        C4390i0.m(s6);
        s6.f52434o.c(Long.valueOf(j11), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j11);
        boolean z11 = !c4390i0.f52671e.Q();
        Y0 y02 = c4390i0.m;
        C4390i0.l(y02);
        K1.w0(y02.F(z11), bundle, true);
        if (!z6) {
            O0 o02 = c4390i0.n;
            C4390i0.l(o02);
            o02.I("auto", "_e", bundle);
        }
        this.f3792a = j10;
        E0 e02 = (E0) this.f3794c;
        e02.c();
        e02.b(((Long) AbstractC4427z.f52981p0.a(null)).longValue());
        return true;
    }

    public d(String str, byte[] bArr, long j10, long j11) {
        this.f3794c = str;
        this.f3795d = bArr;
        this.f3792a = j10;
        this.f3793b = j11;
    }
}

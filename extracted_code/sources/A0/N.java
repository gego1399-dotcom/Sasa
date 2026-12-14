package A0;

import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class N implements InterfaceC4633e {

    /* renamed from: a, reason: collision with root package name */
    public int f247a;

    /* renamed from: b, reason: collision with root package name */
    public float f248b;

    /* renamed from: c, reason: collision with root package name */
    public float f249c;

    /* renamed from: d, reason: collision with root package name */
    public float f250d;

    /* renamed from: e, reason: collision with root package name */
    public float f251e;

    /* renamed from: f, reason: collision with root package name */
    public long f252f;

    /* renamed from: g, reason: collision with root package name */
    public long f253g;

    /* renamed from: h, reason: collision with root package name */
    public float f254h;

    /* renamed from: i, reason: collision with root package name */
    public float f255i;

    /* renamed from: j, reason: collision with root package name */
    public long f256j;

    /* renamed from: k, reason: collision with root package name */
    public Q f257k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f258l;
    public long m;
    public InterfaceC4633e n;

    /* renamed from: o, reason: collision with root package name */
    public q1.t f259o;

    /* renamed from: p, reason: collision with root package name */
    public int f260p;

    /* renamed from: q, reason: collision with root package name */
    public M f261q;

    public final void a(float f6) {
        if (this.f250d == f6) {
            return;
        }
        this.f247a |= 4;
        this.f250d = f6;
    }

    public final void b(long j10) {
        if (C0076u.c(this.f252f, j10)) {
            return;
        }
        this.f247a |= 64;
        this.f252f = j10;
    }

    public final void c(boolean z5) {
        if (this.f258l != z5) {
            this.f247a |= 16384;
            this.f258l = z5;
        }
    }

    public final void e(float f6) {
        if (this.f254h == f6) {
            return;
        }
        this.f247a |= 1024;
        this.f254h = f6;
    }

    public final void f(float f6) {
        if (this.f248b == f6) {
            return;
        }
        this.f247a |= 1;
        this.f248b = f6;
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.n.f0();
    }

    public final void g(float f6) {
        if (this.f249c == f6) {
            return;
        }
        this.f247a |= 2;
        this.f249c = f6;
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.n.getDensity();
    }

    public final void i(float f6) {
        if (this.f251e == f6) {
            return;
        }
        this.f247a |= 32;
        this.f251e = f6;
    }

    public final void j(Q q5) {
        if (Intrinsics.areEqual(this.f257k, q5)) {
            return;
        }
        this.f247a |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        this.f257k = q5;
    }

    public final void o(long j10) {
        if (C0076u.c(this.f253g, j10)) {
            return;
        }
        this.f247a |= 128;
        this.f253g = j10;
    }

    public final void q(long j10) {
        if (W.a(this.f256j, j10)) {
            return;
        }
        this.f247a |= 4096;
        this.f256j = j10;
    }
}

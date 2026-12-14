package A2;

import C2.P;
import P4.y;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes3.dex */
public final class v implements p {

    /* renamed from: b, reason: collision with root package name */
    public int f612b;

    /* renamed from: c, reason: collision with root package name */
    public float f613c;

    /* renamed from: d, reason: collision with root package name */
    public float f614d;

    /* renamed from: e, reason: collision with root package name */
    public m f615e;

    /* renamed from: f, reason: collision with root package name */
    public m f616f;

    /* renamed from: g, reason: collision with root package name */
    public m f617g;

    /* renamed from: h, reason: collision with root package name */
    public m f618h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f619i;

    /* renamed from: j, reason: collision with root package name */
    public u f620j;

    /* renamed from: k, reason: collision with root package name */
    public ByteBuffer f621k;

    /* renamed from: l, reason: collision with root package name */
    public ByteBuffer f622l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f623o;

    @Override // A2.p
    public final void flush() {
        if (i()) {
            m mVar = this.f615e;
            this.f617g = mVar;
            m mVar2 = this.f616f;
            this.f618h = mVar2;
            if (this.f619i) {
                this.f620j = new u(mVar.f567a, mVar.f568b, this.f613c, this.f614d, mVar2.f567a, mVar.f569c == 4);
            } else {
                u uVar = this.f620j;
                if (uVar != null) {
                    uVar.f606j = 0;
                    uVar.f607k = 0;
                    uVar.f608l = 0;
                    uVar.m = 0;
                    uVar.n = 0;
                    uVar.f609o = 0;
                    uVar.f610p = 0;
                    uVar.f611q = 0.0d;
                    uVar.f605i.flush();
                }
            }
        }
        this.f622l = p.f573a;
        this.m = 0L;
        this.n = 0L;
        this.f623o = false;
    }

    @Override // A2.p
    public final boolean i() {
        if (this.f616f.f567a != -1) {
            return Math.abs(this.f613c - 1.0f) >= 1.0E-4f || Math.abs(this.f614d - 1.0f) >= 1.0E-4f || this.f616f.f567a != this.f615e.f567a;
        }
        return false;
    }

    @Override // A2.p
    public final boolean j() {
        if (!this.f623o) {
            return false;
        }
        u uVar = this.f620j;
        return uVar == null || uVar.b() == 0;
    }

    @Override // A2.p
    public final ByteBuffer k() {
        int b7;
        u uVar = this.f620j;
        if (uVar != null && (b7 = uVar.b()) > 0) {
            if (this.f621k.capacity() < b7) {
                this.f621k = ByteBuffer.allocateDirect(b7).order(ByteOrder.nativeOrder());
            } else {
                this.f621k.clear();
            }
            ByteBuffer byteBuffer = this.f621k;
            int i10 = uVar.f598b;
            s sVar = uVar.f605i;
            y.x(uVar.f607k >= 0);
            int min = Math.min(byteBuffer.remaining() / (sVar.q() * i10), uVar.f607k);
            sVar.b(min, byteBuffer);
            uVar.f607k -= min;
            System.arraycopy(sVar.n(), min * i10, sVar.n(), 0, uVar.f607k * i10);
            this.f621k.flip();
            this.n += b7;
            this.f622l = this.f621k;
        }
        ByteBuffer byteBuffer2 = this.f622l;
        this.f622l = p.f573a;
        return byteBuffer2;
    }

    @Override // A2.p
    public final void l(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            u uVar = this.f620j;
            uVar.getClass();
            this.m += byteBuffer.remaining();
            uVar.getClass();
            int remaining = byteBuffer.remaining();
            int i10 = uVar.f598b;
            s sVar = uVar.f605i;
            int q5 = remaining / (sVar.q() * i10);
            sVar.i(q5);
            sVar.a(remaining, byteBuffer);
            uVar.f606j += q5;
            uVar.d();
        }
    }

    @Override // A2.p
    public final m m(m mVar) {
        int i10 = mVar.f569c;
        if (i10 != 2 && i10 != 4) {
            throw new o(mVar);
        }
        int i11 = this.f612b;
        if (i11 == -1) {
            i11 = mVar.f567a;
        }
        this.f615e = mVar;
        m mVar2 = new m(i11, mVar.f568b, i10);
        this.f616f = mVar2;
        this.f619i = true;
        return mVar2;
    }

    @Override // A2.p
    public final void n() {
        u uVar = this.f620j;
        if (uVar != null) {
            int i10 = uVar.f606j;
            float f6 = uVar.f599c;
            float f10 = uVar.f600d;
            double d7 = f6 / f10;
            int i11 = uVar.f607k + ((int) (((((((i10 - r6) / d7) + uVar.f609o) + uVar.f611q) + uVar.f608l) / (uVar.f601e * f10)) + 0.5d));
            uVar.f611q = 0.0d;
            s sVar = uVar.f605i;
            int i12 = uVar.f604h * 2;
            sVar.i(i12 + i10);
            sVar.c(i10 * uVar.f598b, i12);
            uVar.f606j = i12 + uVar.f606j;
            uVar.d();
            if (uVar.f607k > i11) {
                uVar.f607k = Math.max(i11, 0);
            }
            uVar.f606j = 0;
            uVar.f609o = 0;
            uVar.f608l = 0;
        }
        this.f623o = true;
    }

    @Override // A2.p
    public final long o(long j10) {
        if (this.n < 1024) {
            return (long) (j10 / this.f613c);
        }
        long j11 = this.m;
        this.f620j.getClass();
        long c2 = j11 - r2.c();
        int i10 = this.f618h.f567a;
        int i11 = this.f617g.f567a;
        return i10 == i11 ? P.Z(j10, this.n, c2, RoundingMode.DOWN) : P.Z(j10, this.n * i11, c2 * i10, RoundingMode.DOWN);
    }

    @Override // A2.p
    public final void reset() {
        this.f613c = 1.0f;
        this.f614d = 1.0f;
        m mVar = m.f566e;
        this.f615e = mVar;
        this.f616f = mVar;
        this.f617g = mVar;
        this.f618h = mVar;
        ByteBuffer byteBuffer = p.f573a;
        this.f621k = byteBuffer;
        this.f622l = byteBuffer;
        this.f612b = -1;
        this.f619i = false;
        this.f620j = null;
        this.m = 0L;
        this.n = 0L;
        this.f623o = false;
    }
}

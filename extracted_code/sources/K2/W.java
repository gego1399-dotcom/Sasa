package K2;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class W extends A2.q {

    /* renamed from: i, reason: collision with root package name */
    public int f8959i;

    /* renamed from: j, reason: collision with root package name */
    public int f8960j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f8961k;

    /* renamed from: l, reason: collision with root package name */
    public int f8962l;
    public byte[] m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public long f8963o;

    @Override // A2.q
    public final A2.m a(A2.m mVar) {
        if (!C2.P.M(mVar.f569c)) {
            throw new A2.o(mVar);
        }
        this.f8961k = true;
        return (this.f8959i == 0 && this.f8960j == 0) ? A2.m.f566e : mVar;
    }

    @Override // A2.q
    public final void b() {
        if (this.f8961k) {
            this.f8961k = false;
            int i10 = this.f8960j;
            int i11 = this.f574b.f570d;
            this.m = new byte[i10 * i11];
            this.f8962l = this.f8959i * i11;
        }
        this.n = 0;
    }

    @Override // A2.q
    public final void c() {
        if (this.f8961k) {
            if (this.n > 0) {
                this.f8963o += r0 / this.f574b.f570d;
            }
            this.n = 0;
        }
    }

    @Override // A2.q
    public final void d() {
        this.m = C2.P.f2294b;
    }

    @Override // A2.q, A2.p
    public final boolean j() {
        return super.j() && this.n == 0;
    }

    @Override // A2.q, A2.p
    public final ByteBuffer k() {
        int i10;
        if (super.j() && (i10 = this.n) > 0) {
            e(i10).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.k();
    }

    @Override // A2.p
    public final void l(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i10 = limit - position;
        if (i10 == 0) {
            return;
        }
        int min = Math.min(i10, this.f8962l);
        this.f8963o += min / this.f574b.f570d;
        this.f8962l -= min;
        byteBuffer.position(position + min);
        if (this.f8962l > 0) {
            return;
        }
        int i11 = i10 - min;
        int length = (this.n + i11) - this.m.length;
        ByteBuffer e10 = e(length);
        int j10 = C2.P.j(length, 0, this.n);
        e10.put(this.m, 0, j10);
        int j11 = C2.P.j(length - j10, 0, i11);
        byteBuffer.limit(byteBuffer.position() + j11);
        e10.put(byteBuffer);
        byteBuffer.limit(limit);
        int i12 = i11 - j11;
        int i13 = this.n - j10;
        this.n = i13;
        byte[] bArr = this.m;
        System.arraycopy(bArr, j10, bArr, 0, i13);
        byteBuffer.get(this.m, this.n, i12);
        this.n += i12;
        e10.flip();
    }

    @Override // A2.p
    public final long o(long j10) {
        return Math.max(0L, j10 - C2.P.X(this.f574b.f567a, this.f8960j + this.f8959i));
    }
}

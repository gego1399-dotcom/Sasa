package T2;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class g extends H2.f {

    /* renamed from: i, reason: collision with root package name */
    public long f15538i;

    /* renamed from: j, reason: collision with root package name */
    public int f15539j;

    /* renamed from: k, reason: collision with root package name */
    public int f15540k;

    @Override // H2.f
    public final void k() {
        super.k();
        this.f15539j = 0;
    }

    public final boolean r(H2.f fVar) {
        ByteBuffer byteBuffer;
        P4.y.k(!fVar.b(1073741824));
        P4.y.k(!fVar.b(268435456));
        P4.y.k(!fVar.b(4));
        if (s()) {
            if (this.f15539j >= this.f15540k) {
                return false;
            }
            ByteBuffer byteBuffer2 = fVar.f6104d;
            if (byteBuffer2 != null && (byteBuffer = this.f6104d) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i10 = this.f15539j;
        this.f15539j = i10 + 1;
        if (i10 == 0) {
            this.f6106f = fVar.f6106f;
            if (fVar.b(1)) {
                this.f5727a = 1;
            }
        }
        ByteBuffer byteBuffer3 = fVar.f6104d;
        if (byteBuffer3 != null) {
            m(byteBuffer3.remaining());
            this.f6104d.put(byteBuffer3);
        }
        this.f15538i = fVar.f6106f;
        return true;
    }

    public final boolean s() {
        return this.f15539j > 0;
    }
}

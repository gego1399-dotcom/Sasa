package H2;

import java.nio.ByteBuffer;
import z2.AbstractC5399z;

/* loaded from: classes.dex */
public class f extends Gc.e {

    /* renamed from: b, reason: collision with root package name */
    public androidx.media3.common.b f6102b;

    /* renamed from: c, reason: collision with root package name */
    public final b f6103c = new b();

    /* renamed from: d, reason: collision with root package name */
    public ByteBuffer f6104d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6105e;

    /* renamed from: f, reason: collision with root package name */
    public long f6106f;

    /* renamed from: g, reason: collision with root package name */
    public ByteBuffer f6107g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6108h;

    static {
        AbstractC5399z.a("media3.decoder");
    }

    public f(int i10) {
        this.f6108h = i10;
    }

    public void k() {
        this.f5727a = 0;
        ByteBuffer byteBuffer = this.f6104d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f6107g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f6105e = false;
    }

    public final ByteBuffer l(int i10) {
        int i11 = this.f6108h;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f6104d;
        throw new e(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    public final void m(int i10) {
        ByteBuffer byteBuffer = this.f6104d;
        if (byteBuffer == null) {
            this.f6104d = l(i10);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i11 = i10 + position;
        if (capacity >= i11) {
            this.f6104d = byteBuffer;
            return;
        }
        ByteBuffer l10 = l(i11);
        l10.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            l10.put(byteBuffer);
        }
        this.f6104d = l10;
    }

    public final void p() {
        ByteBuffer byteBuffer = this.f6104d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f6107g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}

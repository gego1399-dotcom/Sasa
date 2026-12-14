package j3;

import C2.P;
import C2.y;
import I2.AbstractC0483a;
import java.nio.ByteBuffer;

/* renamed from: j3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3913b extends AbstractC0483a {

    /* renamed from: s, reason: collision with root package name */
    public final H2.f f49767s;

    /* renamed from: t, reason: collision with root package name */
    public final y f49768t;
    public InterfaceC3912a u;

    /* renamed from: v, reason: collision with root package name */
    public long f49769v;

    public C3913b() {
        super(6);
        this.f49767s = new H2.f(1);
        this.f49768t = new y();
    }

    @Override // I2.AbstractC0483a
    public final int D(androidx.media3.common.b bVar) {
        return "application/x-camera-motion".equals(bVar.n) ? AbstractC0483a.f(4, 0, 0, 0) : AbstractC0483a.f(0, 0, 0, 0);
    }

    @Override // I2.AbstractC0483a, I2.o0
    public final void b(int i10, Object obj) {
        if (i10 == 8) {
            this.u = (InterfaceC3912a) obj;
        }
    }

    @Override // I2.AbstractC0483a
    public final String k() {
        return "CameraMotionRenderer";
    }

    @Override // I2.AbstractC0483a
    public final boolean m() {
        return l();
    }

    @Override // I2.AbstractC0483a
    public final boolean o() {
        return true;
    }

    @Override // I2.AbstractC0483a
    public final void p() {
        InterfaceC3912a interfaceC3912a = this.u;
        if (interfaceC3912a != null) {
            interfaceC3912a.c();
        }
    }

    @Override // I2.AbstractC0483a
    public final void r(long j10, boolean z5, boolean z6) {
        this.f49769v = Long.MIN_VALUE;
        InterfaceC3912a interfaceC3912a = this.u;
        if (interfaceC3912a != null) {
            interfaceC3912a.c();
        }
    }

    @Override // I2.AbstractC0483a
    public final void z(long j10, long j11) {
        float[] fArr;
        while (!l() && this.f49769v < 100000 + j10) {
            H2.f fVar = this.f49767s;
            fVar.k();
            io.sentry.internal.debugmeta.b bVar = this.f7137c;
            bVar.D();
            if (y(bVar, fVar, 0) != -4 || fVar.b(4)) {
                return;
            }
            long j12 = fVar.f6106f;
            this.f49769v = j12;
            boolean z5 = j12 < this.f7146l;
            if (this.u != null && !z5) {
                fVar.p();
                ByteBuffer byteBuffer = fVar.f6104d;
                String str = P.f2293a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    y yVar = this.f49768t;
                    yVar.K(limit, array);
                    yVar.M(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i10 = 0; i10 < 3; i10++) {
                        fArr2[i10] = Float.intBitsToFloat(yVar.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.u.a(this.f49769v - this.f7145k, fArr);
                }
            }
        }
    }
}

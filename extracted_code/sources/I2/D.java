package I2;

import android.media.MediaFormat;
import j3.InterfaceC3912a;

/* loaded from: classes3.dex */
public final class D implements i3.t, InterfaceC3912a, o0 {

    /* renamed from: a, reason: collision with root package name */
    public i3.t f6941a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC3912a f6942b;

    /* renamed from: c, reason: collision with root package name */
    public i3.t f6943c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC3912a f6944d;

    @Override // j3.InterfaceC3912a
    public final void a(long j10, float[] fArr) {
        InterfaceC3912a interfaceC3912a = this.f6944d;
        if (interfaceC3912a != null) {
            interfaceC3912a.a(j10, fArr);
        }
        InterfaceC3912a interfaceC3912a2 = this.f6942b;
        if (interfaceC3912a2 != null) {
            interfaceC3912a2.a(j10, fArr);
        }
    }

    @Override // I2.o0
    public final void b(int i10, Object obj) {
        if (i10 == 7) {
            this.f6941a = (i3.t) obj;
            return;
        }
        if (i10 == 8) {
            this.f6942b = (InterfaceC3912a) obj;
            return;
        }
        if (i10 != 10000) {
            return;
        }
        j3.k kVar = (j3.k) obj;
        if (kVar == null) {
            this.f6943c = null;
            this.f6944d = null;
        } else {
            this.f6943c = kVar.getVideoFrameMetadataListener();
            this.f6944d = kVar.getCameraMotionListener();
        }
    }

    @Override // j3.InterfaceC3912a
    public final void c() {
        InterfaceC3912a interfaceC3912a = this.f6944d;
        if (interfaceC3912a != null) {
            interfaceC3912a.c();
        }
        InterfaceC3912a interfaceC3912a2 = this.f6942b;
        if (interfaceC3912a2 != null) {
            interfaceC3912a2.c();
        }
    }

    @Override // i3.t
    public final void d(long j10, long j11, androidx.media3.common.b bVar, MediaFormat mediaFormat) {
        long j12;
        long j13;
        androidx.media3.common.b bVar2;
        MediaFormat mediaFormat2;
        i3.t tVar = this.f6943c;
        if (tVar != null) {
            tVar.d(j10, j11, bVar, mediaFormat);
            mediaFormat2 = mediaFormat;
            bVar2 = bVar;
            j13 = j11;
            j12 = j10;
        } else {
            j12 = j10;
            j13 = j11;
            bVar2 = bVar;
            mediaFormat2 = mediaFormat;
        }
        i3.t tVar2 = this.f6941a;
        if (tVar2 != null) {
            tVar2.d(j12, j13, bVar2, mediaFormat2);
        }
    }
}

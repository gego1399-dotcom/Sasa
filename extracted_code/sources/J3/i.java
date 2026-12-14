package j3;

import Ak.C0111h;
import C2.AbstractC0209b;
import C2.C0217j;
import C2.L;
import C2.y;
import Rj.J;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import com.google.android.gms.internal.auth.AbstractC2083t;
import i3.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class i implements t, InterfaceC3912a {

    /* renamed from: i, reason: collision with root package name */
    public int f49802i;

    /* renamed from: j, reason: collision with root package name */
    public SurfaceTexture f49803j;
    public byte[] m;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f49794a = new AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f49795b = new AtomicBoolean(true);

    /* renamed from: c, reason: collision with root package name */
    public final C3918g f49796c = new C3918g();

    /* renamed from: d, reason: collision with root package name */
    public final A6.c f49797d = new A6.c(7);

    /* renamed from: e, reason: collision with root package name */
    public final L f49798e = new L();

    /* renamed from: f, reason: collision with root package name */
    public final L f49799f = new L();

    /* renamed from: g, reason: collision with root package name */
    public final float[] f49800g = new float[16];

    /* renamed from: h, reason: collision with root package name */
    public final float[] f49801h = new float[16];

    /* renamed from: k, reason: collision with root package name */
    public volatile int f49804k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f49805l = -1;

    @Override // j3.InterfaceC3912a
    public final void a(long j10, float[] fArr) {
        ((L) this.f49797d.f657d).a(j10, fArr);
    }

    public final SurfaceTexture b() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            AbstractC2083t.m();
            this.f49796c.a();
            AbstractC2083t.m();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            AbstractC2083t.m();
            int i10 = iArr[0];
            GLES20.glBindTexture(36197, i10);
            AbstractC2083t.m();
            GLES20.glTexParameteri(36197, 10240, 9729);
            AbstractC2083t.m();
            GLES20.glTexParameteri(36197, 10241, 9729);
            AbstractC2083t.m();
            GLES20.glTexParameteri(36197, 10242, 33071);
            AbstractC2083t.m();
            GLES20.glTexParameteri(36197, 10243, 33071);
            AbstractC2083t.m();
            this.f49802i = i10;
        } catch (C0217j e10) {
            AbstractC0209b.d("SceneRenderer", "Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f49802i);
        this.f49803j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: j3.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                i.this.f49794a.set(true);
            }
        });
        return this.f49803j;
    }

    @Override // j3.InterfaceC3912a
    public final void c() {
        this.f49798e.b();
        A6.c cVar = this.f49797d;
        ((L) cVar.f657d).b();
        cVar.f654a = false;
        this.f49795b.set(true);
    }

    @Override // i3.t
    public final void d(long j10, long j11, androidx.media3.common.b bVar, MediaFormat mediaFormat) {
        int i10;
        ArrayList arrayList;
        int m;
        this.f49798e.a(j11, Long.valueOf(j10));
        byte[] bArr = bVar.f21782B;
        int i11 = bVar.f21783C;
        byte[] bArr2 = this.m;
        int i12 = this.f49805l;
        this.m = bArr;
        if (i11 == -1) {
            i11 = this.f49804k;
        }
        this.f49805l = i11;
        if (i12 == i11 && Arrays.equals(bArr2, this.m)) {
            return;
        }
        byte[] bArr3 = this.m;
        C3917f c3917f = null;
        if (bArr3 != null) {
            int i13 = this.f49805l;
            y yVar = new y(bArr3);
            try {
                yVar.N(4);
                m = yVar.m();
                yVar.M(0);
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (m == 1886547818) {
                yVar.N(8);
                int i14 = yVar.f2400b;
                int i15 = yVar.f2401c;
                while (i14 < i15) {
                    int m6 = yVar.m() + i14;
                    if (m6 <= i14 || m6 > i15) {
                        break;
                    }
                    int m8 = yVar.m();
                    if (m8 != 2037673328 && m8 != 1836279920) {
                        yVar.M(m6);
                        i14 = m6;
                    }
                    yVar.L(m6);
                    arrayList = J.E(yVar);
                    break;
                }
                arrayList = null;
            } else {
                arrayList = J.E(yVar);
            }
            if (arrayList != null) {
                int size = arrayList.size();
                if (size == 1) {
                    C3916e c3916e = (C3916e) arrayList.get(0);
                    c3917f = new C3917f(c3916e, c3916e, i13);
                } else if (size == 2) {
                    c3917f = new C3917f((C3916e) arrayList.get(0), (C3916e) arrayList.get(1), i13);
                }
            }
        }
        if (c3917f == null || !C3918g.b(c3917f)) {
            int i16 = this.f49805l;
            float radians = (float) Math.toRadians(180.0f);
            float radians2 = (float) Math.toRadians(360.0f);
            float f6 = radians / 36;
            float f10 = radians2 / 72;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            for (int i20 = 36; i17 < i20; i20 = 36) {
                float f11 = radians / 2.0f;
                float f12 = (i17 * f6) - f11;
                int i21 = i17 + 1;
                float f13 = (i21 * f6) - f11;
                int i22 = 0;
                while (i22 < 73) {
                    int i23 = i21;
                    float f14 = f13;
                    float f15 = radians;
                    int i24 = i18;
                    int i25 = i19;
                    int i26 = 0;
                    int i27 = 2;
                    while (i26 < i27) {
                        float f16 = i26 == 0 ? f12 : f14;
                        float f17 = radians2;
                        float f18 = i22 * f10;
                        float f19 = f12;
                        float f20 = f6;
                        double d7 = 50.0f;
                        double d8 = (f18 + 3.1415927f) - (f17 / 2.0f);
                        double d10 = f16;
                        fArr[i24] = -((float) (Math.cos(d10) * Math.sin(d8) * d7));
                        fArr[i24 + 1] = (float) (Math.sin(d10) * d7);
                        int i28 = i24 + 3;
                        fArr[i24 + 2] = (float) (Math.cos(d10) * Math.cos(d8) * d7);
                        fArr2[i25] = f18 / f17;
                        int i29 = i25 + 2;
                        fArr2[i25 + 1] = ((i17 + i26) * f20) / f15;
                        if ((i22 != 0 || i26 != 0) && (i22 != 72 || i26 != 1)) {
                            i10 = 2;
                            i24 = i28;
                            i25 = i29;
                            i26++;
                            i27 = i10;
                            radians2 = f17;
                            f12 = f19;
                            f6 = f20;
                        }
                        System.arraycopy(fArr, i24, fArr, i28, 3);
                        i24 += 6;
                        i10 = 2;
                        System.arraycopy(fArr2, i25, fArr2, i29, 2);
                        i25 += 4;
                        i26++;
                        i27 = i10;
                        radians2 = f17;
                        f12 = f19;
                        f6 = f20;
                    }
                    i22++;
                    i18 = i24;
                    i19 = i25;
                    i21 = i23;
                    f13 = f14;
                    radians = f15;
                    radians2 = radians2;
                    f6 = f6;
                }
                i17 = i21;
            }
            C3916e c3916e2 = new C3916e(new C0111h(0, 1, fArr, fArr2));
            c3917f = new C3917f(c3916e2, c3916e2, i16);
        }
        this.f49799f.a(j11, c3917f);
    }
}

package j3;

import Ak.C0111h;
import C2.AbstractC0209b;
import C2.C0217j;
import C2.L;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import i3.RunnableC3658B;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes3.dex */
public final class j implements GLSurfaceView.Renderer, InterfaceC3914c {

    /* renamed from: a, reason: collision with root package name */
    public final i f49806a;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f49809d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f49810e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f49811f;

    /* renamed from: g, reason: collision with root package name */
    public float f49812g;

    /* renamed from: h, reason: collision with root package name */
    public float f49813h;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ k f49816k;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f49807b = new float[16];

    /* renamed from: c, reason: collision with root package name */
    public final float[] f49808c = new float[16];

    /* renamed from: i, reason: collision with root package name */
    public final float[] f49814i = new float[16];

    /* renamed from: j, reason: collision with root package name */
    public final float[] f49815j = new float[16];

    public j(k kVar, i iVar) {
        this.f49816k = kVar;
        float[] fArr = new float[16];
        this.f49809d = fArr;
        float[] fArr2 = new float[16];
        this.f49810e = fArr2;
        float[] fArr3 = new float[16];
        this.f49811f = fArr3;
        this.f49806a = iVar;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.f49813h = 3.1415927f;
    }

    @Override // j3.InterfaceC3914c
    public final synchronized void a(float[] fArr, float f6) {
        float[] fArr2 = this.f49809d;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f10 = -f6;
        this.f49813h = f10;
        Matrix.setRotateM(this.f49810e, 0, -this.f49812g, (float) Math.cos(f10), (float) Math.sin(this.f49813h), BitmapDescriptorFactory.HUE_RED);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        Object d7;
        float[] fArr;
        synchronized (this) {
            Matrix.multiplyMM(this.f49815j, 0, this.f49809d, 0, this.f49811f, 0);
            Matrix.multiplyMM(this.f49814i, 0, this.f49810e, 0, this.f49815j, 0);
        }
        Matrix.multiplyMM(this.f49808c, 0, this.f49807b, 0, this.f49814i, 0);
        i iVar = this.f49806a;
        float[] fArr2 = this.f49808c;
        GLES20.glClear(16384);
        try {
            AbstractC2083t.m();
        } catch (C0217j e10) {
            AbstractC0209b.d("SceneRenderer", "Failed to draw a frame", e10);
        }
        if (iVar.f49794a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = iVar.f49803j;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            try {
                AbstractC2083t.m();
            } catch (C0217j e11) {
                AbstractC0209b.d("SceneRenderer", "Failed to draw a frame", e11);
            }
            if (iVar.f49795b.compareAndSet(true, false)) {
                Matrix.setIdentityM(iVar.f49800g, 0);
            }
            long timestamp = iVar.f49803j.getTimestamp();
            L l10 = iVar.f49798e;
            synchronized (l10) {
                d7 = l10.d(timestamp, false);
            }
            Long l11 = (Long) d7;
            if (l11 != null) {
                A6.c cVar = iVar.f49797d;
                float[] fArr3 = iVar.f49800g;
                float[] fArr4 = (float[]) ((L) cVar.f657d).f(l11.longValue());
                if (fArr4 != null) {
                    float[] fArr5 = (float[]) cVar.f656c;
                    float f6 = fArr4[0];
                    float f10 = -fArr4[1];
                    float f11 = -fArr4[2];
                    float length = Matrix.length(f6, f10, f11);
                    if (length != BitmapDescriptorFactory.HUE_RED) {
                        fArr = fArr3;
                        Matrix.setRotateM(fArr5, 0, (float) Math.toDegrees(length), f6 / length, f10 / length, f11 / length);
                    } else {
                        fArr = fArr3;
                        Matrix.setIdentityM(fArr5, 0);
                    }
                    if (!cVar.f654a) {
                        A6.c.d((float[]) cVar.f655b, (float[]) cVar.f656c);
                        cVar.f654a = true;
                    }
                    Matrix.multiplyMM(fArr, 0, (float[]) cVar.f655b, 0, (float[]) cVar.f656c, 0);
                }
            }
            C3917f c3917f = (C3917f) iVar.f49799f.f(timestamp);
            if (c3917f != null) {
                C3918g c3918g = iVar.f49796c;
                c3918g.getClass();
                if (C3918g.b(c3917f)) {
                    c3918g.f49785a = c3917f.f49780c;
                    c3918g.f49786b = new C0111h(c3917f.f49778a.f49777a[0]);
                    if (!c3917f.f49781d) {
                        C0111h c0111h = c3917f.f49779b.f49777a[0];
                        float[] fArr6 = (float[]) c0111h.f922d;
                        int length2 = fArr6.length;
                        float[] fArr7 = (float[]) c0111h.f923e;
                    }
                }
            }
        }
        Matrix.multiplyMM(iVar.f49801h, 0, fArr2, 0, iVar.f49800g, 0);
        C3918g c3918g2 = iVar.f49796c;
        int i10 = iVar.f49802i;
        float[] fArr8 = iVar.f49801h;
        C0111h c0111h2 = c3918g2.f49786b;
        if (c0111h2 == null) {
            return;
        }
        int i11 = c3918g2.f49785a;
        GLES20.glUniformMatrix3fv(c3918g2.f49789e, 1, false, i11 == 1 ? C3918g.f49783j : i11 == 2 ? C3918g.f49784k : C3918g.f49782i, 0);
        GLES20.glUniformMatrix4fv(c3918g2.f49788d, 1, false, fArr8, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(c3918g2.f49792h, 0);
        try {
            AbstractC2083t.m();
        } catch (C0217j e12) {
            AbstractC0209b.d("ProjectionRenderer", "Failed to bind uniforms", e12);
        }
        GLES20.glVertexAttribPointer(c3918g2.f49790f, 3, 5126, false, 12, (Buffer) c0111h2.f922d);
        try {
            AbstractC2083t.m();
        } catch (C0217j e13) {
            AbstractC0209b.d("ProjectionRenderer", "Failed to load position data", e13);
        }
        GLES20.glVertexAttribPointer(c3918g2.f49791g, 2, 5126, false, 8, (Buffer) c0111h2.f923e);
        try {
            AbstractC2083t.m();
        } catch (C0217j e14) {
            AbstractC0209b.d("ProjectionRenderer", "Failed to load texture data", e14);
        }
        GLES20.glDrawArrays(c0111h2.f921c, 0, c0111h2.f920b);
        try {
            AbstractC2083t.m();
        } catch (C0217j e15) {
            AbstractC0209b.d("ProjectionRenderer", "Failed to render", e15);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        GLES20.glViewport(0, 0, i10, i11);
        float f6 = i10 / i11;
        Matrix.perspectiveM(this.f49807b, 0, f6 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f6)) * 2.0d) : 90.0f, f6, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        k kVar = this.f49816k;
        kVar.f49821e.post(new RunnableC3658B(16, kVar, this.f49806a.b()));
    }
}

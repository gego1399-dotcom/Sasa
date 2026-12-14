package j3;

import Ak.C0111h;
import C2.AbstractC0209b;
import C2.C0216i;
import C2.C0217j;
import android.opengl.GLES20;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: j3.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3918g {

    /* renamed from: i, reason: collision with root package name */
    public static final float[] f49782i = {1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, -1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f};

    /* renamed from: j, reason: collision with root package name */
    public static final float[] f49783j = {1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, -0.5f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    public static final float[] f49784k = {0.5f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, -1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public int f49785a;

    /* renamed from: b, reason: collision with root package name */
    public C0111h f49786b;

    /* renamed from: c, reason: collision with root package name */
    public C0216i f49787c;

    /* renamed from: d, reason: collision with root package name */
    public int f49788d;

    /* renamed from: e, reason: collision with root package name */
    public int f49789e;

    /* renamed from: f, reason: collision with root package name */
    public int f49790f;

    /* renamed from: g, reason: collision with root package name */
    public int f49791g;

    /* renamed from: h, reason: collision with root package name */
    public int f49792h;

    public static boolean b(C3917f c3917f) {
        C3916e c3916e = c3917f.f49778a;
        C3916e c3916e2 = c3917f.f49779b;
        C0111h[] c0111hArr = c3916e.f49777a;
        if (c0111hArr.length == 1 && c0111hArr[0].f920b == 0) {
            C0111h[] c0111hArr2 = c3916e2.f49777a;
            if (c0111hArr2.length == 1 && c0111hArr2[0].f920b == 0) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        try {
            C0216i c0216i = new C0216i();
            this.f49787c = c0216i;
            this.f49788d = GLES20.glGetUniformLocation(c0216i.f2345a, "uMvpMatrix");
            this.f49789e = GLES20.glGetUniformLocation(this.f49787c.f2345a, "uTexMatrix");
            int glGetAttribLocation = GLES20.glGetAttribLocation(this.f49787c.f2345a, "aPosition");
            GLES20.glEnableVertexAttribArray(glGetAttribLocation);
            AbstractC2083t.m();
            this.f49790f = glGetAttribLocation;
            int glGetAttribLocation2 = GLES20.glGetAttribLocation(this.f49787c.f2345a, "aTexCoords");
            GLES20.glEnableVertexAttribArray(glGetAttribLocation2);
            AbstractC2083t.m();
            this.f49791g = glGetAttribLocation2;
            this.f49792h = GLES20.glGetUniformLocation(this.f49787c.f2345a, "uTexture");
        } catch (C0217j e10) {
            AbstractC0209b.d("ProjectionRenderer", "Failed to initialize the program", e10);
        }
    }
}

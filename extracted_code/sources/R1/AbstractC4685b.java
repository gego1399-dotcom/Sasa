package r1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import q1.m;
import y.AbstractC5277u;
import y.V;
import z.AbstractC5362a;

/* renamed from: r1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4685b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f54509a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* renamed from: b, reason: collision with root package name */
    public static volatile V f54510b = new V(0);

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f54511c;

    static {
        Object[] objArr = new Object[0];
        f54511c = objArr;
        synchronized (objArr) {
            f54510b.e((int) 115.0f, new C4686c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f54510b.e((int) 130.0f, new C4686c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f54510b.e((int) 150.0f, new C4686c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f54510b.e((int) 180.0f, new C4686c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f54510b.e((int) 200.0f, new C4686c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            Unit unit = Unit.INSTANCE;
        }
        if ((f54510b.d(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        m.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static InterfaceC4684a a(float f6) {
        float d7;
        InterfaceC4684a interfaceC4684a;
        float[] fArr = f54509a;
        if (f6 < 1.03f) {
            return null;
        }
        int i10 = (int) (f6 * 100.0f);
        InterfaceC4684a interfaceC4684a2 = (InterfaceC4684a) f54510b.c(i10);
        if (interfaceC4684a2 != null) {
            return interfaceC4684a2;
        }
        V v10 = f54510b;
        if (v10.f57903a) {
            AbstractC5277u.a(v10);
        }
        int a2 = AbstractC5362a.a(v10.f57906d, i10, v10.f57904b);
        if (a2 >= 0) {
            return (InterfaceC4684a) f54510b.g(a2);
        }
        int i11 = -(a2 + 1);
        int i12 = i11 - 1;
        if (i11 >= f54510b.f()) {
            C4686c c4686c = new C4686c(new float[]{1.0f}, new float[]{f6});
            b(f6, c4686c);
            return c4686c;
        }
        if (i12 < 0) {
            interfaceC4684a = new C4686c(fArr, fArr);
            d7 = 1.0f;
        } else {
            d7 = f54510b.d(i12) / 100.0f;
            interfaceC4684a = (InterfaceC4684a) f54510b.g(i12);
        }
        float d8 = f54510b.d(i11) / 100.0f;
        float max = (Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, d7 == d8 ? 0.0f : (f6 - d7) / (d8 - d7))) * 1.0f) + BitmapDescriptorFactory.HUE_RED;
        InterfaceC4684a interfaceC4684a3 = (InterfaceC4684a) f54510b.g(i11);
        float[] fArr2 = new float[9];
        for (int i13 = 0; i13 < 9; i13++) {
            float f10 = fArr[i13];
            float b7 = interfaceC4684a.b(f10);
            fArr2[i13] = ((interfaceC4684a3.b(f10) - b7) * max) + b7;
        }
        C4686c c4686c2 = new C4686c(fArr, fArr2);
        b(f6, c4686c2);
        return c4686c2;
    }

    public static void b(float f6, C4686c c4686c) {
        synchronized (f54511c) {
            V clone = f54510b.clone();
            clone.e((int) (f6 * 100.0f), c4686c);
            f54510b = clone;
            Unit unit = Unit.INSTANCE;
        }
    }
}

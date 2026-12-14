package F;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: F.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC0327d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0325c f4642a = C0325c.f4633a;

    default float a(float f6, float f10, float f11) {
        f4642a.getClass();
        float f12 = f10 + f6;
        if ((f6 >= BitmapDescriptorFactory.HUE_RED && f12 <= f11) || (f6 < BitmapDescriptorFactory.HUE_RED && f12 > f11)) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float f13 = f12 - f11;
        return Math.abs(f6) < Math.abs(f13) ? f6 : f13;
    }
}

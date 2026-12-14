package F;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: F.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0329e implements InterfaceC0327d {
    @Override // F.InterfaceC0327d
    public final float a(float f6, float f10, float f11) {
        float abs = Math.abs((f10 + f6) - f6);
        boolean z5 = abs <= f11;
        float f12 = (0.3f * f11) - (BitmapDescriptorFactory.HUE_RED * abs);
        float f13 = f11 - f12;
        if (z5 && f13 < abs) {
            f12 = f11 - abs;
        }
        return f6 - f12;
    }
}

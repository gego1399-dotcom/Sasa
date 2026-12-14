package F;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: F.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0345m implements InterfaceC0346m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0347n f4706a;

    public C0345m(C0347n c0347n) {
        this.f4706a = c0347n;
    }

    @Override // F.InterfaceC0346m0
    public final float a(float f6) {
        if (Float.isNaN(f6)) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        C0347n c0347n = this.f4706a;
        float floatValue = ((Number) c0347n.f4707a.invoke(Float.valueOf(f6))).floatValue();
        ((h0.H0) c0347n.f4711e).setValue(Boolean.valueOf(floatValue > BitmapDescriptorFactory.HUE_RED));
        ((h0.H0) c0347n.f4712f).setValue(Boolean.valueOf(floatValue < BitmapDescriptorFactory.HUE_RED));
        return floatValue;
    }
}

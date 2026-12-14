package F;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class B0 implements InterfaceC0346m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F0 f4485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D0 f4486b;

    public B0(F0 f02, D0 d02) {
        this.f4485a = f02;
        this.f4486b = d02;
    }

    @Override // F.InterfaceC0346m0
    public final float a(float f6) {
        F0 f02 = this.f4485a;
        boolean booleanValue = ((Boolean) f02.f4522h.invoke()).booleanValue();
        if (Math.abs(f6) != BitmapDescriptorFactory.HUE_RED && !booleanValue) {
            throw new P();
        }
        return f02.d(f02.g(this.f4486b.a(2, f02.e(f02.h(f6)))));
    }
}

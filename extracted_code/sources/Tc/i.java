package Tc;

import Rj.J;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class i extends J {
    @Override // Rj.J
    public final void v(t tVar, float f6, float f10) {
        tVar.d(f10 * f6, 180.0f, 90.0f);
        float f11 = f10 * 2.0f * f6;
        p pVar = new p(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f11, f11);
        pVar.f15800f = 180.0f;
        pVar.f15801g = 90.0f;
        tVar.f15812f.add(pVar);
        n nVar = new n(pVar);
        tVar.a(180.0f);
        tVar.f15813g.add(nVar);
        tVar.f15810d = 270.0f;
        float f12 = (BitmapDescriptorFactory.HUE_RED + f11) * 0.5f;
        float f13 = (f11 - BitmapDescriptorFactory.HUE_RED) / 2.0f;
        double d7 = 270.0f;
        tVar.f15808b = (((float) Math.cos(Math.toRadians(d7))) * f13) + f12;
        tVar.f15809c = (f13 * ((float) Math.sin(Math.toRadians(d7)))) + f12;
    }
}

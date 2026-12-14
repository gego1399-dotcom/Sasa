package Tc;

import Rj.J;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class d extends J {
    @Override // Rj.J
    public final void v(t tVar, float f6, float f10) {
        tVar.d(f10 * f6, 180.0f, 90.0f);
        double d7 = f10;
        double d8 = f6;
        tVar.c((float) (Math.sin(Math.toRadians(90.0f)) * d7 * d8), (float) (Math.sin(Math.toRadians(BitmapDescriptorFactory.HUE_RED)) * d7 * d8));
    }
}

package e0;

import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q0.AbstractC4628k;

/* loaded from: classes3.dex */
public final class J1 {

    /* renamed from: d, reason: collision with root package name */
    public static final I7 f43256d = AbstractC4628k.b(Q.f43422s, C3107g.m);

    /* renamed from: a, reason: collision with root package name */
    public final h0.C0 f43257a;

    /* renamed from: b, reason: collision with root package name */
    public final h0.C0 f43258b;

    /* renamed from: c, reason: collision with root package name */
    public final h0.C0 f43259c;

    public J1(float f6, float f10, float f11) {
        this.f43257a = androidx.compose.runtime.d.f(f6);
        this.f43258b = androidx.compose.runtime.d.f(f11);
        this.f43259c = androidx.compose.runtime.d.f(f10);
    }

    public final float a() {
        return c() == BitmapDescriptorFactory.HUE_RED ? BitmapDescriptorFactory.HUE_RED : b() / c();
    }

    public final float b() {
        return this.f43259c.e();
    }

    public final float c() {
        return this.f43257a.e();
    }

    public final void d(float f6) {
        this.f43259c.g(androidx.room.I.T(f6, c(), BitmapDescriptorFactory.HUE_RED));
    }
}

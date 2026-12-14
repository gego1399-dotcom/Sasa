package P;

import F.EnumC0338i0;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.InterfaceC3475b0;
import q0.AbstractC4628k;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: g, reason: collision with root package name */
    public static final I7 f11976g = AbstractC4628k.b(new Aj.c(8, 0), new Mi.c(14));

    /* renamed from: a, reason: collision with root package name */
    public final h0.C0 f11977a;

    /* renamed from: b, reason: collision with root package name */
    public final h0.C0 f11978b = androidx.compose.runtime.d.f(BitmapDescriptorFactory.HUE_RED);

    /* renamed from: c, reason: collision with root package name */
    public final h0.E0 f11979c = androidx.compose.runtime.d.g(0);

    /* renamed from: d, reason: collision with root package name */
    public C5365c f11980d = C5365c.f58659e;

    /* renamed from: e, reason: collision with root package name */
    public long f11981e = d1.L.f41645b;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3475b0 f11982f;

    public w0(EnumC0338i0 enumC0338i0, float f6) {
        this.f11977a = androidx.compose.runtime.d.f(f6);
        this.f11982f = androidx.compose.runtime.d.i(enumC0338i0, h0.W.f45776f);
    }

    public final float a() {
        return this.f11977a.e();
    }

    public final void b(EnumC0338i0 enumC0338i0, C5365c c5365c, int i10, int i11) {
        float f6 = i11 - i10;
        this.f11978b.g(f6);
        float f10 = c5365c.f58660a;
        float f11 = c5365c.f58661b;
        C5365c c5365c2 = this.f11980d;
        float f12 = c5365c2.f58660a;
        h0.C0 c0 = this.f11977a;
        if (f10 != f12 || f11 != c5365c2.f58661b) {
            boolean z5 = enumC0338i0 == EnumC0338i0.f4684a;
            if (z5) {
                f10 = f11;
            }
            float f13 = z5 ? c5365c.f58663d : c5365c.f58662c;
            float a2 = a();
            float f14 = i10;
            float f15 = a2 + f14;
            c0.g(a() + ((f13 <= f15 && (f10 >= a2 || f13 - f10 <= f14)) ? (f10 >= a2 || f13 - f10 > f14) ? 0.0f : f10 - a2 : f13 - f15));
            this.f11980d = c5365c;
        }
        c0.g(androidx.room.I.T(a(), BitmapDescriptorFactory.HUE_RED, f6));
        this.f11979c.g(i10);
    }
}

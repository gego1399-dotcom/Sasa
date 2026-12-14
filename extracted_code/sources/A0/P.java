package A0;

import A.AbstractC0032a;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class P {

    /* renamed from: d, reason: collision with root package name */
    public static final P f264d = new P();

    /* renamed from: a, reason: collision with root package name */
    public final long f265a;

    /* renamed from: b, reason: collision with root package name */
    public final long f266b;

    /* renamed from: c, reason: collision with root package name */
    public final float f267c;

    public P(long j10, long j11, float f6) {
        this.f265a = j10;
        this.f266b = j11;
        this.f267c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p10 = (P) obj;
        return C0076u.c(this.f265a, p10.f265a) && C5364b.b(this.f266b, p10.f266b) && this.f267c == p10.f267c;
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Float.hashCode(this.f267c) + A.B.f(Long.hashCode(this.f265a) * 31, 31, this.f266b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(color=");
        AbstractC0032a.l(this.f265a, ", offset=", sb2);
        sb2.append((Object) C5364b.h(this.f266b));
        sb2.append(", blurRadius=");
        return AbstractC0032a.g(sb2, this.f267c, ')');
    }

    public /* synthetic */ P() {
        this(M.d(DefaultColors.PRIMARY), 0L, BitmapDescriptorFactory.HUE_RED);
    }
}

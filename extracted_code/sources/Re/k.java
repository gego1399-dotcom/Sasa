package Re;

import Rh.C;
import g0.AbstractC3328c;
import java.io.Serializable;

/* loaded from: classes3.dex */
public final class k implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public int f14425a;

    /* renamed from: b, reason: collision with root package name */
    public long f14426b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14427c;

    /* renamed from: d, reason: collision with root package name */
    public String f14428d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14429e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14430f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14431g;

    /* renamed from: h, reason: collision with root package name */
    public int f14432h;

    /* renamed from: i, reason: collision with root package name */
    public String f14433i;

    /* renamed from: j, reason: collision with root package name */
    public int f14434j;

    /* renamed from: k, reason: collision with root package name */
    public String f14435k;

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this == kVar) {
            return true;
        }
        return this.f14425a == kVar.f14425a && this.f14426b == kVar.f14426b && this.f14428d.equals(kVar.f14428d) && this.f14430f == kVar.f14430f && this.f14432h == kVar.f14432h && this.f14433i.equals(kVar.f14433i) && this.f14434j == kVar.f14434j && this.f14435k.equals(kVar.f14435k);
    }

    public final int hashCode() {
        return ((this.f14435k.hashCode() + ((AbstractC3328c.d(this.f14434j) + C.e((((C.e((Long.valueOf(this.f14426b).hashCode() + ((2173 + this.f14425a) * 53)) * 53, 53, this.f14428d) + (this.f14430f ? 1231 : 1237)) * 53) + this.f14432h) * 53, 53, this.f14433i)) * 53)) * 53) + 1237;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Country Code: ");
        sb2.append(this.f14425a);
        sb2.append(" National Number: ");
        sb2.append(this.f14426b);
        if (this.f14429e && this.f14430f) {
            sb2.append(" Leading Zero(s): true");
        }
        if (this.f14431g) {
            sb2.append(" Number of leading zeros: ");
            sb2.append(this.f14432h);
        }
        if (this.f14427c) {
            sb2.append(" Extension: ");
            sb2.append(this.f14428d);
        }
        return sb2.toString();
    }
}

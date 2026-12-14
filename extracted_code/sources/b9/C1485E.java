package b9;

import B.C0157q0;
import com.checkout.components.wallet.BuildConfig;
import h1.AbstractC3533l;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: b9.E, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1485E {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1486F f22891a;

    /* renamed from: b, reason: collision with root package name */
    public final C0157q0 f22892b;

    /* renamed from: c, reason: collision with root package name */
    public final String f22893c;

    /* renamed from: d, reason: collision with root package name */
    public final B9.e f22894d;

    /* renamed from: e, reason: collision with root package name */
    public final c9.c f22895e;

    /* renamed from: f, reason: collision with root package name */
    public final y f22896f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f22897g;

    /* renamed from: h, reason: collision with root package name */
    public final Y8.b f22898h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f22899i;

    public C1485E(EnumC1486F enumC1486F, C0157q0 c0157q0, String str, B9.e eVar, c9.c cVar, y yVar, Map map, Y8.b bVar, boolean z5) {
        this.f22891a = enumC1486F;
        this.f22892b = c0157q0;
        this.f22893c = str;
        this.f22894d = eVar;
        this.f22895e = cVar;
        this.f22896f = yVar;
        this.f22897g = map;
        this.f22898h = bVar;
        this.f22899i = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1485E)) {
            return false;
        }
        C1485E c1485e = (C1485E) obj;
        return this.f22891a == c1485e.f22891a && Intrinsics.areEqual(this.f22892b, c1485e.f22892b) && Intrinsics.areEqual(this.f22893c, c1485e.f22893c) && Intrinsics.areEqual(BuildConfig.SERVICE_NAME, BuildConfig.SERVICE_NAME) && Intrinsics.areEqual(BuildConfig.PRODUCT_VERSION, BuildConfig.PRODUCT_VERSION) && Intrinsics.areEqual(this.f22894d, c1485e.f22894d) && Intrinsics.areEqual(this.f22895e, c1485e.f22895e) && Intrinsics.areEqual(this.f22896f, c1485e.f22896f) && Intrinsics.areEqual(this.f22897g, c1485e.f22897g) && Intrinsics.areEqual(this.f22898h, c1485e.f22898h) && this.f22899i == c1485e.f22899i;
    }

    public final int hashCode() {
        int hashCode = (this.f22894d.hashCode() + ((((((this.f22893c.hashCode() + ((this.f22892b.hashCode() + (this.f22891a.hashCode() * 31)) * 31)) * 31) + 924016159) * 31) + 47600765) * 31)) * 31;
        c9.c cVar = this.f22895e;
        int hashCode2 = (this.f22896f.hashCode() + ((hashCode + (cVar == null ? 0 : cVar.hashCode())) * 31)) * 31;
        Map map = this.f22897g;
        return Boolean.hashCode(this.f22899i) + ((this.f22898h.hashCode() + ((hashCode2 + (map != null ? map.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RememberMeConfig(environment=");
        sb2.append(this.f22891a);
        sb2.append(", onClick=");
        sb2.append(this.f22892b);
        sb2.append(", publicKey=");
        sb2.append(this.f22893c);
        sb2.append(", serviceName=CheckoutAndroidComponents, serviceVersion=2.7.0, onAuthenticated=");
        sb2.append(this.f22894d);
        sb2.append(", designTokens=");
        sb2.append(this.f22895e);
        sb2.append(", locale=");
        sb2.append(this.f22896f);
        sb2.append(", translation=");
        sb2.append(this.f22897g);
        sb2.append(", logger=");
        sb2.append(this.f22898h);
        sb2.append(", isDiscreetUiEnabled=");
        return AbstractC3533l.l(sb2, this.f22899i, ")");
    }
}

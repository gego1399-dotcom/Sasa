package c9;

import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import d9.AbstractC2870b;
import d9.AbstractC2871c;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f23612e = new c(new b(DefaultColors.DISABLED, DefaultColors.ERROR, 4294967295L, DefaultColors.ACTION, DefaultColors.SUCCESS, DefaultColors.PRIMARY, DefaultColors.SECONDARY, DefaultColors.FORM_BORDER, DefaultColors.BORDER, DefaultColors.OUTLINE, 4294967295L, 4294967295L, DefaultColors.SCROLLED_CONTAINER), new m(AbstractC2871c.f41853a, AbstractC2871c.f41854b, AbstractC2871c.f41855c, AbstractC2871c.f41856d, AbstractC2871c.f41857e, AbstractC2871c.f41858f), AbstractC2870b.f41851a, AbstractC2870b.f41852b);

    /* renamed from: a, reason: collision with root package name */
    public final b f23613a;

    /* renamed from: b, reason: collision with root package name */
    public final m f23614b;

    /* renamed from: c, reason: collision with root package name */
    public final a f23615c;

    /* renamed from: d, reason: collision with root package name */
    public final a f23616d;

    public c(b bVar, m mVar, a borderFormRadius, a borderButtonRadius) {
        Intrinsics.d(borderFormRadius, "borderFormRadius");
        Intrinsics.d(borderButtonRadius, "borderButtonRadius");
        this.f23613a = bVar;
        this.f23614b = mVar;
        this.f23615c = borderFormRadius;
        this.f23616d = borderButtonRadius;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f23613a, cVar.f23613a) && Intrinsics.areEqual(this.f23614b, cVar.f23614b) && Intrinsics.areEqual(this.f23615c, cVar.f23615c) && Intrinsics.areEqual(this.f23616d, cVar.f23616d);
    }

    public final int hashCode() {
        return this.f23616d.hashCode() + ((this.f23615c.hashCode() + ((this.f23614b.hashCode() + (this.f23613a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DesignTokens(colorTokens=" + this.f23613a + ", fonts=" + this.f23614b + ", borderFormRadius=" + this.f23615c + ", borderButtonRadius=" + this.f23616d + ")";
    }
}

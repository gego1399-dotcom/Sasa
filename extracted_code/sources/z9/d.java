package Z9;

import P.Y;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import i1.InterfaceC3644G;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f19192g = 0;

    /* renamed from: a, reason: collision with root package name */
    public final f f19193a;

    /* renamed from: b, reason: collision with root package name */
    public final g f19194b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f19195c;

    /* renamed from: d, reason: collision with root package name */
    public final Y f19196d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3644G f19197e;

    /* renamed from: f, reason: collision with root package name */
    public final b f19198f;

    static {
        int i10 = BorderRadius.$stable;
    }

    public d(f fVar, g gVar, Integer num, Y y6, InterfaceC3644G interfaceC3644G, b containerStyle) {
        Intrinsics.d(containerStyle, "containerStyle");
        this.f19193a = fVar;
        this.f19194b = gVar;
        this.f19195c = num;
        this.f19196d = y6;
        this.f19197e = interfaceC3644G;
        this.f19198f = containerStyle;
    }

    public static d a(d dVar, f fVar) {
        g gVar = dVar.f19194b;
        Integer num = dVar.f19195c;
        Y y6 = dVar.f19196d;
        InterfaceC3644G interfaceC3644G = dVar.f19197e;
        b containerStyle = dVar.f19198f;
        Intrinsics.d(containerStyle, "containerStyle");
        return new d(fVar, gVar, num, y6, interfaceC3644G, containerStyle);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f19193a, dVar.f19193a) && Intrinsics.areEqual(this.f19194b, dVar.f19194b) && Intrinsics.areEqual(this.f19195c, dVar.f19195c) && Intrinsics.areEqual(this.f19196d, dVar.f19196d) && Intrinsics.areEqual(this.f19197e, dVar.f19197e) && Intrinsics.areEqual(this.f19198f, dVar.f19198f);
    }

    public final int hashCode() {
        int hashCode = this.f19193a.hashCode() * 31;
        g gVar = this.f19194b;
        int hashCode2 = (hashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        Integer num = this.f19195c;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Y y6 = this.f19196d;
        int hashCode4 = (hashCode3 + (y6 == null ? 0 : y6.hashCode())) * 31;
        InterfaceC3644G interfaceC3644G = this.f19197e;
        return this.f19198f.hashCode() + ((hashCode4 + (interfaceC3644G != null ? interfaceC3644G.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "InputComponentStyle(inputFieldStyle=" + this.f19193a + ", errorMessageStyle=" + this.f19194b + ", defaultTextMaxLength=" + this.f19195c + ", keyboardOptions=" + this.f19196d + ", visualTransformation=" + this.f19197e + ", containerStyle=" + this.f19198f + ")";
    }

    public /* synthetic */ d(f fVar, g gVar, Integer num, Y y6, b bVar, int i10) {
        this(fVar, gVar, (i10 & 4) != 0 ? null : num, y6, (InterfaceC3644G) null, (i10 & 32) != 0 ? new b(null, 15) : bVar);
    }
}

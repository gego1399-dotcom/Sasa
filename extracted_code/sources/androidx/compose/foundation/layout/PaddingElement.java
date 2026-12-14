package androidx.compose.foundation.layout;

import A.AbstractC0032a;
import I.a0;
import S0.AbstractC0863d0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import q1.i;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "LS0/d0;", "LI/a0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class PaddingElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f20722a;

    /* renamed from: b, reason: collision with root package name */
    public final float f20723b;

    /* renamed from: c, reason: collision with root package name */
    public final float f20724c;

    /* renamed from: d, reason: collision with root package name */
    public final float f20725d;

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f20726e;

    public PaddingElement(float f6, float f10, float f11, float f12, Function1 function1) {
        this.f20722a = f6;
        this.f20723b = f10;
        this.f20724c = f11;
        this.f20725d = f12;
        this.f20726e = function1;
        boolean z5 = true;
        boolean z6 = (f6 >= BitmapDescriptorFactory.HUE_RED || Float.isNaN(f6)) & (f10 >= BitmapDescriptorFactory.HUE_RED || Float.isNaN(f10)) & (f11 >= BitmapDescriptorFactory.HUE_RED || Float.isNaN(f11));
        if (f12 < BitmapDescriptorFactory.HUE_RED && !Float.isNaN(f12)) {
            z5 = false;
        }
        if (!z6 || !z5) {
            J.a.a("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && i.a(this.f20722a, paddingElement.f20722a) && i.a(this.f20723b, paddingElement.f20723b) && i.a(this.f20724c, paddingElement.f20724c) && i.a(this.f20725d, paddingElement.f20725d);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        a0 a0Var = new a0();
        a0Var.f6786o = this.f20722a;
        a0Var.f6787p = this.f20723b;
        a0Var.f6788q = this.f20724c;
        a0Var.f6789r = this.f20725d;
        a0Var.f6790s = true;
        return a0Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0032a.c(this.f20725d, AbstractC0032a.c(this.f20724c, AbstractC0032a.c(this.f20723b, Float.hashCode(this.f20722a) * 31, 31), 31), 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        a0 a0Var = (a0) abstractC4836q;
        a0Var.f6786o = this.f20722a;
        a0Var.f6787p = this.f20723b;
        a0Var.f6788q = this.f20724c;
        a0Var.f6789r = this.f20725d;
        a0Var.f6790s = true;
    }
}

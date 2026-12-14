package androidx.compose.foundation.layout;

import A.B;
import I.EnumC0480x;
import I.u0;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "LS0/d0;", "LI/u0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class WrapContentElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0480x f20736a;

    /* renamed from: b, reason: collision with root package name */
    public final Function2 f20737b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f20738c;

    public WrapContentElement(EnumC0480x enumC0480x, Function2 function2, Object obj) {
        this.f20736a = enumC0480x;
        this.f20737b = function2;
        this.f20738c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f20736a == wrapContentElement.f20736a && Intrinsics.areEqual(this.f20738c, wrapContentElement.f20738c);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        u0 u0Var = new u0();
        u0Var.f6902o = this.f20736a;
        u0Var.f6903p = this.f20737b;
        return u0Var;
    }

    public final int hashCode() {
        return this.f20738c.hashCode() + B.h(this.f20736a.hashCode() * 31, 31, false);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        u0 u0Var = (u0) abstractC4836q;
        u0Var.f6902o = this.f20736a;
        u0Var.f6903p = this.f20737b;
    }
}

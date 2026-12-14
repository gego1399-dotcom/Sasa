package androidx.compose.foundation.layout;

import A.AbstractC0032a;
import I.l0;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import q1.i;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/SizeElement;", "LS0/d0;", "LI/l0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class SizeElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f20728a;

    /* renamed from: b, reason: collision with root package name */
    public final float f20729b;

    /* renamed from: c, reason: collision with root package name */
    public final float f20730c;

    /* renamed from: d, reason: collision with root package name */
    public final float f20731d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f20732e;

    /* renamed from: f, reason: collision with root package name */
    public final Function1 f20733f;

    public SizeElement(float f6, float f10, float f11, float f12, boolean z5, Function1 function1) {
        this.f20728a = f6;
        this.f20729b = f10;
        this.f20730c = f11;
        this.f20731d = f12;
        this.f20732e = z5;
        this.f20733f = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return i.a(this.f20728a, sizeElement.f20728a) && i.a(this.f20729b, sizeElement.f20729b) && i.a(this.f20730c, sizeElement.f20730c) && i.a(this.f20731d, sizeElement.f20731d) && this.f20732e == sizeElement.f20732e;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        l0 l0Var = new l0();
        l0Var.f6836o = this.f20728a;
        l0Var.f6837p = this.f20729b;
        l0Var.f6838q = this.f20730c;
        l0Var.f6839r = this.f20731d;
        l0Var.f6840s = this.f20732e;
        return l0Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20732e) + AbstractC0032a.c(this.f20731d, AbstractC0032a.c(this.f20730c, AbstractC0032a.c(this.f20729b, Float.hashCode(this.f20728a) * 31, 31), 31), 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        l0 l0Var = (l0) abstractC4836q;
        l0Var.f6836o = this.f20728a;
        l0Var.f6837p = this.f20729b;
        l0Var.f6838q = this.f20730c;
        l0Var.f6839r = this.f20731d;
        l0Var.f6840s = this.f20732e;
    }

    public /* synthetic */ SizeElement(float f6, float f10, float f11, float f12, Function1 function1, int i10) {
        this((i10 & 1) != 0 ? Float.NaN : f6, (i10 & 2) != 0 ? Float.NaN : f10, (i10 & 4) != 0 ? Float.NaN : f11, (i10 & 8) != 0 ? Float.NaN : f12, true, function1);
    }
}

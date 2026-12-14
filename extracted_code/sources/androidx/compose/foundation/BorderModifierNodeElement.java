package androidx.compose.foundation;

import A0.Q;
import A0.T;
import D.C0247u;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import q1.i;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "LS0/d0;", "LD/u;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BorderModifierNodeElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f20666a;

    /* renamed from: b, reason: collision with root package name */
    public final T f20667b;

    /* renamed from: c, reason: collision with root package name */
    public final Q f20668c;

    public BorderModifierNodeElement(float f6, T t9, Q q5) {
        this.f20666a = f6;
        this.f20667b = t9;
        this.f20668c = q5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return i.a(this.f20666a, borderModifierNodeElement.f20666a) && Intrinsics.areEqual(this.f20667b, borderModifierNodeElement.f20667b) && Intrinsics.areEqual(this.f20668c, borderModifierNodeElement.f20668c);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new C0247u(this.f20666a, this.f20667b, this.f20668c);
    }

    public final int hashCode() {
        return this.f20668c.hashCode() + ((this.f20667b.hashCode() + (Float.hashCode(this.f20666a) * 31)) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        C0247u c0247u = (C0247u) abstractC4836q;
        float f6 = c0247u.f3009r;
        x0.b bVar = c0247u.u;
        float f10 = this.f20666a;
        if (!i.a(f6, f10)) {
            c0247u.f3009r = f10;
            bVar.K0();
        }
        T t9 = c0247u.f3010s;
        T t10 = this.f20667b;
        if (!Intrinsics.areEqual(t9, t10)) {
            c0247u.f3010s = t10;
            bVar.K0();
        }
        Q q5 = c0247u.f3011t;
        Q q10 = this.f20668c;
        if (Intrinsics.areEqual(q5, q10)) {
            return;
        }
        c0247u.f3011t = q10;
        bVar.K0();
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) i.b(this.f20666a)) + ", brush=" + this.f20667b + ", shape=" + this.f20668c + ')';
    }
}

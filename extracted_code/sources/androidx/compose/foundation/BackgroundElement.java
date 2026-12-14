package androidx.compose.foundation;

import A.AbstractC0032a;
import A0.C0076u;
import A0.Q;
import D.C0243p;
import S0.AbstractC0863d0;
import S0.AbstractC0882q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BackgroundElement;", "LS0/d0;", "LD/p;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class BackgroundElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f20662a;

    /* renamed from: b, reason: collision with root package name */
    public final float f20663b = 1.0f;

    /* renamed from: c, reason: collision with root package name */
    public final Q f20664c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f20665d;

    public BackgroundElement(long j10, Q q5, Function1 function1) {
        this.f20662a = j10;
        this.f20664c = q5;
        this.f20665d = function1;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && C0076u.c(this.f20662a, backgroundElement.f20662a) && Intrinsics.areEqual(null, null) && this.f20663b == backgroundElement.f20663b && Intrinsics.areEqual(this.f20664c, backgroundElement.f20664c);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        C0243p c0243p = new C0243p();
        c0243p.f2973o = this.f20662a;
        c0243p.f2974p = this.f20664c;
        c0243p.f2975q = 9205357640488583168L;
        return c0243p;
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return this.f20664c.hashCode() + AbstractC0032a.c(this.f20663b, Long.hashCode(this.f20662a) * 961, 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        C0243p c0243p = (C0243p) abstractC4836q;
        c0243p.f2973o = this.f20662a;
        c0243p.f2974p = this.f20664c;
        AbstractC0882q.i(c0243p);
    }
}

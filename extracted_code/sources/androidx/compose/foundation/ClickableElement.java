package androidx.compose.foundation;

import A.B;
import D.C0250x;
import D.b0;
import G.j;
import S0.AbstractC0863d0;
import a1.C1108h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ClickableElement;", "LS0/d0;", "LD/x;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class ClickableElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final j f20669a;

    /* renamed from: b, reason: collision with root package name */
    public final b0 f20670b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f20671c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f20672d;

    /* renamed from: e, reason: collision with root package name */
    public final String f20673e;

    /* renamed from: f, reason: collision with root package name */
    public final C1108h f20674f;

    /* renamed from: g, reason: collision with root package name */
    public final Function0 f20675g;

    public ClickableElement(j jVar, b0 b0Var, boolean z5, boolean z6, String str, C1108h c1108h, Function0 function0) {
        this.f20669a = jVar;
        this.f20670b = b0Var;
        this.f20671c = z5;
        this.f20672d = z6;
        this.f20673e = str;
        this.f20674f = c1108h;
        this.f20675g = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return Intrinsics.areEqual(this.f20669a, clickableElement.f20669a) && Intrinsics.areEqual(this.f20670b, clickableElement.f20670b) && this.f20671c == clickableElement.f20671c && this.f20672d == clickableElement.f20672d && Intrinsics.areEqual(this.f20673e, clickableElement.f20673e) && Intrinsics.areEqual(this.f20674f, clickableElement.f20674f) && this.f20675g == clickableElement.f20675g;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new C0250x(this.f20669a, this.f20670b, this.f20671c, this.f20672d, this.f20673e, this.f20674f, this.f20675g);
    }

    public final int hashCode() {
        j jVar = this.f20669a;
        int hashCode = (jVar != null ? jVar.hashCode() : 0) * 31;
        b0 b0Var = this.f20670b;
        int h6 = B.h(B.h((hashCode + (b0Var != null ? b0Var.hashCode() : 0)) * 31, 31, this.f20671c), 31, this.f20672d);
        String str = this.f20673e;
        int hashCode2 = (h6 + (str != null ? str.hashCode() : 0)) * 31;
        C1108h c1108h = this.f20674f;
        return this.f20675g.hashCode() + ((hashCode2 + (c1108h != null ? Integer.hashCode(c1108h.f19627a) : 0)) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((C0250x) abstractC4836q).W0(this.f20669a, this.f20670b, this.f20671c, this.f20672d, this.f20673e, this.f20674f, this.f20675g);
    }
}

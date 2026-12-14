package androidx.compose.foundation.text.input.internal;

import P.Z;
import S0.AbstractC0863d0;
import Y.b;
import Y.j;
import a0.C1067V;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifier;", "LS0/d0;", "LY/j;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final /* data */ class LegacyAdaptingPlatformTextInputModifier extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final b f20811a;

    /* renamed from: b, reason: collision with root package name */
    public final Z f20812b;

    /* renamed from: c, reason: collision with root package name */
    public final C1067V f20813c;

    public LegacyAdaptingPlatformTextInputModifier(b bVar, Z z5, C1067V c1067v) {
        this.f20811a = bVar;
        this.f20812b = z5;
        this.f20813c = c1067v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = (LegacyAdaptingPlatformTextInputModifier) obj;
        return Intrinsics.areEqual(this.f20811a, legacyAdaptingPlatformTextInputModifier.f20811a) && Intrinsics.areEqual(this.f20812b, legacyAdaptingPlatformTextInputModifier.f20812b) && Intrinsics.areEqual(this.f20813c, legacyAdaptingPlatformTextInputModifier.f20813c);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new j(this.f20811a, this.f20812b, this.f20813c);
    }

    public final int hashCode() {
        return this.f20813c.hashCode() + ((this.f20812b.hashCode() + (this.f20811a.hashCode() * 31)) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        j jVar = (j) abstractC4836q;
        if (jVar.n) {
            jVar.f18536o.d();
            jVar.f18536o.k(jVar);
        }
        b bVar = this.f20811a;
        jVar.f18536o = bVar;
        if (jVar.n) {
            if (bVar.f18513a != null) {
                H.b.c("Expected textInputModifierNode to be null");
            }
            bVar.f18513a = jVar;
        }
        jVar.f18537p = this.f20812b;
        jVar.f18538q = this.f20813c;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f20811a + ", legacyTextFieldState=" + this.f20812b + ", textFieldSelectionManager=" + this.f20813c + ')';
    }
}

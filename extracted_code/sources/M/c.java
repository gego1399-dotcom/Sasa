package M;

import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class c extends AbstractC4836q {

    /* renamed from: o, reason: collision with root package name */
    public b f9922o;

    @Override // t0.AbstractC4836q
    public final void C0() {
        b bVar = this.f9922o;
        if (bVar != null) {
            bVar.f9921a.m(this);
        }
        if (bVar != null) {
            bVar.f9921a.b(this);
        }
        this.f9922o = bVar;
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        b bVar = this.f9922o;
        if (bVar != null) {
            Intrinsics.b(bVar, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            bVar.f9921a.m(this);
        }
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}

package androidx.compose.ui.layout;

import Q0.X;
import S0.AbstractC0863d0;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/OnSizeChangedModifier;", "LS0/d0;", "LQ0/X;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class OnSizeChangedModifier extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f20925a;

    public OnSizeChangedModifier(Function1 function1) {
        this.f20925a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.f20925a == ((OnSizeChangedModifier) obj).f20925a;
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        X x10 = new X();
        x10.f12591o = this.f20925a;
        long j10 = LinearLayoutManager.INVALID_OFFSET;
        x10.f12592p = (j10 & 4294967295L) | (j10 << 32);
        return x10;
    }

    public final int hashCode() {
        return this.f20925a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        X x10 = (X) abstractC4836q;
        x10.f12591o = this.f20925a;
        long j10 = LinearLayoutManager.INVALID_OFFSET;
        x10.f12592p = (j10 & 4294967295L) | (j10 << 32);
    }
}

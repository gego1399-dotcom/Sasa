package androidx.compose.ui.input.pointer;

import M0.O;
import P.i0;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;", "LS0/d0;", "LM0/O;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SuspendPointerInputElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f20918a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f20919b;

    /* renamed from: c, reason: collision with root package name */
    public final PointerInputEventHandler f20920c;

    public SuspendPointerInputElement(Object obj, i0 i0Var, PointerInputEventHandler pointerInputEventHandler, int i10) {
        i0Var = (i10 & 2) != 0 ? null : i0Var;
        this.f20918a = obj;
        this.f20919b = i0Var;
        this.f20920c = pointerInputEventHandler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        return Intrinsics.areEqual(this.f20918a, suspendPointerInputElement.f20918a) && Intrinsics.areEqual(this.f20919b, suspendPointerInputElement.f20919b) && this.f20920c == suspendPointerInputElement.f20920c;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new O(this.f20918a, this.f20919b, this.f20920c);
    }

    public final int hashCode() {
        Object obj = this.f20918a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f20919b;
        return this.f20920c.hashCode() + ((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 961);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        O o3 = (O) abstractC4836q;
        Object obj = o3.f9964o;
        Object obj2 = this.f20918a;
        boolean z5 = !Intrinsics.areEqual(obj, obj2);
        o3.f9964o = obj2;
        Object obj3 = o3.f9965p;
        Object obj4 = this.f20919b;
        if (!Intrinsics.areEqual(obj3, obj4)) {
            z5 = true;
        }
        o3.f9965p = obj4;
        Class<?> cls = o3.f9966q.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.f20920c;
        if (cls == pointerInputEventHandler.getClass() ? z5 : true) {
            o3.M0();
        }
        o3.f9966q = pointerInputEventHandler;
    }
}

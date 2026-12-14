package kotlin.jvm.internal;

import java.util.Collections;
import java.util.List;
import kotlin.Unit;

/* loaded from: classes4.dex */
public final class B implements Rj.z {

    /* renamed from: a, reason: collision with root package name */
    public final Object f50886a;

    /* renamed from: b, reason: collision with root package name */
    public volatile List f50887b;

    public B(Object obj) {
        Rj.C c2 = Rj.C.f14558a;
        this.f50886a = obj;
    }

    public final void a(List upperBounds) {
        Intrinsics.d(upperBounds, "upperBounds");
        if (this.f50887b == null) {
            this.f50887b = upperBounds;
            return;
        }
        throw new IllegalStateException(("Upper bounds of type parameter '" + this + "' have already been initialized.").toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            return Intrinsics.areEqual(this.f50886a, ((B) obj).f50886a) && Intrinsics.areEqual("PluginConfigT", "PluginConfigT");
        }
        return false;
    }

    @Override // Rj.z
    public final String getName() {
        return "PluginConfigT";
    }

    @Override // Rj.z
    public final List getUpperBounds() {
        List list = this.f50887b;
        if (list != null) {
            return list;
        }
        x xVar = w.f50902a;
        List h6 = kotlin.collections.o.h(xVar.m(xVar.b(Object.class), Collections.EMPTY_LIST, true));
        this.f50887b = h6;
        return h6;
    }

    public final int hashCode() {
        Object obj = this.f50886a;
        return ((obj != null ? obj.hashCode() : 0) * 31) + 749883007;
    }

    public final String toString() {
        Rj.C c2 = Rj.C.f14558a;
        Unit unit = Unit.INSTANCE;
        return "PluginConfigT";
    }
}

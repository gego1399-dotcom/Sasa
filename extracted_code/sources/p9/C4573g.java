package p9;

import com.checkout.components.interfaces.model.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: p9.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4573g implements InterfaceC4576j {

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f53944a;

    public C4573g(ComponentName name) {
        Intrinsics.d(name, "name");
        this.f53944a = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4573g) && Intrinsics.areEqual(this.f53944a, ((C4573g) obj).f53944a);
    }

    public final int hashCode() {
        return this.f53944a.hashCode();
    }

    public final String toString() {
        return "Method(name=" + this.f53944a + ")";
    }
}

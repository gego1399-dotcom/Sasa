package Fi;

import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: Fi.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0385j implements B {

    /* renamed from: c, reason: collision with root package name */
    public static final C0385j f5228c = new C0385j();

    @Override // Mi.o
    public final Set d() {
        return kotlin.collections.u.f50854a;
    }

    @Override // Mi.o
    public final void e(Function2 function2) {
        AbstractC2205j0.p(this, function2);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof B) && ((B) obj).isEmpty();
    }

    @Override // Mi.o
    public final boolean f() {
        return true;
    }

    @Override // Mi.o
    public final boolean isEmpty() {
        return true;
    }

    public final String toString() {
        return "Parameters " + kotlin.collections.u.f50854a;
    }
}

package Fi;

import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Fi.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0384i implements InterfaceC0391p {

    /* renamed from: c, reason: collision with root package name */
    public static final C0384i f5227c = new C0384i();

    public final List a(String name) {
        Intrinsics.d(name, "name");
        return null;
    }

    @Override // Mi.o
    public final Set d() {
        return kotlin.collections.u.f50854a;
    }

    @Override // Mi.o
    public final void e(Function2 function2) {
        AbstractC2205j0.p(this, (B.F) function2);
    }

    @Override // Mi.o
    public final boolean f() {
        return true;
    }

    @Override // Mi.o
    public final boolean g() {
        a("Content-Encoding");
        return false;
    }

    @Override // Mi.o
    public final String get(String str) {
        a(str);
        return null;
    }

    public final String toString() {
        return "Headers " + kotlin.collections.u.f50854a;
    }
}

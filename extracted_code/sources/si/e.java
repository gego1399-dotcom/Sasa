package si;

import B.F;
import Fi.InterfaceC0391p;
import Gl.r;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e implements InterfaceC0391p {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f54905c;

    public e(r rVar) {
        this.f54905c = rVar;
    }

    public final List a(String name) {
        Intrinsics.d(name, "name");
        List w6 = this.f54905c.w(name);
        if (w6.isEmpty()) {
            return null;
        }
        return w6;
    }

    @Override // Mi.o
    public final Set d() {
        return this.f54905c.s().entrySet();
    }

    @Override // Mi.o
    public final void e(Function2 function2) {
        AbstractC2205j0.p(this, (F) function2);
    }

    @Override // Mi.o
    public final boolean f() {
        return true;
    }

    @Override // Mi.o
    public final boolean g() {
        return a("Content-Encoding") != null;
    }

    @Override // Mi.o
    public final String get(String str) {
        List a2 = a(str);
        if (a2 != null) {
            return (String) CollectionsKt.L(a2);
        }
        return null;
    }
}

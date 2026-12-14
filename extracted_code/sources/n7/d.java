package N7;

import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import kotlin.jvm.internal.Intrinsics;
import n7.InterfaceC4343a;
import n7.InterfaceC4344b;
import o7.C4490a;
import o7.C4491b;

/* loaded from: classes3.dex */
public final class d implements i0, InterfaceC4343a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4344b f10579a;

    /* renamed from: b, reason: collision with root package name */
    public C4490a f10580b;

    public d(InterfaceC4344b injector) {
        Intrinsics.d(injector, "injector");
        this.f10579a = injector;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        ((p7.a) this.f10579a).a(this);
        C4490a c4490a = this.f10580b;
        if (c4490a != null) {
            C4491b c4491b = ((C4490a) c4490a.get()).f53406b;
            return new c(c4491b.f53418i, (O7.g) c4491b.u.get());
        }
        Intrinsics.k("subComponentProvider");
        throw null;
    }
}

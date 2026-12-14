package N7;

import P9.m;
import V9.h;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import ca.C1599a;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.talabat.R;
import kotlin.jvm.internal.Intrinsics;
import n7.InterfaceC4343a;
import n7.InterfaceC4344b;
import o7.C4490a;
import o7.C4491b;

/* loaded from: classes3.dex */
public final class g implements i0, InterfaceC4343a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4344b f10591a;

    /* renamed from: b, reason: collision with root package name */
    public C4490a f10592b;

    public g(InterfaceC4344b injector) {
        Intrinsics.d(injector, "injector");
        this.f10591a = injector;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        ((p7.a) this.f10591a).a(this);
        if (!modelClass.isAssignableFrom(f.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class: ".concat(modelClass.getName()));
        }
        C4490a c4490a = this.f10592b;
        if (c4490a == null) {
            Intrinsics.k("subComponentProvider");
            throw null;
        }
        C4491b c4491b = ((C4490a) c4490a.get()).f53406b;
        DesignTokens designTokens = c4491b.f53410a;
        O8.a resourceProvider = (O8.a) c4491b.f53426s.get();
        Intrinsics.d(resourceProvider, "resourceProvider");
        return new f(C1599a.a(resourceProvider.a(R.string.cko_card_store_for_future_use_collect_consent), designTokens), new m(2), new h(), c4491b.f53410a, (O7.g) c4491b.u.get());
    }
}

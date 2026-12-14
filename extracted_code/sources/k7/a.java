package K7;

import O7.g;
import P9.m;
import V9.h;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import ca.C1599a;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import kotlin.jvm.internal.Intrinsics;
import n7.InterfaceC4343a;
import n7.InterfaceC4344b;
import o7.C4490a;
import o7.C4491b;

/* loaded from: classes3.dex */
public final class a implements i0, InterfaceC4343a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4344b f9090a;

    /* renamed from: b, reason: collision with root package name */
    public C4490a f9091b;

    public a(InterfaceC4344b injector) {
        Intrinsics.d(injector, "injector");
        this.f9090a = injector;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        ((p7.a) this.f9090a).a(this);
        C4490a c4490a = this.f9091b;
        if (c4490a == null) {
            Intrinsics.k("subComponentProvider");
            throw null;
        }
        C4491b c4491b = ((C4490a) c4490a.get()).f53406b;
        DesignTokens designTokens = c4491b.f53410a;
        Utils utils = Utils.INSTANCE;
        return new b(C1599a.h(null, utils.errorColor(designTokens), utils.footnoteFont(designTokens), null, null, null, 243), new m(2), new h(), (g) c4491b.u.get(), (O8.a) c4491b.f53426s.get(), c4491b.f53418i);
    }
}

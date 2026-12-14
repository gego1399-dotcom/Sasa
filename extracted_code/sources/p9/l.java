package P9;

import V3.AbstractC0990u;
import V3.L;
import com.checkout.components.interfaces.data.PrimitiveStateRepository;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0990u f12418a;

    /* renamed from: b, reason: collision with root package name */
    public final PrimitiveStateRepository f12419b;

    public l(com.checkout.components.rememberme.model.f defaultScreen, L navController, PrimitiveStateRepository screenRepository) {
        Intrinsics.d(defaultScreen, "defaultScreen");
        Intrinsics.d(navController, "navController");
        Intrinsics.d(screenRepository, "screenRepository");
        this.f12418a = navController;
        this.f12419b = screenRepository;
        screenRepository.update((PrimitiveStateRepository) defaultScreen);
    }

    public final void a(Object route) {
        Intrinsics.d(route, "route");
        B9.e eVar = new B9.e(21, this);
        AbstractC0990u abstractC0990u = this.f12418a;
        abstractC0990u.getClass();
        AbstractC0990u.k(abstractC0990u, route, com.bumptech.glide.c.H(eVar), 4);
        this.f12419b.update((PrimitiveStateRepository) route);
    }
}

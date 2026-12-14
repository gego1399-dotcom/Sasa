package K7;

import O7.g;
import P9.m;
import V9.h;
import Y9.d;
import aa.C1138d;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.checkout.components.rememberme.CheckoutRememberMe;
import dl.J;
import hh.C3598b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final C1138d f9092A;

    /* renamed from: B, reason: collision with root package name */
    public final d f9093B;

    /* renamed from: y, reason: collision with root package name */
    public final g f9094y;

    /* renamed from: z, reason: collision with root package name */
    public final CheckoutRememberMe f9095z;

    public b(Z9.g gVar, m mVar, h hVar, g paymentStateManager, O8.a resourceProvider, CheckoutRememberMe checkoutRememberMe) {
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        Intrinsics.d(resourceProvider, "resourceProvider");
        this.f9094y = paymentStateManager;
        this.f9095z = checkoutRememberMe;
        this.f9092A = (C1138d) mVar.a(gVar);
        this.f9093B = h.b(gVar);
        J.x(g0.e(this), null, null, new C3598b(this, null, 3), 3);
    }
}

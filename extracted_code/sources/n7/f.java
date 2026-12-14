package N7;

import P9.m;
import V9.h;
import aa.C1138d;
import androidx.lifecycle.f0;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import gl.l0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final C1138d f10586A;

    /* renamed from: B, reason: collision with root package name */
    public final Y9.d f10587B;

    /* renamed from: C, reason: collision with root package name */
    public final l0 f10588C;

    /* renamed from: y, reason: collision with root package name */
    public final DesignTokens f10589y;

    /* renamed from: z, reason: collision with root package name */
    public final O7.g f10590z;

    public f(Z9.g gVar, m mVar, h hVar, DesignTokens designTokens, O7.g paymentStateManager) {
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        this.f10589y = designTokens;
        this.f10590z = paymentStateManager;
        this.f10586A = (C1138d) mVar.a(gVar);
        this.f10587B = h.b(gVar);
        l0 l0Var = paymentStateManager.f11205v;
        this.f10588C = l0Var;
        l0Var.h(null, Boolean.FALSE);
    }

    @Override // androidx.lifecycle.f0
    public final void onCleared() {
        this.f10590z.f11205v.i(null);
        super.onCleared();
    }
}

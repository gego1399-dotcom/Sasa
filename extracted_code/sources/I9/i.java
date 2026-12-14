package I9;

import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import dl.J;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import v9.u;

/* loaded from: classes3.dex */
public final class i extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final O9.n f7669A;

    /* renamed from: B, reason: collision with root package name */
    public final PrimitiveSharedFlowRepository f7670B;

    /* renamed from: C, reason: collision with root package name */
    public final Function1 f7671C;

    /* renamed from: D, reason: collision with root package name */
    public final K8.a f7672D;

    /* renamed from: E, reason: collision with root package name */
    public final K8.c f7673E;

    /* renamed from: y, reason: collision with root package name */
    public final PrimitiveStateFlowRepository f7674y;

    /* renamed from: z, reason: collision with root package name */
    public final PrimitiveStateFlowRepository f7675z;

    public i(PrimitiveStateFlowRepository walletRepository, PrimitiveStateFlowRepository configRepository, O9.n mapJWTTokenToWallet, PrimitiveSharedFlowRepository screenEventNavigationRepository, Function1 function1, K8.a logDetails, K8.c logger) {
        Intrinsics.d(walletRepository, "walletRepository");
        Intrinsics.d(configRepository, "configRepository");
        Intrinsics.d(mapJWTTokenToWallet, "mapJWTTokenToWallet");
        Intrinsics.d(screenEventNavigationRepository, "screenEventNavigationRepository");
        Intrinsics.d(logDetails, "logDetails");
        Intrinsics.d(logger, "logger");
        this.f7674y = walletRepository;
        this.f7675z = configRepository;
        this.f7669A = mapJWTTokenToWallet;
        this.f7670B = screenEventNavigationRepository;
        this.f7671C = function1;
        this.f7672D = logDetails;
        this.f7673E = logger;
        J.x(g0.e(this), null, null, new u(this, null, 1), 3);
    }
}

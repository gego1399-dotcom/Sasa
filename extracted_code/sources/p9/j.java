package P9;

import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static volatile j f12411d;

    /* renamed from: a, reason: collision with root package name */
    public final PrimitiveStateFlowRepository f12412a;

    /* renamed from: b, reason: collision with root package name */
    public final PrimitiveSharedFlowRepository f12413b;

    /* renamed from: c, reason: collision with root package name */
    public Function0 f12414c;

    public j(PrimitiveStateFlowRepository configRepository, PrimitiveSharedFlowRepository screenEventNavigationRepository) {
        Intrinsics.d(configRepository, "configRepository");
        Intrinsics.d(screenEventNavigationRepository, "screenEventNavigationRepository");
        this.f12412a = configRepository;
        this.f12413b = screenEventNavigationRepository;
        f12411d = this;
    }
}

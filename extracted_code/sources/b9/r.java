package B9;

import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import da.C2878b;
import da.C2880d;
import kotlin.jvm.internal.Intrinsics;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class r implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1759a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4725d f1760b;

    /* renamed from: c, reason: collision with root package name */
    public final C4724c f1761c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4725d f1762d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC4725d f1763e;

    public /* synthetic */ r(Object obj, InterfaceC4725d interfaceC4725d, C4724c c4724c, InterfaceC4725d interfaceC4725d2, InterfaceC4725d interfaceC4725d3, int i10) {
        this.f1759a = i10;
        this.f1760b = interfaceC4725d;
        this.f1761c = c4724c;
        this.f1762d = interfaceC4725d2;
        this.f1763e = interfaceC4725d3;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f1759a) {
            case 0:
                F9.c cVar = (F9.c) this.f1761c.f54621a;
                O9.d createHintUseCase = (O9.d) this.f1760b.get();
                PrimitiveStateFlowRepository isAccountAvailableRepository = (PrimitiveStateFlowRepository) this.f1762d.get();
                CheckoutKMPRememberMe kmpRememberMe = (CheckoutKMPRememberMe) this.f1763e.get();
                Intrinsics.d(createHintUseCase, "createHintUseCase");
                Intrinsics.d(isAccountAvailableRepository, "isAccountAvailableRepository");
                Intrinsics.d(kmpRememberMe, "kmpRememberMe");
                return new O9.a(createHintUseCase, kmpRememberMe, isAccountAvailableRepository, cVar != null ? cVar.f5008e : true);
            case 1:
                CheckoutKMPRememberMe kmpRememberMe2 = (CheckoutKMPRememberMe) this.f1760b.get();
                F9.c cVar2 = (F9.c) this.f1761c.f54621a;
                O9.d createHintUseCase2 = (O9.d) this.f1762d.get();
                PrimitiveSharedFlowRepository screenEventNavigationRepository = (PrimitiveSharedFlowRepository) this.f1763e.get();
                Intrinsics.d(kmpRememberMe2, "kmpRememberMe");
                Intrinsics.d(createHintUseCase2, "createHintUseCase");
                Intrinsics.d(screenEventNavigationRepository, "screenEventNavigationRepository");
                return new O9.a(createHintUseCase2, kmpRememberMe2, screenEventNavigationRepository, cVar2 != null ? cVar2.f5008e : true);
            default:
                O8.a resourceProvider = (O8.a) this.f1760b.get();
                DesignTokens designTokens = (DesignTokens) this.f1761c.f54621a;
                C2878b countryPickerStyleUtils = (C2878b) this.f1762d.get();
                C2880d screenHeaderStyleUtils = (C2880d) this.f1763e.get();
                Intrinsics.d(resourceProvider, "resourceProvider");
                Intrinsics.d(countryPickerStyleUtils, "countryPickerStyleUtils");
                Intrinsics.d(screenHeaderStyleUtils, "screenHeaderStyleUtils");
                return new j7.b(resourceProvider, designTokens, countryPickerStyleUtils, screenHeaderStyleUtils);
        }
    }

    public r(Tc.e eVar, C4724c c4724c, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, InterfaceC4725d interfaceC4725d3) {
        this.f1759a = 0;
        this.f1761c = c4724c;
        this.f1760b = interfaceC4725d;
        this.f1762d = interfaceC4725d2;
        this.f1763e = interfaceC4725d3;
    }
}

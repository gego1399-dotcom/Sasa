package R9;

import a.AbstractC1046a;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.rememberme.model.GetWalletResponse;
import com.checkout.components.ui.model.CardScheme;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import z9.C5408e;

/* loaded from: classes3.dex */
public final class r implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final DiComponent f13918a;

    /* renamed from: b, reason: collision with root package name */
    public final Function2 f13919b;

    /* renamed from: c, reason: collision with root package name */
    public final Kj.o f13920c;

    /* renamed from: d, reason: collision with root package name */
    public final Function2 f13921d;

    /* renamed from: e, reason: collision with root package name */
    public final Function0 f13922e;

    /* renamed from: f, reason: collision with root package name */
    public final Function0 f13923f;

    public r(DiComponent di2, Function2 function2, Kj.o oVar, Function2 function22, Function0 function0, Function0 function02) {
        Intrinsics.d(di2, "di");
        this.f13918a = di2;
        this.f13919b = function2;
        this.f13920c = oVar;
        this.f13921d = function22;
        this.f13922e = function0;
        this.f13923f = function02;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Boolean bool;
        Intrinsics.d(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(q.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        DiComponent diComponent = this.f13918a;
        B9.c styleProvider = diComponent.styleProvider();
        F9.c config = diComponent.config();
        boolean booleanValue = (config == null || (bool = config.f5005b) == null) ? true : bool.booleanValue();
        DesignTokens designTokens = diComponent.designTokens();
        O8.a resourceProvider = diComponent.resourceProvider();
        PrimitiveStateFlowRepository<GetWalletResponse> walletRepository = diComponent.walletRepository();
        C5408e paymentStateRepository = diComponent.paymentStateRepository();
        V9.a buttonStyleToInternalStateMapper = diComponent.buttonStyleToInternalStateMapper();
        Z9.a from = (Z9.a) styleProvider.f1717y.getValue();
        buttonStyleToInternalStateMapper.getClass();
        Intrinsics.d(from, "from");
        Y9.d b7 = V9.h.b(from.f19178h);
        InterfaceC3475b0 j10 = androidx.compose.runtime.d.j(Boolean.FALSE);
        Y9.c cVar = new Y9.c(b7, j10);
        ((H0) j10).setValue(Boolean.TRUE);
        F9.h hVar = new F9.h(AbstractC1046a.h((Z9.g) styleProvider.f1685C.getValue(), diComponent), AbstractC1046a.h((Z9.g) styleProvider.f1705j.getValue(), diComponent), AbstractC1046a.h((Z9.g) styleProvider.f1716x.getValue(), diComponent), AbstractC1046a.h((Z9.g) styleProvider.m.getValue(), diComponent), new W9.a(diComponent.buttonStyleToInternalStyleMapper().a((Z9.a) styleProvider.f1717y.getValue()), cVar), (Z9.c) styleProvider.f1718z.getValue(), AbstractC1046a.h((Z9.g) styleProvider.f1683A.getValue(), diComponent), AbstractC1046a.h((Z9.g) styleProvider.f1684B.getValue(), diComponent), AbstractC1046a.h((Z9.g) styleProvider.f1686D.getValue(), diComponent), AbstractC1046a.h((Z9.g) styleProvider.f1687E.getValue(), diComponent), (Z9.c) styleProvider.f1689G.getValue());
        O9.e logoutUseCase = diComponent.logoutUseCase();
        List<CardScheme> supportedSchemes = diComponent.supportedSchemes();
        PrimitiveStateFlowRepository<F9.i> walletScreenViewStateRepository = diComponent.walletScreenViewStateRepository();
        F9.b rememberMeCallback = diComponent.rememberMeCallback();
        N9.a rmStateManager = diComponent.rmStateManager();
        return new q(designTokens, diComponent.savedCardCvvComponents(), resourceProvider, walletRepository, hVar, this.f13921d, paymentStateRepository, logoutUseCase, supportedSchemes, diComponent.supportedTypes(), booleanValue, walletScreenViewStateRepository, diComponent.cardMetadataRepository(), rememberMeCallback, this.f13919b, rmStateManager, new b(diComponent.networkScope(), diComponent.jwtTokenRepository(), this.f13920c, this.f13922e, diComponent.submitSavedCardUseCase(), diComponent.walletScreenViewStateRepository(), diComponent.paymentStateRepository(), diComponent.rememberMeCallback()), diComponent.screenEventNavigationRepository(), this.f13923f);
    }
}

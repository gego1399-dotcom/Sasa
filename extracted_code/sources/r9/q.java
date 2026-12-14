package R9;

import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateRepository;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.paymentmethods.core.savedcard.model.SchemeImageStyle;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;
import dl.AbstractC3026C;
import dl.J;
import dl.W;
import gl.C3434V;
import gl.j0;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p9.C4567a;
import z9.C5408e;

/* loaded from: classes3.dex */
public final class q extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final PrimitiveStateFlowRepository f13897A;

    /* renamed from: B, reason: collision with root package name */
    public final F9.h f13898B;

    /* renamed from: C, reason: collision with root package name */
    public final Function2 f13899C;

    /* renamed from: D, reason: collision with root package name */
    public final O9.e f13900D;

    /* renamed from: E, reason: collision with root package name */
    public final Calendar f13901E;

    /* renamed from: F, reason: collision with root package name */
    public final List f13902F;

    /* renamed from: G, reason: collision with root package name */
    public final List f13903G;

    /* renamed from: H, reason: collision with root package name */
    public final boolean f13904H;

    /* renamed from: I, reason: collision with root package name */
    public final PrimitiveStateFlowRepository f13905I;

    /* renamed from: J, reason: collision with root package name */
    public final PrimitiveStateRepository f13906J;

    /* renamed from: K, reason: collision with root package name */
    public final F9.b f13907K;

    /* renamed from: L, reason: collision with root package name */
    public final N9.a f13908L;

    /* renamed from: M, reason: collision with root package name */
    public final b f13909M;

    /* renamed from: N, reason: collision with root package name */
    public final PrimitiveSharedFlowRepository f13910N;

    /* renamed from: O, reason: collision with root package name */
    public final Function0 f13911O;

    /* renamed from: P, reason: collision with root package name */
    public final AbstractC3026C f13912P;

    /* renamed from: Q, reason: collision with root package name */
    public final j0 f13913Q;

    /* renamed from: R, reason: collision with root package name */
    public final C3434V f13914R;

    /* renamed from: S, reason: collision with root package name */
    public final SavedCardRowItem f13915S;

    /* renamed from: y, reason: collision with root package name */
    public final C4567a f13916y;

    /* renamed from: z, reason: collision with root package name */
    public final O8.a f13917z;

    public q(DesignTokens designTokens, C4567a cvvComponents, O8.a resourceProvider, PrimitiveStateFlowRepository walletRepository, F9.h hVar, Function2 function2, C5408e paymentStateRepository, O9.e logoutUseCase, List supportedSchemes, List supportedTypes, boolean z5, PrimitiveStateFlowRepository stateRepository, PrimitiveStateRepository cardMetadataRepository, F9.b bVar, Function2 function22, N9.a rmStateManager, b bVar2, PrimitiveSharedFlowRepository screenEventNavigationRepository, Function0 function0) {
        C4061e c4061e = W.f42970a;
        el.c mainDispatcher = il.o.f47249a;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        ExecutorC4060d ioDispatcher = ExecutorC4060d.f50774b;
        Intrinsics.d(cvvComponents, "cvvComponents");
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(walletRepository, "walletRepository");
        Intrinsics.d(paymentStateRepository, "paymentStateRepository");
        Intrinsics.d(logoutUseCase, "logoutUseCase");
        Intrinsics.d(mainDispatcher, "mainDispatcher");
        Intrinsics.d(supportedSchemes, "supportedSchemes");
        Intrinsics.d(supportedTypes, "supportedTypes");
        Intrinsics.d(stateRepository, "stateRepository");
        Intrinsics.d(cardMetadataRepository, "cardMetadataRepository");
        Intrinsics.d(rmStateManager, "rmStateManager");
        Intrinsics.d(screenEventNavigationRepository, "screenEventNavigationRepository");
        Intrinsics.d(ioDispatcher, "ioDispatcher");
        this.f13916y = cvvComponents;
        this.f13917z = resourceProvider;
        this.f13897A = walletRepository;
        this.f13898B = hVar;
        this.f13899C = function2;
        this.f13900D = logoutUseCase;
        this.f13901E = calendar;
        this.f13902F = supportedSchemes;
        this.f13903G = supportedTypes;
        this.f13904H = z5;
        this.f13905I = stateRepository;
        this.f13906J = cardMetadataRepository;
        this.f13907K = bVar;
        this.f13908L = rmStateManager;
        this.f13909M = bVar2;
        this.f13910N = screenEventNavigationRepository;
        this.f13911O = function0;
        this.f13912P = ioDispatcher;
        this.f13913Q = stateRepository.getFlow();
        this.f13914R = paymentStateRepository.f59076b;
        Continuation continuation = null;
        SchemeImageStyle schemeImageStyle = new SchemeImageStyle(new Z9.c(Integer.valueOf(R.drawable.cko_ic_card), Long.valueOf(Utils.INSTANCE.primaryColor(designTokens)), null, null, null, 252), null, 2, null);
        W9.p pVar = hVar.f5039g;
        W9.p pVar2 = hVar.f5040h;
        W9.p pVar3 = hVar.f5041i;
        int i10 = 1;
        this.f13915S = new SavedCardRowItem("ADD_CARD_ITEM_ID", null, schemeImageStyle, false, true, false, pVar, pVar2, W9.p.a(pVar3, null, Y9.d.a(pVar3.f17849b, androidx.compose.runtime.d.j(resourceProvider.a(R.string.cko_remember_me_card))), 1), hVar.f5043k, hVar.f5042j, new c(this, i10), false, function22, 2, null);
        J.x(g0.e(this), mainDispatcher, null, new v9.m(this, continuation, i10), 2);
        J.x(g0.e(this), null, null, new v9.m(this, continuation, 4), 3);
        J.x(g0.e(this), mainDispatcher, null, new v9.m(this, continuation, 5), 2);
        J.x(g0.e(this), null, null, new v9.m(this, continuation, 0), 3);
    }
}

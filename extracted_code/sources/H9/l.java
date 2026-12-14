package H9;

import O9.o;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.checkout.components.rememberme.model.authentication.CreateChallengeResponse;
import com.google.android.recaptcha.internal.C2565v3;
import dl.AbstractC3026C;
import dl.E0;
import dl.J;
import dl.W;
import gl.C3434V;
import gl.a0;
import gl.l0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import z9.C5407d;
import z9.InterfaceC5404a;
import z9.InterfaceC5406c;

/* loaded from: classes3.dex */
public final class l extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final InterfaceC5404a f6269A;

    /* renamed from: B, reason: collision with root package name */
    public final O9.b f6270B;

    /* renamed from: C, reason: collision with root package name */
    public final B9.e f6271C;

    /* renamed from: D, reason: collision with root package name */
    public final K8.c f6272D;

    /* renamed from: E, reason: collision with root package name */
    public final AbstractC3026C f6273E;

    /* renamed from: F, reason: collision with root package name */
    public final AbstractC3026C f6274F;

    /* renamed from: G, reason: collision with root package name */
    public final AbstractC3026C f6275G;

    /* renamed from: H, reason: collision with root package name */
    public E0 f6276H;

    /* renamed from: I, reason: collision with root package name */
    public E0 f6277I;

    /* renamed from: J, reason: collision with root package name */
    public E0 f6278J;

    /* renamed from: K, reason: collision with root package name */
    public final l0 f6279K;

    /* renamed from: L, reason: collision with root package name */
    public final C3434V f6280L;

    /* renamed from: y, reason: collision with root package name */
    public final InterfaceC5406c f6281y;

    /* renamed from: z, reason: collision with root package name */
    public final o f6282z;

    public l(InterfaceC5406c challengeRepository, o respondChallengeUseCase, InterfaceC5404a interfaceC5404a, O9.b createHintChallengeUseCase, B9.e eVar, K8.c logger) {
        C4061e c4061e = W.f42970a;
        el.c mainDispatcher = il.o.f47249a;
        ExecutorC4060d networkDispatcher = ExecutorC4060d.f50774b;
        C4061e defaultDispatcher = W.f42970a;
        Intrinsics.d(challengeRepository, "challengeRepository");
        Intrinsics.d(respondChallengeUseCase, "respondChallengeUseCase");
        Intrinsics.d(createHintChallengeUseCase, "createHintChallengeUseCase");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(mainDispatcher, "mainDispatcher");
        Intrinsics.d(networkDispatcher, "networkDispatcher");
        Intrinsics.d(defaultDispatcher, "defaultDispatcher");
        this.f6281y = challengeRepository;
        this.f6282z = respondChallengeUseCase;
        this.f6269A = interfaceC5404a;
        this.f6270B = createHintChallengeUseCase;
        this.f6271C = eVar;
        this.f6272D = logger;
        this.f6273E = mainDispatcher;
        this.f6274F = networkDispatcher;
        this.f6275G = defaultDispatcher;
        l0 c2 = a0.c(new G9.g());
        this.f6279K = c2;
        this.f6280L = new C3434V(c2);
    }

    public final void a(Q9.a aVar) {
        while (true) {
            l0 l0Var = this.f6279K;
            Object value = l0Var.getValue();
            Q9.a aVar2 = aVar;
            if (l0Var.h(value, G9.g.a((G9.g) value, null, false, aVar2, 0, 11))) {
                return;
            } else {
                aVar = aVar2;
            }
        }
    }

    public final void b(Q9.b error) {
        Intrinsics.d(error, "error");
        Q9.a aVar = error.f12801a;
        int ordinal = aVar.ordinal();
        String str = aVar.f12800a;
        if (ordinal == 0) {
            K8.c.c(this.f6272D, "Respond challenge request failed", "REMEMBER_ME_RESPOND_CHALLENGE_FAILED", str, null, 24);
            return;
        }
        if (ordinal == 1) {
            a(aVar);
            return;
        }
        if (ordinal == 2) {
            a(aVar);
            return;
        }
        if (ordinal != 3) {
            if (ordinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            K8.c.c(this.f6272D, "Respond challenge request failed", "REMEMBER_ME_RESPOND_CHALLENGE_FAILED", str, null, 24);
        } else {
            String message = error.getMessage();
            K8.c.c(this.f6272D, "Respond challenge request failed", "REMEMBER_ME_RESPOND_CHALLENGE_FAILED", message == null ? str : message, null, 24);
            a(aVar);
        }
    }

    public final void x() {
        List list = ((G9.g) this.f6280L.f45566a.getValue()).f5705a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (intValue < 0 || intValue >= 10) {
                    return;
                }
            }
        }
        CreateChallengeResponse createChallengeResponse = (CreateChallengeResponse) ((C5407d) this.f6281y).f59072b.f45566a.getValue();
        if (createChallengeResponse != null) {
            String str = createChallengeResponse.f26409a;
            Continuation continuation = null;
            String str2 = !StringsKt.G1(str) ? str : null;
            if (str2 != null) {
                J.x(g0.e(this), null, null, new C2565v3(this, str2, list, continuation, 19), 3);
                return;
            }
        }
        Q9.a aVar = Q9.a.f12798f;
        K8.c.c(this.f6272D, "Respond challenge request failed", "REMEMBER_ME_RESPOND_CHALLENGE_FAILED", "An unknown error occurred. Please try again later.", null, 24);
        a(aVar);
    }
}

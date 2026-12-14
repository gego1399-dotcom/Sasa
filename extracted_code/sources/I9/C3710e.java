package i9;

import L.E;
import U8.f;
import androidx.lifecycle.g0;
import com.google.android.recaptcha.internal.C2565v3;
import d9.AbstractC2869a;
import d9.C2875g;
import d9.EnumC2872d;
import dl.AbstractC3026C;
import dl.E0;
import dl.J;
import dl.W;
import gl.a0;
import gl.l0;
import hh.C3598b;
import il.o;
import java.util.List;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i9.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3710e extends X8.a {

    /* renamed from: A, reason: collision with root package name */
    public final T8.a f47005A;

    /* renamed from: B, reason: collision with root package name */
    public final U8.b f47006B;

    /* renamed from: C, reason: collision with root package name */
    public final Function1 f47007C;

    /* renamed from: D, reason: collision with root package name */
    public final Y8.b f47008D;

    /* renamed from: E, reason: collision with root package name */
    public final AbstractC3026C f47009E;

    /* renamed from: F, reason: collision with root package name */
    public final AbstractC3026C f47010F;

    /* renamed from: G, reason: collision with root package name */
    public E0 f47011G;

    /* renamed from: H, reason: collision with root package name */
    public E0 f47012H;

    /* renamed from: I, reason: collision with root package name */
    public final l0 f47013I;

    /* renamed from: y, reason: collision with root package name */
    public final T8.b f47014y;

    /* renamed from: z, reason: collision with root package name */
    public final f f47015z;

    public C3710e(T8.b bVar, f fVar, T8.a aVar, U8.b bVar2, Function1 function1, Y8.b bVar3) {
        C4061e c4061e = W.f42970a;
        el.c mainDispatcher = o.f47249a;
        ExecutorC4060d networkDispatcher = ExecutorC4060d.f50774b;
        Intrinsics.d(mainDispatcher, "mainDispatcher");
        Intrinsics.d(networkDispatcher, "networkDispatcher");
        this.f47014y = bVar;
        this.f47015z = fVar;
        this.f47005A = aVar;
        this.f47006B = bVar2;
        this.f47007C = function1;
        this.f47008D = bVar3;
        this.f47009E = mainDispatcher;
        this.f47010F = networkDispatcher;
        Continuation continuation = null;
        this.f47013I = a0.c(new Z8.d(AbstractC2869a.f41850a, false, null, 60));
        int i10 = 2;
        J.x(g0.e(this), null, null, new C3598b(this, continuation, i10), 3);
        E0 e02 = this.f47011G;
        if (e02 != null) {
            e02.b(null);
        }
        this.f47011G = J.x(g0.e(this), mainDispatcher, null, new E(this, continuation, i10), 2);
    }

    public final void A(EnumC2872d enumC2872d) {
        while (true) {
            l0 l0Var = this.f47013I;
            Object value = l0Var.getValue();
            EnumC2872d enumC2872d2 = enumC2872d;
            if (l0Var.h(value, Z8.d.a((Z8.d) value, null, false, enumC2872d2, 0, 11))) {
                return;
            } else {
                enumC2872d = enumC2872d2;
            }
        }
    }

    public final l0 x() {
        return this.f47013I;
    }

    public final void y(C2875g error) {
        Intrinsics.d(error, "error");
        EnumC2872d enumC2872d = error.f41868a;
        int ordinal = enumC2872d.ordinal();
        String str = enumC2872d.f41865a;
        Y8.b bVar = this.f47008D;
        if (ordinal == 0) {
            bVar.b("Respond challenge request failed", "REMEMBER_ME_RESPOND_CHALLENGE_FAILED", str, null);
            return;
        }
        if (ordinal == 1) {
            A(enumC2872d);
            return;
        }
        if (ordinal == 2) {
            A(enumC2872d);
            return;
        }
        if (ordinal != 3) {
            if (ordinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            bVar.b("Respond challenge request failed", "REMEMBER_ME_RESPOND_CHALLENGE_FAILED", str, null);
        } else {
            String message = error.getMessage();
            if (message != null) {
                str = message;
            }
            bVar.b("Respond challenge request failed", "REMEMBER_ME_RESPOND_CHALLENGE_FAILED", str, null);
            A(enumC2872d);
        }
    }

    public final void z() {
        String str;
        List list = ((Z8.d) x().getValue()).f19166a;
        R8.f fVar = (R8.f) this.f47014y.f15676b.f45566a.getValue();
        if (fVar == null || (str = fVar.f13792a) == null) {
            return;
        }
        J.x(g0.e(this), null, null, new C2565v3(this, str, list, null, 12), 3);
    }
}

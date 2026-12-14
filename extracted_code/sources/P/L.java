package P;

import B.C0136g;
import D.C0229b;
import a0.C1067V;
import com.checkout.components.insight.data.dto.ErrorDetails;
import com.checkout.components.interfaces.insight.LogLevel;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.E3;
import com.google.android.recaptcha.internal.L6;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class L extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f11672j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f11673k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f11674l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L(Object obj, Object obj2, Object obj3, Continuation continuation, int i10) {
        super(2, continuation);
        this.f11672j = i10;
        this.f11674l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f11672j) {
            case 0:
                L l10 = new L((M0.A) this.f11674l, (i0) this.m, (C1067V) this.n, continuation, 0);
                l10.f11673k = obj;
                return l10;
            case 1:
                L l11 = new L((L6) this.f11674l, (String) this.m, (String) this.n, continuation, 1);
                l11.f11673k = obj;
                return l11;
            default:
                return new L((C4910c) this.f11673k, (LogLevel) this.m, (String) this.f11674l, (ErrorDetails) this.n, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11672j) {
            case 0:
                return ((L) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((L) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((L) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f11672j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                dl.G g8 = (dl.G) this.f11673k;
                dl.H h6 = dl.H.f42935d;
                M0.A a2 = (M0.A) this.f11674l;
                Continuation continuation = null;
                dl.J.x(g8, null, h6, new K(a2, (i0) this.m, continuation, 0), 1);
                dl.J.x(g8, null, h6, new C0229b(a2, (C1067V) this.n, continuation, 9), 1);
                break;
            case 1:
                ResultKt.a(obj);
                C2584x4 c2584x4 = (C2584x4) this.f11673k;
                L6 l62 = (L6) this.f11674l;
                String str = (String) this.m;
                dl.J.x(((E3) l62.f31834f).f31632b, null, null, new C0136g(c2584x4, l62, str, (String) this.n, new D0.a(l62, str, null, null), null, 6), 3);
                break;
            default:
                ResultKt.a(obj);
                C4910c c4910c = (C4910c) this.f11673k;
                dl.J.x(c4910c.f55401h, null, null, new com.shakebugs.shake.internal.V(c4910c, c4910c.f((LogLevel) this.m, (String) this.f11674l, (ErrorDetails) this.n), null, 23), 3);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(C4910c c4910c, LogLevel logLevel, String str, ErrorDetails errorDetails, Continuation continuation) {
        super(2, continuation);
        this.f11672j = 2;
        this.f11673k = c4910c;
        this.f11674l = str;
        this.m = logLevel;
        this.n = errorDetails;
    }
}

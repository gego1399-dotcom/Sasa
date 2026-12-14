package androidx.room;

import P.q0;
import android.content.Context;
import b2.InterfaceC1445h;
import f2.C3255e;
import gi.AbstractC3381D;
import gi.C3380C;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class G extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f22375j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f22376k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f22377l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(H h6, boolean z5, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.m = h6;
        this.f22377l = z5;
        this.n = strArr;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f22375j) {
            case 0:
                return new G((H) this.m, this.f22377l, (String[]) this.n, continuation);
            default:
                return new G((String) this.m, (C3380C) this.n, this.f22377l, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f22375j) {
        }
        return ((G) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C1420z c1420z;
        switch (this.f22375j) {
            case 0:
                H h6 = (H) this.m;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f22376k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    c1420z = h6.connectionManager;
                    Continuation continuation = null;
                    if (c1420z == null) {
                        Intrinsics.k("connectionManager");
                        throw null;
                    }
                    q0 q0Var = new q0(h6, this.f22377l, (String[]) this.n, continuation, 1);
                    this.f22376k = 1;
                    if (c1420z.f22525f.V(false, q0Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f22376k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    C3255e w6 = za.f.w((String) this.m);
                    Context context = ((C3380C) this.n).f45373a;
                    if (context == null) {
                        Intrinsics.k("context");
                        throw null;
                    }
                    InterfaceC1445h a2 = AbstractC3381D.a(context);
                    gi.y yVar = new gi.y(w6, this.f22377l, null);
                    this.f22376k = 1;
                    if (A2.k.o(a2, yVar, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(String str, C3380C c3380c, boolean z5, Continuation continuation) {
        super(2, continuation);
        this.m = str;
        this.n = c3380c;
        this.f22377l = z5;
    }
}

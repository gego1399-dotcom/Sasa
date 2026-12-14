package f0;

import F.C0337i;
import Fi.AbstractC0381f;
import Fi.C0382g;
import io.ktor.utils.io.InterfaceC3796t;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import oi.C4526b;
import pi.C4595f;
import ui.AbstractC4966i;
import ui.C4963f;
import ui.C4964g;

/* renamed from: f0.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3243k extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f44353j;

    /* renamed from: k, reason: collision with root package name */
    public int f44354k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f44355l;
    public /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3243k(int i10, Continuation continuation, int i11) {
        super(i10, continuation);
        this.f44353j = i11;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f44353j) {
            case 0:
                return new C3243k((C3244l) this.f44355l, (A.F) this.m, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
            case 1:
                C3243k c3243k = new C3243k((C4526b) this.m, (Continuation) obj3, 1);
                c3243k.f44355l = (Pi.f) obj;
                return c3243k.invokeSuspend(Unit.INSTANCE);
            case 2:
                C3243k c3243k2 = new C3243k(3, (Continuation) obj3, 2);
                c3243k2.f44355l = (Pi.f) obj;
                c3243k2.m = obj2;
                return c3243k2.invokeSuspend(Unit.INSTANCE);
            case 3:
                C3243k c3243k3 = new C3243k(3, (Continuation) obj3, 3);
                c3243k3.f44355l = (Pi.f) obj;
                c3243k3.m = (Ci.d) obj2;
                return c3243k3.invokeSuspend(Unit.INSTANCE);
            case 4:
                C3243k c3243k4 = new C3243k((Function2) this.m, (Continuation) obj3, 4);
                c3243k4.f44355l = (Pi.f) obj;
                return c3243k4.invokeSuspend(Unit.INSTANCE);
            default:
                C3243k c3243k5 = new C3243k((Kj.p) this.m, (Continuation) obj3, 5);
                c3243k5.f44355l = (Pi.f) obj;
                return c3243k5.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [Pi.f] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Ii.e c4964g;
        Pi.f fVar;
        C3243k c3243k;
        switch (this.f44353j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f44354k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    C0337i c0337i = ((C3244l) this.f44355l).f44356a;
                    A.F f6 = (A.F) this.m;
                    this.f44354k = 1;
                    if (f6.invoke(c0337i, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                ?? r12 = this.f44354k;
                try {
                    if (r12 == 0) {
                        ResultKt.a(obj);
                        Pi.f fVar2 = (Pi.f) this.f44355l;
                        this.f44355l = fVar2;
                        this.f44354k = 1;
                        obj = fVar2.c(this);
                        r12 = fVar2;
                        if (obj == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    } else {
                        if (r12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Pi.f fVar3 = (Pi.f) this.f44355l;
                        ResultKt.a(obj);
                        r12 = fVar3;
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    Ei.a aVar = ((C4526b) this.m).f53549i;
                    ((C4595f) r12.f12471a).d();
                    aVar.getClass();
                    A.B.u(aVar.f4291a.a(Di.a.f3566d));
                    throw th2;
                }
            case 2:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f44354k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar4 = (Pi.f) this.f44355l;
                    Object body = this.m;
                    Object obj2 = fVar4.f12471a;
                    Fi.q qVar = ((Bi.c) obj2).f2039c;
                    List list = Fi.t.f5242a;
                    if (qVar.A2("Accept") == null) {
                        ((Bi.c) obj2).f2039c.w2("Accept", "*/*");
                    }
                    C0382g o3 = jc.g.o((Bi.c) obj2);
                    if (body instanceof String) {
                        String str = (String) body;
                        if (o3 == null) {
                            o3 = AbstractC0381f.f5222a;
                        }
                        c4964g = new Ii.f(str, o3);
                    } else if (body instanceof byte[]) {
                        c4964g = new C4963f(o3, body);
                    } else if (body instanceof InterfaceC3796t) {
                        c4964g = new C4964g(fVar4, o3, body);
                    } else if (body instanceof Ii.e) {
                        c4964g = (Ii.e) body;
                    } else {
                        Bi.c context = (Bi.c) obj2;
                        Intrinsics.d(context, "context");
                        Intrinsics.d(body, "body");
                        c4964g = body instanceof InputStream ? new C4964g(context, o3, body) : null;
                    }
                    if ((c4964g != null ? c4964g.b() : null) != null) {
                        Bi.c cVar = (Bi.c) obj2;
                        ((Map) cVar.f2039c.f1059a).remove("Content-Type");
                        AbstractC4966i.f55910a.r("Transformed with default transformers request body for " + cVar.f2037a + " from " + kotlin.jvm.internal.w.f50902a.b(body.getClass()));
                        this.f44355l = null;
                        this.f44354k = 1;
                        if (fVar4.d(c4964g, this) == coroutine_suspended3) {
                            return coroutine_suspended3;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 3:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f44354k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar5 = (Pi.f) this.f44355l;
                    Ci.d dVar = (Ci.d) this.m;
                    Qi.a aVar2 = dVar.f2750a;
                    Object obj3 = dVar.f2751b;
                    if (!(obj3 instanceof InterfaceC3796t)) {
                        return Unit.INSTANCE;
                    }
                    if (Intrinsics.areEqual(aVar2.f12948a, kotlin.jvm.internal.w.f50902a.b(InputStream.class))) {
                        Ci.d dVar2 = new Ci.d(aVar2, new Ti.a(4, new Ti.a(0, (InterfaceC3796t) obj3)));
                        this.f44355l = null;
                        this.f44354k = 1;
                        if (fVar5.d(dVar2, this) == coroutine_suspended4) {
                            return coroutine_suspended4;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 4:
                Object coroutine_suspended5 = Bj.h.getCOROUTINE_SUSPENDED();
                int i13 = this.f44354k;
                if (i13 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar6 = (Pi.f) this.f44355l;
                    Function2 function2 = (Function2) this.m;
                    Object obj4 = fVar6.f12471a;
                    this.f44354k = 1;
                    if (function2.invoke(obj4, this) == coroutine_suspended5) {
                        return coroutine_suspended5;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended6 = Bj.h.getCOROUTINE_SUSPENDED();
                int i14 = this.f44354k;
                if (i14 == 0) {
                    ResultKt.a(obj);
                    fVar = (Pi.f) this.f44355l;
                    Kj.p pVar = (Kj.p) this.m;
                    vi.h hVar = new vi.h();
                    Object obj5 = fVar.f12471a;
                    Object b7 = fVar.b();
                    Qi.a aVar3 = (Qi.a) ((Bi.c) fVar.f12471a).f2042f.e(Bi.h.f2068a);
                    this.f44355l = fVar;
                    this.f44354k = 1;
                    c3243k = this;
                    obj = pVar.k(hVar, obj5, b7, aVar3, c3243k);
                    if (obj == coroutine_suspended6) {
                        return coroutine_suspended6;
                    }
                } else {
                    if (i14 != 1) {
                        if (i14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    fVar = (Pi.f) this.f44355l;
                    ResultKt.a(obj);
                    c3243k = this;
                }
                Ii.e eVar = (Ii.e) obj;
                if (eVar != null) {
                    c3243k.f44355l = null;
                    c3243k.f44354k = 2;
                    if (fVar.d(eVar, this) == coroutine_suspended6) {
                        return coroutine_suspended6;
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3243k(C3244l c3244l, A.F f6, Continuation continuation) {
        super(3, continuation);
        this.f44353j = 0;
        this.f44355l = c3244l;
        this.m = f6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3243k(Object obj, Continuation continuation, int i10) {
        super(3, continuation);
        this.f44353j = i10;
        this.m = obj;
    }
}

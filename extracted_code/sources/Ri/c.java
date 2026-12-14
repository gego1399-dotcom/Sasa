package ri;

import Fi.I;
import Fi.M;
import Fi.r;
import Fi.t;
import Fi.v;
import Kj.n;
import Rj.InterfaceC0848d;
import Rj.y;
import dl.G0;
import io.ktor.utils.io.InterfaceC3796t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.text.l;
import oi.C4526b;
import oi.C4528d;
import pi.C4595f;
import q1.AbstractC4630b;
import ui.H;
import ui.J;
import ui.U;

/* loaded from: classes4.dex */
public final class c extends Cj.i implements n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f54625j;

    /* renamed from: k, reason: collision with root package name */
    public int f54626k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f54627l;
    public /* synthetic */ Object m;
    public final /* synthetic */ C4526b n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f54628o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, C4526b c4526b, Continuation continuation, int i10) {
        super(3, continuation);
        this.f54625j = i10;
        this.f54628o = obj;
        this.n = c4526b;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f54625j) {
            case 0:
                f fVar = (f) this.f54628o;
                c cVar = new c(this.n, fVar, (Continuation) obj3);
                cVar.f54627l = (Pi.f) obj;
                cVar.m = obj2;
                return cVar.invokeSuspend(Unit.INSTANCE);
            case 1:
                c cVar2 = new c((J) this.f54628o, this.n, (Continuation) obj3, 1);
                cVar2.f54627l = (Pi.f) obj;
                cVar2.m = obj2;
                return cVar2.invokeSuspend(Unit.INSTANCE);
            default:
                c cVar3 = new c((n) this.f54628o, this.n, (Continuation) obj3, 2);
                cVar3.f54627l = (U) obj;
                cVar3.m = (Bi.c) obj2;
                return cVar3.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Pi.f fVar;
        y yVar;
        Bi.d requestData;
        Object d7;
        y yVar2;
        Pi.f fVar2;
        Object a2;
        switch (this.f54625j) {
            case 0:
                f fVar3 = (f) this.f54628o;
                C4526b c4526b = this.n;
                Ei.a aVar = c4526b.f53549i;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f54626k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    fVar = (Pi.f) this.f54627l;
                    Object obj2 = this.m;
                    Bi.c cVar = new Bi.c();
                    cVar.b((Bi.c) fVar.f12471a);
                    if (obj2 == null) {
                        cVar.f2040d = Ii.b.f8125a;
                        InterfaceC0848d b7 = w.f50902a.b(Object.class);
                        try {
                            yVar2 = w.a(Object.class);
                        } catch (Throwable unused) {
                            yVar2 = null;
                        }
                        cVar.a(new Qi.a(b7, yVar2));
                    } else if (obj2 instanceof Ii.e) {
                        cVar.f2040d = obj2;
                        cVar.a(null);
                    } else {
                        cVar.f2040d = obj2;
                        InterfaceC0848d b8 = w.f50902a.b(Object.class);
                        try {
                            yVar = w.a(Object.class);
                        } catch (Throwable unused2) {
                            yVar = null;
                        }
                        cVar.a(new Qi.a(b8, yVar));
                    }
                    aVar.a(Di.a.f3564b);
                    M b10 = cVar.f2037a.b();
                    v vVar = cVar.f2038b;
                    r b32 = cVar.f2039c.b3();
                    Object obj3 = cVar.f2040d;
                    Ii.e eVar = obj3 instanceof Ii.e ? (Ii.e) obj3 : null;
                    if (eVar == null) {
                        throw new IllegalStateException(("No request transformation found: " + cVar.f2040d).toString());
                    }
                    G0 g02 = cVar.f2041e;
                    Mi.f fVar4 = cVar.f2042f;
                    requestData = new Bi.d(b10, vVar, b32, eVar, g02, fVar4);
                    fVar4.f(i.f54636b, c4526b.f53550j);
                    Set keySet = b32.f10348c.keySet();
                    Intrinsics.d(keySet, "<this>");
                    Set unmodifiableSet = Collections.unmodifiableSet(keySet);
                    Intrinsics.c(unmodifiableSet, "unmodifiableSet(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : unmodifiableSet) {
                        if (t.f5242a.contains((String) obj4)) {
                            arrayList.add(obj4);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        String header = arrayList.toString();
                        Intrinsics.d(header, "header");
                        throw new I("Header(s) " + header + " are controlled by the engine and cannot be set explicitly");
                    }
                    for (g gVar : requestData.f2049g) {
                        if (!fVar3.p1().contains(gVar)) {
                            throw new IllegalArgumentException(("Engine doesn't support " + gVar).toString());
                        }
                    }
                    this.f54627l = fVar;
                    this.m = requestData;
                    this.f54626k = 1;
                    d7 = AbstractC4630b.d(fVar3, requestData, this);
                    if (d7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    Bi.d dVar = (Bi.d) this.m;
                    fVar = (Pi.f) this.f54627l;
                    ResultKt.a(obj);
                    requestData = dVar;
                    d7 = obj;
                }
                Bi.g responseData = (Bi.g) d7;
                Intrinsics.d(requestData, "requestData");
                Intrinsics.d(responseData, "responseData");
                C4595f c4595f = new C4595f(c4526b);
                c4595f.f54014b = new Bi.a(c4595f, requestData);
                c4595f.f54015c = new Ci.a(c4595f, responseData);
                Mi.f attributes = c4595f.getAttributes();
                Mi.a key = C4595f.f54012e;
                attributes.getClass();
                Intrinsics.d(key, "key");
                attributes.d().remove(key);
                Object obj5 = responseData.f2065e;
                if (!(obj5 instanceof InterfaceC3796t)) {
                    c4595f.getAttributes().f(key, obj5);
                }
                Ci.c d8 = c4595f.d();
                aVar.a(Di.a.f3565c);
                dl.J.q(d8.getCoroutineContext()).l(new C4528d(c4526b, d8));
                this.f54627l = null;
                this.m = null;
                this.f54626k = 2;
                if (fVar.d(c4595f, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                J j10 = (J) this.f54628o;
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f54626k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    fVar2 = (Pi.f) this.f54627l;
                    Object obj6 = this.m;
                    if (!(obj6 instanceof Ii.e)) {
                        throw new IllegalStateException(l.Z0("\n|Fail to prepare request body for sending. \n|The body type is: " + w.f50902a.b(obj6.getClass()) + ", with Content-Type: " + jc.g.o((Bi.c) fVar2.f12471a) + ".\n|\n|If you expect serialized body, please check that you have installed the corresponding plugin(like `ContentNegotiation`) and set `Content-Type` header.").toString());
                    }
                    Bi.c cVar2 = (Bi.c) fVar2.f12471a;
                    cVar2.getClass();
                    cVar2.f2040d = obj6;
                    cVar2.a(null);
                    j10.getClass();
                    U h6 = new H(this.n);
                    Iterator it = CollectionsKt.p0(j10.f55869a).iterator();
                    while (it.hasNext()) {
                        h6 = new ui.I((n) it.next(), h6);
                    }
                    Bi.c cVar3 = (Bi.c) fVar2.f12471a;
                    this.f54627l = fVar2;
                    this.f54626k = 1;
                    a2 = h6.a(cVar3, this);
                    if (a2 == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    Pi.f fVar5 = (Pi.f) this.f54627l;
                    ResultKt.a(obj);
                    fVar2 = fVar5;
                    a2 = obj;
                }
                this.f54627l = null;
                this.f54626k = 2;
                if (fVar2.d((C4595f) a2, this) == coroutine_suspended2) {
                    return coroutine_suspended2;
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f54626k;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                U u = (U) this.f54627l;
                Bi.c cVar4 = (Bi.c) this.m;
                n nVar = (n) this.f54628o;
                vi.f fVar6 = new vi.f(u, this.n.f53543c);
                this.f54627l = null;
                this.f54626k = 1;
                Object invoke = nVar.invoke(fVar6, cVar4, this);
                return invoke == coroutine_suspended3 ? coroutine_suspended3 : invoke;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C4526b c4526b, f fVar, Continuation continuation) {
        super(3, continuation);
        this.f54625j = 0;
        this.n = c4526b;
        this.f54628o = fVar;
    }
}

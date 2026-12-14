package hh;

import Aj.m;
import Bj.g;
import Bj.h;
import Cj.i;
import F.C0322a0;
import Gl.A;
import H9.l;
import O7.f;
import O9.q;
import T0.j1;
import Zc.e;
import android.content.Context;
import android.util.Base64;
import androidx.room.I;
import com.shakebugs.shake.internal.M;
import dl.C3059o0;
import dl.C3067t;
import dl.G;
import dl.InterfaceC3061p0;
import dl.W;
import ed.AbstractC3201d;
import ed.C3199b;
import ed.z;
import gl.AbstractC3418E;
import gl.InterfaceC3447i;
import gl.a0;
import gl.j0;
import gl.l0;
import i9.C3710e;
import io.flutter.plugin.platform.y;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import tc.AbstractC4875k;
import tc.C4874j;
import tc.C4881q;
import v6.C5027a;
import z9.C5407d;

/* renamed from: hh.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3598b extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f46374j;

    /* renamed from: k, reason: collision with root package name */
    public int f46375k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f46376l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3598b(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f46374j = i10;
        this.f46376l = obj;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f46374j) {
            case 0:
                return new C3598b((C3600d) this.f46376l, continuation, 0);
            case 1:
                return new C3598b((C3067t) this.f46376l, continuation, 1);
            case 2:
                return new C3598b((C3710e) this.f46376l, continuation, 2);
            case 3:
                return new C3598b((K7.b) this.f46376l, continuation, 3);
            case 4:
                return new C3598b((L7.a) this.f46376l, continuation, 4);
            case 5:
                return new C3598b((G7.d) this.f46376l, continuation, 5);
            case 6:
                return new C3598b((M7.d) this.f46376l, continuation, 6);
            case 7:
                return new C3598b((N7.c) this.f46376l, continuation, 7);
            case 8:
                return new C3598b((J7.a) this.f46376l, continuation, 8);
            case 9:
                return new C3598b((si.c) this.f46376l, continuation, 9);
            case 10:
                return new C3598b((R9.b) this.f46376l, continuation, 10);
            default:
                return new C3598b((l) this.f46376l, continuation, 11);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f46374j) {
            case 0:
                return ((C3598b) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((C3598b) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((C3598b) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return new C3598b((K7.b) this.f46376l, continuation, 3).invokeSuspend(Unit.INSTANCE);
            case 4:
                return new C3598b((L7.a) this.f46376l, continuation, 4).invokeSuspend(Unit.INSTANCE);
            case 5:
                return new C3598b((G7.d) this.f46376l, continuation, 5).invokeSuspend(Unit.INSTANCE);
            case 6:
                return new C3598b((M7.d) this.f46376l, continuation, 6).invokeSuspend(Unit.INSTANCE);
            case 7:
                return new C3598b((N7.c) this.f46376l, continuation, 7).invokeSuspend(Unit.INSTANCE);
            case 8:
                return new C3598b((J7.a) this.f46376l, continuation, 8).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((C3598b) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return new C3598b((R9.b) this.f46376l, continuation, 10).invokeSuspend(Unit.INSTANCE);
            default:
                return new C3598b((l) this.f46376l, continuation, 11).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C4881q X02;
        switch (this.f46374j) {
            case 0:
                Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
                int i10 = this.f46375k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                Context context = ((C3600d) this.f46376l).f46381b;
                if (context == null) {
                    Intrinsics.k("applicationContext");
                    throw null;
                }
                y yVar = new y(context);
                SecureRandom secureRandom = new SecureRandom();
                secureRandom.setSeed(System.currentTimeMillis());
                byte[] bArr = new byte[32];
                secureRandom.nextBytes(bArr);
                String encodeToString = Base64.encodeToString(bArr, 11);
                Intrinsics.c(encodeToString, "encodeToString(...)");
                this.f46375k = 1;
                m mVar = new m(g.intercepted(this));
                Zc.c cVar = (Zc.c) yVar.f47495b;
                Zc.i iVar = new Zc.i(encodeToString);
                Zc.g gVar = cVar.f19239a;
                C3199b c3199b = gVar.f19253e;
                if (c3199b == null) {
                    X02 = I.X0(new Zc.a(-2, null));
                } else if (AbstractC3201d.a(gVar.f19251c) >= 82380000) {
                    try {
                        byte[] decode = Base64.decode(encodeToString, 10);
                        gVar.f19249a.b("requestIntegrityToken(%s)", iVar);
                        C4874j c4874j = new C4874j();
                        c3199b.a().post(new z(c3199b, c4874j, c4874j, new e(gVar, c4874j, decode, c4874j, iVar)));
                        X02 = c4874j.f55147a;
                    } catch (IllegalArgumentException e10) {
                        X02 = I.X0(new Zc.a(-13, e10));
                    }
                } else {
                    X02 = I.X0(new Zc.a(-14, null));
                }
                y yVar2 = new y(14, new M0.G(5, mVar));
                X02.getClass();
                X02.f(AbstractC4875k.f55148a, yVar2);
                X02.d(new M(mVar));
                Object b7 = mVar.b();
                h.getCOROUTINE_SUSPENDED();
                return b7 == coroutine_suspended ? coroutine_suspended : b7;
            case 1:
                Object coroutine_suspended2 = h.getCOROUTINE_SUSPENDED();
                int i11 = this.f46375k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                C3067t c3067t = (C3067t) this.f46376l;
                this.f46375k = 1;
                Object g8 = c3067t.g(this);
                return g8 == coroutine_suspended2 ? coroutine_suspended2 : g8;
            case 2:
                C3710e c3710e = (C3710e) this.f46376l;
                Object coroutine_suspended3 = h.getCOROUTINE_SUSPENDED();
                int i12 = this.f46375k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    InterfaceC3447i p10 = a0.p(new f(AbstractC3418E.a(a0.j(new f(c3710e.f47014y.f15676b, 3)), new C0322a0(2, null, 1)), 3), W.f42970a);
                    j1 j1Var = new j1(8, c3710e);
                    this.f46375k = 1;
                    if (p10.collect(j1Var, this) == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 3:
                Object coroutine_suspended4 = h.getCOROUTINE_SUSPENDED();
                int i13 = this.f46375k;
                if (i13 == 0) {
                    ResultKt.a(obj);
                    K7.b bVar = (K7.b) this.f46376l;
                    l0 l0Var = bVar.f9094y.f11207x;
                    j1 j1Var2 = new j1(10, bVar);
                    this.f46375k = 1;
                    if (l0Var.collect(j1Var2, this) == coroutine_suspended4) {
                        return coroutine_suspended4;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            case 4:
                Object coroutine_suspended5 = h.getCOROUTINE_SUSPENDED();
                int i14 = this.f46375k;
                if (i14 == 0) {
                    ResultKt.a(obj);
                    L7.a aVar = (L7.a) this.f46376l;
                    l0 l0Var2 = aVar.f9796I.f11201q;
                    j1 j1Var3 = new j1(11, aVar);
                    this.f46375k = 1;
                    if (l0Var2.collect(j1Var3, this) == coroutine_suspended5) {
                        return coroutine_suspended5;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            case 5:
                Object coroutine_suspended6 = h.getCOROUTINE_SUSPENDED();
                int i15 = this.f46375k;
                if (i15 == 0) {
                    ResultKt.a(obj);
                    G7.d dVar = (G7.d) this.f46376l;
                    l0 l0Var3 = dVar.f5591y.f11203s;
                    j1 j1Var4 = new j1(12, dVar);
                    this.f46375k = 1;
                    if (l0Var3.collect(j1Var4, this) == coroutine_suspended6) {
                        return coroutine_suspended6;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            case 6:
                Object coroutine_suspended7 = h.getCOROUTINE_SUSPENDED();
                int i16 = this.f46375k;
                if (i16 == 0) {
                    ResultKt.a(obj);
                    M7.d dVar2 = (M7.d) this.f46376l;
                    j0 j0Var = dVar2.f10224y.f11189c;
                    j1 j1Var5 = new j1(13, dVar2);
                    this.f46375k = 1;
                    if (j0Var.collect(j1Var5, this) == coroutine_suspended7) {
                        return coroutine_suspended7;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            case 7:
                Object coroutine_suspended8 = h.getCOROUTINE_SUSPENDED();
                int i17 = this.f46375k;
                if (i17 == 0) {
                    ResultKt.a(obj);
                    N7.c cVar2 = (N7.c) this.f46376l;
                    l0 l0Var4 = cVar2.f10578z.f11203s;
                    j1 j1Var6 = new j1(14, cVar2);
                    this.f46375k = 1;
                    Object collect = l0Var4.collect(new N7.b(j1Var6, 0), this);
                    if (collect != h.getCOROUTINE_SUSPENDED()) {
                        collect = Unit.INSTANCE;
                    }
                    if (collect == coroutine_suspended8) {
                        return coroutine_suspended8;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 8:
                Object coroutine_suspended9 = h.getCOROUTINE_SUSPENDED();
                int i18 = this.f46375k;
                if (i18 == 0) {
                    ResultKt.a(obj);
                    J7.a aVar2 = (J7.a) this.f46376l;
                    l0 l0Var5 = aVar2.f8275I.f11192f;
                    j1 j1Var7 = new j1(15, aVar2);
                    this.f46375k = 1;
                    if (l0Var5.collect(j1Var7, this) == coroutine_suspended9) {
                        return coroutine_suspended9;
                    }
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            case 9:
                si.c cVar3 = (si.c) this.f46376l;
                Map map = cVar3.f54902h;
                Object coroutine_suspended10 = h.getCOROUTINE_SUSPENDED();
                int i19 = this.f46375k;
                try {
                    if (i19 == 0) {
                        ResultKt.a(obj);
                        Aj.i iVar2 = cVar3.f54900f.get(C3059o0.f43021a);
                        Intrinsics.checkNotNull(iVar2);
                        this.f46375k = 1;
                        if (((InterfaceC3061p0) iVar2).p(this) == coroutine_suspended10) {
                            return coroutine_suspended10;
                        }
                    } else {
                        if (i19 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                    }
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        A a2 = (A) ((Map.Entry) it.next()).getValue();
                        a2.f5793b.k();
                        ((ThreadPoolExecutor) a2.f5792a.a()).shutdown();
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    Iterator it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        A a10 = (A) ((Map.Entry) it2.next()).getValue();
                        a10.f5793b.k();
                        ((ThreadPoolExecutor) a10.f5792a.a()).shutdown();
                    }
                    throw th2;
                }
            case 10:
                Object coroutine_suspended11 = h.getCOROUTINE_SUSPENDED();
                int i20 = this.f46375k;
                if (i20 == 0) {
                    ResultKt.a(obj);
                    q qVar = (q) ((R9.b) this.f46376l).f13819f;
                    C5027a c5027a = new C5027a(5);
                    this.f46375k = 1;
                    if (qVar.a(c5027a, this) == coroutine_suspended11) {
                        return coroutine_suspended11;
                    }
                } else {
                    if (i20 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                l lVar = (l) this.f46376l;
                Object coroutine_suspended12 = h.getCOROUTINE_SUSPENDED();
                int i21 = this.f46375k;
                if (i21 == 0) {
                    ResultKt.a(obj);
                    InterfaceC3447i p11 = a0.p(new f(AbstractC3418E.a(a0.j(new f(((C5407d) lVar.f6281y).f59072b, 3)), new C0322a0(2, null, 2)), 3), lVar.f6275G);
                    j1 j1Var8 = new j1(17, lVar);
                    this.f46375k = 1;
                    if (p11.collect(j1Var8, this) == coroutine_suspended12) {
                        return coroutine_suspended12;
                    }
                } else {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}

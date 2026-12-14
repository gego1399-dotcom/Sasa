package B;

import V3.C0983m;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.InterfaceC3475b0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class G0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1004j = 1;

    /* renamed from: k, reason: collision with root package name */
    public int f1005k;

    /* renamed from: l, reason: collision with root package name */
    public float f1006l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(float f6, C0143j0 c0143j0, C0983m c0983m, Continuation continuation) {
        super(2, continuation);
        this.f1006l = f6;
        this.m = c0143j0;
        this.n = c0983m;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f1004j) {
            case 0:
                G0 g02 = new G0((I0) this.n, continuation);
                g02.m = obj;
                return g02;
            case 1:
                return new G0(this.f1006l, (C0143j0) this.m, (C0983m) this.n, continuation);
            default:
                return new G0((D0.a) this.m, this.f1006l, (InterfaceC0148m) this.n, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f1004j) {
        }
        return ((G0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        final float g8;
        dl.G g9;
        Object a2;
        switch (this.f1004j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f1005k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    dl.G g10 = (dl.G) this.m;
                    g8 = AbstractC0168w0.g(g10.getCoroutineContext());
                    g9 = g10;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g8 = this.f1006l;
                    g9 = (dl.G) this.m;
                    ResultKt.a(obj);
                }
                while (dl.J.v(g9)) {
                    final I0 i02 = (I0) this.n;
                    Function1 function1 = new Function1() { // from class: B.F0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            long longValue = ((Long) obj2).longValue();
                            I0 i03 = I0.this;
                            boolean h6 = i03.h();
                            h0.E0 e02 = i03.f1021g;
                            if (!h6) {
                                if (((h0.F0) r0.n.t((h0.F0) e02.f45719c, e02)).f45723c == Long.MIN_VALUE) {
                                    e02.h(longValue);
                                    ((h0.H0) ((InterfaceC3475b0) i03.f1015a.f1059a)).setValue(Boolean.TRUE);
                                }
                                long j10 = longValue - ((h0.F0) r0.n.t((h0.F0) e02.f45719c, e02)).f45723c;
                                float f6 = g8;
                                if (f6 != BitmapDescriptorFactory.HUE_RED) {
                                    j10 = Mj.a.S(j10 / f6);
                                }
                                i03.o(j10);
                                i03.i(j10, f6 == BitmapDescriptorFactory.HUE_RED);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.m = g9;
                    this.f1006l = g8;
                    this.f1005k = 1;
                    if (C3474b.m(getContext()).k(function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                C0143j0 c0143j0 = (C0143j0) this.m;
                float f6 = this.f1006l;
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f1005k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    if (f6 > BitmapDescriptorFactory.HUE_RED) {
                        this.f1005k = 1;
                        if (c0143j0.j3(f6, ((h0.H0) c0143j0.f1202b).getValue(), this) == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.a(obj);
                }
                if (f6 == BitmapDescriptorFactory.HUE_RED) {
                    C0983m c0983m = (C0983m) this.n;
                    this.f1005k = 2;
                    I0 i03 = c0143j0.f1205e;
                    if (i03 == null) {
                        a2 = Unit.INSTANCE;
                    } else if (Intrinsics.areEqual(((h0.H0) c0143j0.f1203c).getValue(), c0983m) && Intrinsics.areEqual(((h0.H0) c0143j0.f1202b).getValue(), c0983m)) {
                        a2 = Unit.INSTANCE;
                    } else {
                        a2 = W.a(c0143j0.f1211k, new C0129c0(c0143j0, c0983m, i03, (Continuation) null), this);
                        if (a2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                            a2 = Unit.INSTANCE;
                        }
                    }
                    if (a2 == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f1005k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    C0128c c0128c = (C0128c) ((D0.a) this.m).f3052c;
                    Float f10 = new Float(this.f1006l);
                    InterfaceC0148m interfaceC0148m = (InterfaceC0148m) this.n;
                    this.f1005k = 1;
                    if (C0128c.c(c0128c, f10, interfaceC0148m, this, 12) == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(I0 i02, Continuation continuation) {
        super(2, continuation);
        this.n = i02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(D0.a aVar, float f6, InterfaceC0148m interfaceC0148m, Continuation continuation) {
        super(2, continuation);
        this.m = aVar;
        this.f1006l = f6;
        this.n = interfaceC0148m;
    }
}

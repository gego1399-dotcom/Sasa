package B;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.InterfaceC3475b0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0129c0 extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1143j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f1144k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0143j0 f1145l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ I0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0129c0(C0143j0 c0143j0, Object obj, I0 i02, Continuation continuation) {
        super(1, continuation);
        this.f1145l = c0143j0;
        this.m = obj;
        this.n = i02;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f1143j) {
            case 0:
                return new C0129c0(this.n, this.f1145l, this.m, continuation);
            default:
                return new C0129c0(this.f1145l, this.m, this.n, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f1143j) {
        }
        return ((C0129c0) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f1143j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f1144k;
                I0 i02 = this.n;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    C0127b0 c0127b0 = new C0127b0(this.f1145l, this.m, i02, (Continuation) null, 0);
                    this.f1144k = 1;
                    if (dl.J.k(c0127b0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                i02.j();
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f1144k;
                I0 i03 = this.n;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    C0143j0 c0143j0 = this.f1145l;
                    c0143j0.g3();
                    InterfaceC3475b0 interfaceC3475b0 = c0143j0.f1202b;
                    c0143j0.f1212l = Long.MIN_VALUE;
                    c0143j0.l3(BitmapDescriptorFactory.HUE_RED);
                    Object value = ((h0.H0) c0143j0.f1203c).getValue();
                    Object obj2 = this.m;
                    float f6 = Intrinsics.areEqual(obj2, value) ? -4.0f : Intrinsics.areEqual(obj2, ((h0.H0) interfaceC3475b0).getValue()) ? -5.0f : -3.0f;
                    i03.q(obj2);
                    i03.o(0L);
                    ((h0.H0) interfaceC3475b0).setValue(obj2);
                    c0143j0.l3(BitmapDescriptorFactory.HUE_RED);
                    c0143j0.G2(obj2);
                    i03.k(f6);
                    if (f6 == -3.0f) {
                        this.f1144k = 1;
                        if (C0143j0.e3(c0143j0, this) == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                i03.j();
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0129c0(I0 i02, C0143j0 c0143j0, Object obj, Continuation continuation) {
        super(1, continuation);
        this.n = i02;
        this.f1145l = c0143j0;
        this.m = obj;
    }
}

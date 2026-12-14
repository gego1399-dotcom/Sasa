package Z0;

import Cj.i;
import a1.AbstractC1110j;
import a1.t;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.G;
import e0.t1;
import f0.C3245m;
import h0.H0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import mi.AbstractC4307q;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class c extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f19057j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f19058k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ float f19059l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(2, continuation);
        this.m = dVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19057j) {
            case 0:
                c cVar = new c((d) this.m, continuation);
                cVar.f19059l = ((Number) obj).floatValue();
                return cVar;
            default:
                return new c((t1) this.m, this.f19059l, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19057j) {
            case 0:
                return ((c) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((c) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object b7;
        switch (this.f19057j) {
            case 0:
                d dVar = (d) this.m;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f19058k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    float f6 = this.f19059l;
                    Function2 function2 = (Function2) t.d(dVar.f19060a.f19669d, AbstractC1110j.f19636e);
                    if (function2 == null) {
                        throw AbstractC4307q.j("Required value was null.");
                    }
                    C5364b c5364b = new C5364b((Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L));
                    this.f19058k = 1;
                    obj = function2.invoke(c5364b, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return new Float(Float.intBitsToFloat((int) (((C5364b) obj).f58658a & 4294967295L)));
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f19058k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    t1 t1Var = (t1) this.m;
                    float f10 = this.f19059l;
                    this.f19058k = 1;
                    C3245m c3245m = t1Var.f43756b;
                    Object value = ((H0) c3245m.f44364g).getValue();
                    Object c2 = c3245m.c(c3245m.g(), f10, value);
                    if (((Boolean) c3245m.f44361d.invoke(c2)).booleanValue()) {
                        b7 = androidx.compose.material3.internal.d.b(c3245m, c2, f10, this);
                        if (b7 != Bj.h.getCOROUTINE_SUSPENDED()) {
                            b7 = Unit.INSTANCE;
                        }
                    } else {
                        b7 = androidx.compose.material3.internal.d.b(c3245m, value, f10, this);
                        if (b7 != Bj.h.getCOROUTINE_SUSPENDED()) {
                            b7 = Unit.INSTANCE;
                        }
                    }
                    if (b7 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        b7 = Unit.INSTANCE;
                    }
                    if (b7 == coroutine_suspended2) {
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
    public c(t1 t1Var, float f6, Continuation continuation) {
        super(2, continuation);
        this.m = t1Var;
        this.f19059l = f6;
    }
}

package f0;

import B.AbstractC0168w0;
import B.InterfaceC0148m;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: f0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3235c extends Cj.i implements Kj.o {

    /* renamed from: j, reason: collision with root package name */
    public int f44332j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ C3242j f44333k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ v f44334l;
    public /* synthetic */ Object m;
    public final /* synthetic */ C3245m n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f44335o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3235c(C3245m c3245m, float f6, Continuation continuation) {
        super(4, continuation);
        this.n = c3245m;
        this.f44335o = f6;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        C3235c c3235c = new C3235c(this.n, this.f44335o, (Continuation) obj4);
        c3235c.f44333k = (C3242j) obj;
        c3235c.f44334l = (v) obj2;
        c3235c.m = obj3;
        return c3235c.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f44332j;
        if (i10 == 0) {
            ResultKt.a(obj);
            C3242j c3242j = this.f44333k;
            float c2 = this.f44334l.c(this.m);
            if (!Float.isNaN(c2)) {
                kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t();
                C3245m c3245m = this.n;
                float e10 = Float.isNaN(c3245m.e()) ? BitmapDescriptorFactory.HUE_RED : c3245m.e();
                tVar.f50899a = e10;
                InterfaceC0148m interfaceC0148m = c3245m.f44360c;
                Ck.b bVar = new Ck.b(10, c3242j, tVar);
                this.f44333k = null;
                this.f44334l = null;
                this.f44332j = 1;
                if (AbstractC0168w0.a(e10, c2, this.f44335o, interfaceC0148m, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }
}

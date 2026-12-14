package F;

import B.AbstractC0130d;
import B.AbstractC0168w0;
import B.C0150n;
import B.C0167w;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: F.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0341k extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public kotlin.jvm.internal.t f4693j;

    /* renamed from: k, reason: collision with root package name */
    public C0150n f4694k;

    /* renamed from: l, reason: collision with root package name */
    public int f4695l;
    public final /* synthetic */ float m;
    public final /* synthetic */ C0343l n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B0 f4696o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0341k(float f6, C0343l c0343l, B0 b0, Continuation continuation) {
        super(2, continuation);
        this.m = f6;
        this.n = c0343l;
        this.f4696o = b0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0341k(this.m, this.n, this.f4696o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0341k) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        float f6;
        C0150n c0150n;
        kotlin.jvm.internal.t tVar;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f4695l;
        if (i10 == 0) {
            ResultKt.a(obj);
            f6 = this.m;
            if (Math.abs(f6) > 1.0f) {
                kotlin.jvm.internal.t tVar2 = new kotlin.jvm.internal.t();
                tVar2.f50899a = f6;
                kotlin.jvm.internal.t tVar3 = new kotlin.jvm.internal.t();
                C0150n b7 = AbstractC0130d.b(BitmapDescriptorFactory.HUE_RED, f6, 28);
                try {
                    C0343l c0343l = this.n;
                    C0167w c0167w = c0343l.f4700a;
                    B.H h6 = new B.H(tVar3, (Object) this.f4696o, (Object) tVar2, (Object) c0343l, 2);
                    this.f4693j = tVar2;
                    this.f4694k = b7;
                    this.f4695l = 1;
                    if (AbstractC0168w0.c(b7, c0167w, h6, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    tVar = tVar2;
                } catch (CancellationException unused) {
                    c0150n = b7;
                    tVar = tVar2;
                    tVar.f50899a = ((Number) c0150n.f1234a.f1067b.invoke(c0150n.f1236c)).floatValue();
                    f6 = tVar.f50899a;
                    return new Float(f6);
                }
            }
            return new Float(f6);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0150n = this.f4694k;
        tVar = this.f4693j;
        try {
            ResultKt.a(obj);
        } catch (CancellationException unused2) {
            tVar.f50899a = ((Number) c0150n.f1234a.f1067b.invoke(c0150n.f1236c)).floatValue();
            f6 = tVar.f50899a;
            return new Float(f6);
        }
        f6 = tVar.f50899a;
        return new Float(f6);
    }
}

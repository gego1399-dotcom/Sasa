package e0;

import F.EnumC0338i0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import f0.C3245m;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class q1 implements L0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f43729a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f43730b;

    public q1(t1 t1Var, Function1 function1) {
        EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
        this.f43729a = t1Var;
        this.f43730b = function1;
    }

    @Override // L0.a
    public final long E(int i10, long j10, long j11) {
        if (i10 != 1) {
            return 0L;
        }
        C3245m c3245m = this.f43729a.f43756b;
        EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
        float f6 = c3245m.f(C5364b.d(j11));
        float e10 = Float.isNaN(c3245m.e()) ? 0.0f : c3245m.e();
        c3245m.f44367j.g(f6);
        return q1.j.c(BitmapDescriptorFactory.HUE_RED, f6 - e10);
    }

    @Override // L0.a
    public final Object j(long j10, long j11, Continuation continuation) {
        EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
        this.f43730b.invoke(new Float(q1.y.c(j11)));
        return new q1.y(j11);
    }

    @Override // L0.a
    public final Object k0(long j10, Continuation continuation) {
        EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
        float c2 = q1.y.c(j10);
        t1 t1Var = this.f43729a;
        float g8 = t1Var.f43756b.g();
        Float d02 = CollectionsKt.d0(t1Var.f43756b.d().f44399a.values());
        float floatValue = d02 != null ? d02.floatValue() : Float.NaN;
        if (c2 >= BitmapDescriptorFactory.HUE_RED || g8 <= floatValue) {
            j10 = 0;
        } else {
            this.f43730b.invoke(new Float(c2));
        }
        return new q1.y(j10);
    }

    @Override // L0.a
    public final long t(int i10, long j10) {
        EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
        float d7 = C5364b.d(j10);
        if (d7 >= BitmapDescriptorFactory.HUE_RED || i10 != 1) {
            return 0L;
        }
        C3245m c3245m = this.f43729a.f43756b;
        float f6 = c3245m.f(d7);
        float e10 = Float.isNaN(c3245m.e()) ? 0.0f : c3245m.e();
        c3245m.f44367j.g(f6);
        return q1.j.c(BitmapDescriptorFactory.HUE_RED, f6 - e10);
    }
}

package A;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class a0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f93c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f94d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f95e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0043l f96f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Q0.b0 b0Var, long j10, long j11, C0043l c0043l) {
        super(1);
        this.f93c = b0Var;
        this.f94d = j10;
        this.f95e = j11;
        this.f96f = c0043l;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Q0.a0 a0Var = (Q0.a0) obj;
        long j10 = this.f94d;
        long j11 = this.f95e;
        a0Var.getClass();
        Q0.b0 b0Var = this.f93c;
        Q0.a0.a(a0Var, b0Var);
        b0Var.Z(q1.n.c(((((int) (j10 >> 32)) + ((int) (j11 >> 32))) << 32) | ((((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L))) & 4294967295L), b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, this.f96f);
        return Unit.INSTANCE;
    }
}

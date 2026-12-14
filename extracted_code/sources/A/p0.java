package A;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class p0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f183c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q0.O f186f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f187g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var, long j10, int i10, int i11, Q0.O o3, Q0.b0 b0Var) {
        super(1);
        this.f183c = j10;
        this.f184d = i10;
        this.f185e = i11;
        this.f186f = o3;
        this.f187g = b0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Q0.a0 a0Var = (Q0.a0) obj;
        long j10 = (this.f184d << 32) | (this.f185e & 4294967295L);
        q1.t layoutDirection = this.f186f.getLayoutDirection();
        long j11 = this.f183c;
        float f6 = (((int) (j10 >> 32)) - ((int) (j11 >> 32))) / 2.0f;
        float f10 = (((int) (j10 & 4294967295L)) - ((int) (j11 & 4294967295L))) / 2.0f;
        float f11 = layoutDirection == q1.t.f54259a ? -1.0f : (-1) * (-1.0f);
        float f12 = 1;
        float f13 = (f11 + f12) * f6;
        float f14 = (f12 - 1.0f) * f10;
        Q0.a0.g(a0Var, this.f187g, (Math.round(f14) & 4294967295L) | (Math.round(f13) << 32));
        return Unit.INSTANCE;
    }
}

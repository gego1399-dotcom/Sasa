package A;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: A.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0048q extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q0.b0[] f188c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f191f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0048q(Q0.b0[] b0VarArr, r rVar, int i10, int i11) {
        super(1);
        this.f188c = b0VarArr;
        this.f189d = rVar;
        this.f190e = i10;
        this.f191f = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Q0.a0 a0Var = (Q0.a0) obj;
        for (Q0.b0 b0Var : this.f188c) {
            if (b0Var != null) {
                long a2 = this.f189d.f197a.f220b.a((b0Var.f12597a << 32) | (b0Var.f12598b & 4294967295L), (this.f190e << 32) | (this.f191f & 4294967295L), q1.t.f54259a);
                Q0.a0.f(a0Var, b0Var, (int) (a2 >> 32), (int) (a2 & 4294967295L));
            }
        }
        return Unit.INSTANCE;
    }
}

package u1;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class q extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.v f55349c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f55350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1.p f55351e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f55352f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f55353g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(kotlin.jvm.internal.v vVar, r rVar, q1.p pVar, long j10, long j11) {
        super(0);
        this.f55349c = vVar;
        this.f55350d = rVar;
        this.f55351e = pVar;
        this.f55352f = j10;
        this.f55353g = j11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        r rVar = this.f55350d;
        this.f55349c.f50901a = rVar.getPositionProvider().n(this.f55351e, this.f55352f, rVar.getParentLayoutDirection(), this.f55353g);
        return Unit.INSTANCE;
    }
}

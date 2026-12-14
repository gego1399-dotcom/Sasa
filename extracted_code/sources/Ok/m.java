package Ok;

import kotlin.collections.G;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class m extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11519c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f11520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f11521e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(o oVar, p pVar, int i10) {
        super(0);
        this.f11519c = i10;
        this.f11520d = oVar;
        this.f11521e = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f11519c) {
            case 0:
                return G.q(this.f11520d.f11525a.keySet(), this.f11521e.o());
            default:
                return G.q(this.f11520d.f11526b.keySet(), this.f11521e.p());
        }
    }
}

package M5;

import com.braze.managers.g0;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10170a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.events.internal.o f10171b;

    public /* synthetic */ i(com.braze.events.internal.o oVar, int i10) {
        this.f10170a = i10;
        this.f10171b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10170a) {
            case 0:
                return g0.a(this.f10171b);
            default:
                return com.braze.requests.framework.g.a(this.f10171b);
        }
    }
}

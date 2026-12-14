package S0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class Q extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.node.c f14696c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f14697d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f14698e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f14699f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(androidx.compose.ui.node.c cVar, long j10, long j11, y0 y0Var) {
        super(0);
        this.f14696c = cVar;
        this.f14697d = j10;
        this.f14698e = j11;
        this.f14699f = y0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        androidx.compose.ui.node.c cVar = this.f14696c;
        cVar.A0().f14692a = false;
        cVar.A0().f14693b = this.f14697d;
        cVar.A0().f14694c = this.f14698e;
        Function1 c2 = this.f14699f.f14899a.c();
        if (c2 != null) {
            c2.invoke(cVar.A0());
        }
        return Unit.INSTANCE;
    }
}

package B5;

import com.braze.support.BrazeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class a0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1545a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0 f1546b;

    public /* synthetic */ a0(int i10, Function0 function0) {
        this.f1545a = i10;
        this.f1546b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String brazelog$lambda$7;
        switch (this.f1545a) {
            case 0:
                return com.braze.p.a(this.f1546b);
            case 1:
                this.f1546b.invoke();
                return Unit.INSTANCE;
            default:
                brazelog$lambda$7 = BrazeLogger.brazelog$lambda$7(this.f1546b);
                return brazelog$lambda$7;
        }
    }
}

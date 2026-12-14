package B5;

import com.braze.Braze;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class D implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1491a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f1492b;

    public /* synthetic */ D(int i10, Throwable th2) {
        this.f1491a = i10;
        this.f1492b = th2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String publishError$lambda$205;
        switch (this.f1491a) {
            case 0:
                publishError$lambda$205 = Braze.publishError$lambda$205(this.f1492b);
                return publishError$lambda$205;
            default:
                return com.braze.managers.r.b(this.f1492b);
        }
    }
}

package O4;

import androidx.work.Worker;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class O implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11093a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Worker f11094b;

    public /* synthetic */ O(Worker worker, int i10) {
        this.f11093a = i10;
        this.f11094b = worker;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f11093a) {
            case 0:
                return this.f11094b.a();
            default:
                this.f11094b.getClass();
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
        }
    }
}

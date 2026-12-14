package B5;

import com.braze.Braze;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0194u implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1604a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f1605b;

    public /* synthetic */ C0194u(int i10, Class cls) {
        this.f1604a = i10;
        this.f1605b = cls;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String removeSingleSubscription$lambda$128;
        String addSingleSynchronousSubscription$lambda$124;
        switch (this.f1604a) {
            case 0:
                removeSingleSubscription$lambda$128 = Braze.removeSingleSubscription$lambda$128(this.f1605b);
                return removeSingleSubscription$lambda$128;
            case 1:
                addSingleSynchronousSubscription$lambda$124 = Braze.addSingleSynchronousSubscription$lambda$124(this.f1605b);
                return addSingleSynchronousSubscription$lambda$124;
            case 2:
                return com.braze.events.d.d(this.f1605b);
            case 3:
                return com.braze.events.d.b(this.f1605b);
            default:
                return com.braze.events.d.c(this.f1605b);
        }
    }
}

package B5;

import com.braze.Braze;
import com.braze.support.ValidationUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* renamed from: B5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0185k implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1575a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f1576b;

    public /* synthetic */ C0185k(Ref.ObjectRef objectRef, int i10) {
        this.f1575a = i10;
        this.f1576b = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String logCustomEvent$lambda$50$lambda$46;
        String logCustomEvent$lambda$50$lambda$47;
        String logCustomEvent$lambda$50$lambda$49;
        String ensureBrazeFieldLength$lambda$0;
        switch (this.f1575a) {
            case 0:
                logCustomEvent$lambda$50$lambda$46 = Braze.logCustomEvent$lambda$50$lambda$46(this.f1576b);
                return logCustomEvent$lambda$50$lambda$46;
            case 1:
                logCustomEvent$lambda$50$lambda$47 = Braze.logCustomEvent$lambda$50$lambda$47(this.f1576b);
                return logCustomEvent$lambda$50$lambda$47;
            case 2:
                logCustomEvent$lambda$50$lambda$49 = Braze.logCustomEvent$lambda$50$lambda$49(this.f1576b);
                return logCustomEvent$lambda$50$lambda$49;
            case 3:
                return com.braze.managers.o.a(this.f1576b);
            default:
                ensureBrazeFieldLength$lambda$0 = ValidationUtils.ensureBrazeFieldLength$lambda$0(this.f1576b);
                return ensureBrazeFieldLength$lambda$0;
        }
    }
}

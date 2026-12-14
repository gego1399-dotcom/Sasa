package B5;

import com.braze.Braze;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class r implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1594a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f1595b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1596c;

    public /* synthetic */ r(Braze braze, boolean z5, int i10) {
        this.f1594a = i10;
        this.f1595b = braze;
        this.f1596c = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit syncPolicyOfflineStatus$lambda$203;
        Unit requestGeofenceRefresh$lambda$166;
        switch (this.f1594a) {
            case 0:
                syncPolicyOfflineStatus$lambda$203 = Braze.setSyncPolicyOfflineStatus$lambda$203(this.f1595b, this.f1596c);
                return syncPolicyOfflineStatus$lambda$203;
            default:
                requestGeofenceRefresh$lambda$166 = Braze.requestGeofenceRefresh$lambda$166(this.f1595b, this.f1596c);
                return requestGeofenceRefresh$lambda$166;
        }
    }
}

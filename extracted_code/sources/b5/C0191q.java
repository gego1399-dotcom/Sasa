package B5;

import com.braze.Braze;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.storage.e2;
import com.braze.storage.u0;
import com.braze.ui.inappmessage.InAppMessageManagerBase;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0191q implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1592a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1593b;

    public /* synthetic */ C0191q(boolean z5, int i10) {
        this.f1592a = i10;
        this.f1593b = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String syncPolicyOfflineStatus$lambda$201;
        String syncPolicyOfflineStatus$lambda$203$lambda$202;
        String requestGeofenceRefresh$lambda$165;
        String _set_outboundNetworkRequestsOffline_$lambda$0;
        String configureFromServerConfig$lambda$27;
        String _set_shouldNextUnregisterBeSkipped_$lambda$0;
        switch (this.f1592a) {
            case 0:
                syncPolicyOfflineStatus$lambda$201 = Braze.setSyncPolicyOfflineStatus$lambda$201(this.f1593b);
                return syncPolicyOfflineStatus$lambda$201;
            case 1:
                syncPolicyOfflineStatus$lambda$203$lambda$202 = Braze.setSyncPolicyOfflineStatus$lambda$203$lambda$202(this.f1593b);
                return syncPolicyOfflineStatus$lambda$203$lambda$202;
            case 2:
                requestGeofenceRefresh$lambda$165 = Braze.requestGeofenceRefresh$lambda$165(this.f1593b);
                return requestGeofenceRefresh$lambda$165;
            case 3:
                _set_outboundNetworkRequestsOffline_$lambda$0 = Braze.Companion._set_outboundNetworkRequestsOffline_$lambda$0(this.f1593b);
                return _set_outboundNetworkRequestsOffline_$lambda$0;
            case 4:
                configureFromServerConfig$lambda$27 = BrazeGeofenceManager.configureFromServerConfig$lambda$27(this.f1593b);
                return configureFromServerConfig$lambda$27;
            case 5:
                return e2.a(this.f1593b);
            case 6:
                return u0.a(this.f1593b);
            case 7:
                _set_shouldNextUnregisterBeSkipped_$lambda$0 = InAppMessageManagerBase._set_shouldNextUnregisterBeSkipped_$lambda$0(this.f1593b);
                return _set_shouldNextUnregisterBeSkipped_$lambda$0;
            default:
                return Boolean.valueOf(this.f1593b);
        }
    }
}

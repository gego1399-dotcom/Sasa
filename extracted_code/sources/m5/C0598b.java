package M5;

import com.braze.managers.BrazeGeofenceManager;
import com.braze.models.BrazeGeofence;
import com.braze.storage.j1;
import kotlin.jvm.functions.Function0;

/* renamed from: M5.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0598b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeGeofence f10158b;

    public /* synthetic */ C0598b(BrazeGeofence brazeGeofence, int i10) {
        this.f10157a = i10;
        this.f10158b = brazeGeofence;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String registerGeofences$lambda$37$lambda$35;
        switch (this.f10157a) {
            case 0:
                registerGeofences$lambda$37$lambda$35 = BrazeGeofenceManager.registerGeofences$lambda$37$lambda$35(this.f10158b);
                return registerGeofences$lambda$37$lambda$35;
            default:
                return j1.a(this.f10158b);
        }
    }
}

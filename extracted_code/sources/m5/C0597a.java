package M5;

import com.braze.managers.BrazeGeofenceManager;
import kotlin.jvm.functions.Function0;

/* renamed from: M5.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0597a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10155a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeGeofenceManager f10156b;

    public /* synthetic */ C0597a(BrazeGeofenceManager brazeGeofenceManager, int i10) {
        this.f10155a = i10;
        this.f10156b = brazeGeofenceManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String configureFromServerConfig$lambda$28;
        String configureFromServerConfig$lambda$30;
        String registerGeofences$lambda$37$lambda$34;
        String registerGeofences$lambda$37$lambda$36;
        switch (this.f10155a) {
            case 0:
                configureFromServerConfig$lambda$28 = BrazeGeofenceManager.configureFromServerConfig$lambda$28(this.f10156b);
                return configureFromServerConfig$lambda$28;
            case 1:
                configureFromServerConfig$lambda$30 = BrazeGeofenceManager.configureFromServerConfig$lambda$30(this.f10156b);
                return configureFromServerConfig$lambda$30;
            case 2:
                registerGeofences$lambda$37$lambda$34 = BrazeGeofenceManager.registerGeofences$lambda$37$lambda$34(this.f10156b);
                return registerGeofences$lambda$37$lambda$34;
            default:
                registerGeofences$lambda$37$lambda$36 = BrazeGeofenceManager.registerGeofences$lambda$37$lambda$36(this.f10156b);
                return registerGeofences$lambda$37$lambda$36;
        }
    }
}

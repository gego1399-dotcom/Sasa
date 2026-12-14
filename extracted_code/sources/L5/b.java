package L5;

import com.braze.images.DefaultBrazeImageLoader;
import com.braze.managers.BrazeGeofenceManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9722a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9723b;

    public /* synthetic */ b(boolean z5, int i10) {
        this.f9722a = i10;
        this.f9723b = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String offline$lambda$0;
        String upGeofences$lambda$12;
        switch (this.f9722a) {
            case 0:
                offline$lambda$0 = DefaultBrazeImageLoader.setOffline$lambda$0(this.f9723b);
                return offline$lambda$0;
            default:
                upGeofences$lambda$12 = BrazeGeofenceManager.setUpGeofences$lambda$12(this.f9723b);
                return upGeofences$lambda$12;
        }
    }
}

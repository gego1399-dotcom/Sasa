package He;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: He.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0435p {

    /* renamed from: a, reason: collision with root package name */
    public final FirebaseApp f6487a;

    /* renamed from: b, reason: collision with root package name */
    public final Ke.l f6488b;

    public C0435p(FirebaseApp firebaseApp, Ke.l settings, Aj.k backgroundDispatcher, Z sessionsActivityLifecycleCallbacks) {
        Intrinsics.d(firebaseApp, "firebaseApp");
        Intrinsics.d(settings, "settings");
        Intrinsics.d(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.d(sessionsActivityLifecycleCallbacks, "sessionsActivityLifecycleCallbacks");
        this.f6487a = firebaseApp;
        this.f6488b = settings;
        firebaseApp.a();
        Context applicationContext = firebaseApp.f32990a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(sessionsActivityLifecycleCallbacks);
            dl.J.x(dl.J.b(backgroundDispatcher), null, null, new G4.b(this, sessionsActivityLifecycleCallbacks, null, 1), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}

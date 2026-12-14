package io.flutter.plugins.firebase.core;

import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public interface FlutterFirebasePlugin {
    public static final ExecutorService cachedThreadPool = Executors.newCachedThreadPool();

    Task didReinitializeFirebaseCore();

    Task getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp);
}

package io.flutter.plugins.firebase.core;

import Xh.k;
import Yh.b;
import androidx.room.I;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import tc.C4874j;

/* loaded from: classes.dex */
public class FlutterFirebasePluginRegistry {
    private static final Map<String, FlutterFirebasePlugin> registeredPlugins = new WeakHashMap();

    public static Task didReinitializeFirebaseCore() {
        C4874j c4874j = new C4874j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new k(1, c4874j));
        return c4874j.f55147a;
    }

    public static Task getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp) {
        C4874j c4874j = new C4874j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(firebaseApp, c4874j));
        return c4874j.f55147a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$didReinitializeFirebaseCore$1(C4874j c4874j) {
        try {
            Iterator<Map.Entry<String, FlutterFirebasePlugin>> it = registeredPlugins.entrySet().iterator();
            while (it.hasNext()) {
                I.J(it.next().getValue().didReinitializeFirebaseCore());
            }
            c4874j.b(null);
        } catch (Exception e10) {
            c4874j.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$0(FirebaseApp firebaseApp, C4874j c4874j) {
        try {
            Map<String, FlutterFirebasePlugin> map = registeredPlugins;
            HashMap hashMap = new HashMap(map.size());
            for (Map.Entry<String, FlutterFirebasePlugin> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), I.J(entry.getValue().getPluginConstantsForFirebaseApp(firebaseApp)));
            }
            c4874j.b(hashMap);
        } catch (Exception e10) {
            c4874j.a(e10);
        }
    }

    public static void registerPlugin(String str, FlutterFirebasePlugin flutterFirebasePlugin) {
        registeredPlugins.put(str, flutterFirebasePlugin);
    }
}

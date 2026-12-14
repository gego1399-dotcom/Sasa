package Yh;

import androidx.room.I;
import com.google.firebase.FirebaseApp;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import java.util.Map;
import tc.C4874j;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18907a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseApp f18908b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4874j f18909c;

    public /* synthetic */ b(c cVar, FirebaseApp firebaseApp, C4874j c4874j) {
        this.f18908b = firebaseApp;
        this.f18909c = c4874j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f18907a;
        C4874j c4874j = this.f18909c;
        FirebaseApp firebaseApp = this.f18908b;
        switch (i10) {
            case 0:
                HashMap hashMap = c.f18910c;
                try {
                    firebaseApp.a();
                    String str = firebaseApp.f32991b;
                    firebaseApp.a();
                    d c2 = c.c(firebaseApp.f32992c);
                    Boolean valueOf = Boolean.valueOf(firebaseApp.isDataCollectionDefaultEnabled());
                    Map map = (Map) I.J(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(firebaseApp));
                    e eVar = new e();
                    if (str == null) {
                        throw new IllegalStateException("Nonnull field \"name\" is null.");
                    }
                    eVar.f18925a = str;
                    eVar.f18926b = c2;
                    eVar.f18927c = valueOf;
                    if (map == null) {
                        throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
                    }
                    eVar.f18928d = map;
                    c4874j.b(eVar);
                    return;
                } catch (Exception e10) {
                    c4874j.a(e10);
                    return;
                }
            default:
                FlutterFirebasePluginRegistry.lambda$getPluginConstantsForFirebaseApp$0(firebaseApp, c4874j);
                return;
        }
    }

    public /* synthetic */ b(FirebaseApp firebaseApp, C4874j c4874j) {
        this.f18908b = firebaseApp;
        this.f18909c = c4874j;
    }
}

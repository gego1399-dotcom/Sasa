package Yh;

import android.content.Context;
import com.google.firebase.FirebaseOptions;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.util.HashMap;

/* loaded from: classes.dex */
public class c implements Oh.b, k, i {

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f18910c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public Context f18911a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18912b = false;

    public static d c(FirebaseOptions firebaseOptions) {
        String str = firebaseOptions.f33000a;
        String str2 = firebaseOptions.f33001b;
        String str3 = firebaseOptions.f33004e;
        if (str3 == null) {
            str3 = null;
        }
        String str4 = firebaseOptions.f33006g;
        if (str4 == null) {
            str4 = null;
        }
        String str5 = firebaseOptions.f33002c;
        String str6 = firebaseOptions.f33005f;
        String gaTrackingId = firebaseOptions.getGaTrackingId();
        d dVar = new d();
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
        }
        dVar.f18913a = str;
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        dVar.f18914b = str2;
        if (str3 == null) {
            throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
        }
        dVar.f18915c = str3;
        if (str4 == null) {
            throw new IllegalStateException("Nonnull field \"projectId\" is null.");
        }
        dVar.f18916d = str4;
        dVar.f18917e = null;
        dVar.f18918f = str5;
        dVar.f18919g = str6;
        dVar.f18920h = null;
        dVar.f18921i = gaTrackingId;
        dVar.f18922j = null;
        dVar.f18923k = null;
        dVar.f18924l = null;
        dVar.m = null;
        dVar.n = null;
        return dVar;
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        k.b(flutterPlugin$FlutterPluginBinding.f47278c, this);
        i.a(flutterPlugin$FlutterPluginBinding.f47278c, this);
        this.f18911a = flutterPlugin$FlutterPluginBinding.f47276a;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f18911a = null;
        k.b(flutterPlugin$FlutterPluginBinding.f47278c, null);
        i.a(flutterPlugin$FlutterPluginBinding.f47278c, null);
    }
}

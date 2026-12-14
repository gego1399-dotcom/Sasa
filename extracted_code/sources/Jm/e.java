package Jm;

import Km.l;
import Km.m;
import Sh.j;
import android.content.Context;
import android.media.AudioManager;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LJm/e;", "LOh/b;", "<init>", "()V", "audioplayers_android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class e implements Oh.b {

    /* renamed from: a, reason: collision with root package name */
    public f f8634a;

    /* renamed from: b, reason: collision with root package name */
    public Context f8635b;

    /* renamed from: c, reason: collision with root package name */
    public Sh.f f8636c;

    /* renamed from: d, reason: collision with root package name */
    public Ae.d f8637d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f8638e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public a f8639f = new a(false, false, 2, 1, 1, 0);

    public static void c(m mVar, boolean z5) {
        mVar.e().a("audio.onPrepared", y.p(new Pair(AppMeasurementSdk.ConditionalUserProperty.VALUE, Boolean.valueOf(z5))));
    }

    public final AudioManager a() {
        Context context = this.f8635b;
        if (context == null) {
            Intrinsics.k("context");
            throw null;
        }
        Object systemService = context.getApplicationContext().getSystemService("audio");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }

    public final void b(String message) {
        Intrinsics.d(message, "message");
        f fVar = this.f8634a;
        if (fVar != null) {
            fVar.a("audio.onLog", y.p(new Pair(AppMeasurementSdk.ConditionalUserProperty.VALUE, message)));
        } else {
            Intrinsics.k("globalEvents");
            throw null;
        }
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f8635b = context;
        Sh.f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        this.f8636c = fVar;
        Ae.d dVar = new Ae.d();
        dVar.f803a = this;
        dVar.f804b = new HashMap();
        this.f8637d = dVar;
        final int i10 = 0;
        new MethodChannel(fVar, "xyz.luan/audioplayers").b(new io.flutter.plugin.common.d(this) { // from class: Jm.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f8633b;

            {
                this.f8633b = this;
            }

            @Override // io.flutter.plugin.common.d
            public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
                switch (i10) {
                    case 0:
                        Intrinsics.d(call, "call");
                        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                        try {
                            new c(this.f8633b).invoke(call, aVar);
                            break;
                        } catch (Throwable th2) {
                            aVar.error("Unexpected AndroidAudioError", th2.getMessage(), th2);
                            return;
                        }
                    default:
                        Intrinsics.d(call, "call");
                        io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
                        try {
                            new d(this.f8633b).invoke(call, aVar2);
                            break;
                        } catch (Throwable th3) {
                            aVar2.error("Unexpected AndroidAudioError", th3.getMessage(), th3);
                        }
                }
            }
        });
        final int i11 = 1;
        new MethodChannel(fVar, "xyz.luan/audioplayers.global").b(new io.flutter.plugin.common.d(this) { // from class: Jm.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f8633b;

            {
                this.f8633b = this;
            }

            @Override // io.flutter.plugin.common.d
            public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
                switch (i11) {
                    case 0:
                        Intrinsics.d(call, "call");
                        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                        try {
                            new c(this.f8633b).invoke(call, aVar);
                            break;
                        } catch (Throwable th2) {
                            aVar.error("Unexpected AndroidAudioError", th2.getMessage(), th2);
                            return;
                        }
                    default:
                        Intrinsics.d(call, "call");
                        io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
                        try {
                            new d(this.f8633b).invoke(call, aVar2);
                            break;
                        } catch (Throwable th3) {
                            aVar2.error("Unexpected AndroidAudioError", th3.getMessage(), th3);
                        }
                }
            }
        });
        this.f8634a = new f(new j(fVar, "xyz.luan/audioplayers.global/events"));
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        ConcurrentHashMap concurrentHashMap = this.f8638e;
        Collection values = concurrentHashMap.values();
        Intrinsics.c(values, "<get-values>(...)");
        Iterator it = values.iterator();
        while (it.hasNext()) {
            ((m) it.next()).c();
        }
        concurrentHashMap.clear();
        Ae.d dVar = this.f8637d;
        if (dVar == null) {
            Intrinsics.k("soundPoolManager");
            throw null;
        }
        HashMap hashMap = (HashMap) dVar.f804b;
        Iterator it2 = hashMap.entrySet().iterator();
        while (it2.hasNext()) {
            ((l) ((Map.Entry) it2.next()).getValue()).a();
        }
        hashMap.clear();
        f fVar = this.f8634a;
        if (fVar == null) {
            Intrinsics.k("globalEvents");
            throw null;
        }
        Sh.h hVar = fVar.f8641b;
        if (hVar != null) {
            hVar.a();
            fVar.f8641b = null;
        }
        fVar.f8640a.a(null);
    }
}

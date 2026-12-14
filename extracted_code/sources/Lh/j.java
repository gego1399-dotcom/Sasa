package lh;

import Mg.r;
import Rd.A0;
import android.content.Context;
import dl.G0;
import dl.J;
import dl.W;
import il.o;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p4.SharedPreferencesC4562b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Llh/j;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "za/f", "token_secure_storage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class j implements Oh.b, io.flutter.plugin.common.d {

    /* renamed from: d, reason: collision with root package name */
    public static volatile SharedPreferencesC4562b f51474d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f51475e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f51476a;

    /* renamed from: b, reason: collision with root package name */
    public Context f51477b;

    /* renamed from: c, reason: collision with root package name */
    public final il.d f51478c;

    public j() {
        G0 d7 = J.d();
        C4061e c4061e = W.f42970a;
        this.f51478c = J.b(A0.L(d7, o.f47249a.f44245e));
    }

    public static final Object a(j jVar, String str, Cj.i iVar) {
        C4061e c4061e = W.f42970a;
        return J.C(ExecutorC4060d.f50774b, new r(jVar, str, null, 6), iVar);
    }

    public static final Object b(j jVar, String str, String str2, Cj.i iVar) {
        C4061e c4061e = W.f42970a;
        Object C9 = J.C(ExecutorC4060d.f50774b, new Li.b(jVar, str, str2, null, 6), iVar);
        return C9 == Bj.h.getCOROUTINE_SUSPENDED() ? C9 : Unit.INSTANCE;
    }

    public static final Object c(j jVar, String str, Cj.i iVar) {
        C4061e c4061e = W.f42970a;
        Object C9 = J.C(ExecutorC4060d.f50774b, new Qg.g(jVar, str, null, 19), iVar);
        return C9 == Bj.h.getCOROUTINE_SUSPENDED() ? C9 : Unit.INSTANCE;
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "token_secure_storage");
        this.f51476a = methodChannel;
        methodChannel.b(this);
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f51477b = context;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f51476a;
        if (methodChannel == null) {
            Intrinsics.k("channel");
            throw null;
        }
        methodChannel.b(null);
        J.h(this.f51478c, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        String str = call.f47337a;
        if (str != null) {
            int hashCode = str.hashCode();
            il.d dVar = this.f51478c;
            switch (hashCode) {
                case -1079806813:
                    if (str.equals("saveSegmentToken")) {
                        J.x(dVar, null, null, new h(call, this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case -1019563661:
                    if (str.equals("clearSegmentToken")) {
                        J.x(dVar, null, null, new i(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case -743113812:
                    if (str.equals("clearToken")) {
                        J.x(dVar, null, null, new e(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case -219465850:
                    if (str.equals("saveDeviceToken")) {
                        J.x(dVar, null, null, new C4162c(call, this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case 266025513:
                    if (str.equals("fetchDeviceToken")) {
                        J.x(dVar, null, null, new C4163d(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case 291035448:
                    if (str.equals("saveAccessToken")) {
                        J.x(dVar, null, null, new C4161b(call, this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case 336666806:
                    if (str.equals("clearDeviceToken")) {
                        J.x(dVar, null, null, new f(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case 524399238:
                    if (str.equals("segmentToken")) {
                        J.x(dVar, null, null, new g(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case 776526811:
                    if (str.equals("fetchAccessToken")) {
                        J.x(dVar, null, null, new C4160a(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
        Unit unit = Unit.INSTANCE;
    }
}

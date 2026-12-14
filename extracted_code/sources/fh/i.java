package fh;

import android.content.Context;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.PerseusParamsConfig;
import dl.J;
import dl.W;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lfh/i;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "perseus_analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class i implements Oh.b, io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public Context f44742a;

    /* renamed from: b, reason: collision with root package name */
    public MethodChannel f44743b;

    /* renamed from: c, reason: collision with root package name */
    public final il.d f44744c = J.b(W.f42970a);

    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(fh.i r4, io.flutter.plugin.common.a r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof fh.C3310a
            if (r0 == 0) goto L13
            r0 = r6
            fh.a r0 = (fh.C3310a) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            fh.a r0 = new fh.a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f44720l
            java.lang.Object r6 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r0.n
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            io.flutter.plugin.common.a r5 = r0.f44719k
            io.flutter.plugin.common.a r6 = r0.f44718j
            kotlin.ResultKt.a(r4)     // Catch: java.lang.Throwable -> L2d
            goto L49
        L2d:
            r4 = move-exception
            r5 = r6
            goto L4e
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.a(r4)
            r0.f44718j = r5     // Catch: java.lang.Throwable -> L4d
            r0.f44719k = r5     // Catch: java.lang.Throwable -> L4d
            r0.n = r2     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r4 = fh.p.c(r0)     // Catch: java.lang.Throwable -> L4d
            if (r4 != r6) goto L48
            return r6
        L48:
            r6 = r5
        L49:
            r5.success(r4)     // Catch: java.lang.Throwable -> L2d
            goto L5b
        L4d:
            r4 = move-exception
        L4e:
            java.lang.String r6 = r4.getMessage()
            java.lang.String r4 = kotlin.jvm.internal.k.X(r4)
            java.lang.String r0 = "unknownError"
            r5.error(r0, r6, r4)
        L5b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fh.i.a(fh.i, io.flutter.plugin.common.a, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(fh.i r4, io.flutter.plugin.common.a r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof fh.C3311b
            if (r0 == 0) goto L13
            r0 = r6
            fh.b r0 = (fh.C3311b) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            fh.b r0 = new fh.b
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f44723l
            java.lang.Object r6 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r0.n
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            io.flutter.plugin.common.a r5 = r0.f44722k
            io.flutter.plugin.common.a r6 = r0.f44721j
            kotlin.ResultKt.a(r4)     // Catch: java.lang.Throwable -> L2d
            goto L49
        L2d:
            r4 = move-exception
            r5 = r6
            goto L4e
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.a(r4)
            r0.f44721j = r5     // Catch: java.lang.Throwable -> L4d
            r0.f44722k = r5     // Catch: java.lang.Throwable -> L4d
            r0.n = r2     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r4 = fh.p.b(r0)     // Catch: java.lang.Throwable -> L4d
            if (r4 != r6) goto L48
            return r6
        L48:
            r6 = r5
        L49:
            r5.success(r4)     // Catch: java.lang.Throwable -> L2d
            goto L5b
        L4d:
            r4 = move-exception
        L4e:
            java.lang.String r6 = r4.getMessage()
            java.lang.String r4 = kotlin.jvm.internal.k.X(r4)
            java.lang.String r0 = "unknownError"
            r5.error(r0, r6, r4)
        L5b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fh.i.b(fh.i, io.flutter.plugin.common.a, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(fh.i r4, io.flutter.plugin.common.a r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof fh.c
            if (r0 == 0) goto L13
            r0 = r6
            fh.c r0 = (fh.c) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            fh.c r0 = new fh.c
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f44726l
            java.lang.Object r6 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r0.n
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            io.flutter.plugin.common.a r5 = r0.f44725k
            io.flutter.plugin.common.a r6 = r0.f44724j
            kotlin.ResultKt.a(r4)     // Catch: java.lang.Throwable -> L2d
            goto L49
        L2d:
            r4 = move-exception
            r5 = r6
            goto L4e
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.a(r4)
            r0.f44724j = r5     // Catch: java.lang.Throwable -> L4d
            r0.f44725k = r5     // Catch: java.lang.Throwable -> L4d
            r0.n = r2     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r4 = fh.p.d(r0)     // Catch: java.lang.Throwable -> L4d
            if (r4 != r6) goto L48
            return r6
        L48:
            r6 = r5
        L49:
            r5.success(r4)     // Catch: java.lang.Throwable -> L2d
            goto L5b
        L4d:
            r4 = move-exception
        L4e:
            java.lang.String r6 = r4.getMessage()
            java.lang.String r4 = kotlin.jvm.internal.k.X(r4)
            java.lang.String r0 = "unknownError"
            r5.error(r0, r6, r4)
        L5b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fh.i.c(fh.i, io.flutter.plugin.common.a, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(5:19|20|(1:22)|23|(1:25))|12|13|14))|28|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002d, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        r7.error("sendEventError", r5.getMessage(), kotlin.jvm.internal.k.X(r5));
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(fh.i r5, java.util.Map r6, io.flutter.plugin.common.a r7, Cj.c r8) {
        /*
            java.lang.String r0 = "method_channel_event_name"
            boolean r1 = r8 instanceof fh.h
            if (r1 == 0) goto L15
            r1 = r8
            fh.h r1 = (fh.h) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.m = r2
            goto L1a
        L15:
            fh.h r1 = new fh.h
            r1.<init>(r5, r8)
        L1a:
            java.lang.Object r5 = r1.f44740k
            java.lang.Object r8 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r1.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            io.flutter.plugin.common.a r7 = r1.f44739j
            kotlin.ResultKt.a(r5)     // Catch: java.lang.Exception -> L2d
            goto L56
        L2d:
            r5 = move-exception
            goto L5b
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r5)
            java.util.LinkedHashMap r5 = kotlin.collections.y.A(r6)     // Catch: java.lang.Exception -> L2d
            java.lang.Object r6 = r5.get(r0)     // Catch: java.lang.Exception -> L2d
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L2d
            if (r6 != 0) goto L48
            java.lang.String r6 = "N/A"
        L48:
            r5.remove(r0)     // Catch: java.lang.Exception -> L2d
            r1.f44739j = r7     // Catch: java.lang.Exception -> L2d
            r1.m = r3     // Catch: java.lang.Exception -> L2d
            java.lang.Object r5 = fh.p.e(r6, r5, r1)     // Catch: java.lang.Exception -> L2d
            if (r5 != r8) goto L56
            return r8
        L56:
            r5 = 0
            r7.success(r5)     // Catch: java.lang.Exception -> L2d
            goto L68
        L5b:
            java.lang.String r6 = r5.getMessage()
            java.lang.String r5 = kotlin.jvm.internal.k.X(r5)
            java.lang.String r8 = "sendEventError"
            r7.error(r8, r6, r5)
        L68:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: fh.i.d(fh.i, java.util.Map, io.flutter.plugin.common.a, Cj.c):java.lang.Object");
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        this.f44743b = new MethodChannel(flutterPluginBinding.f47278c, "perseus_analytics");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f44742a = context;
        MethodChannel methodChannel = this.f44743b;
        if (methodChannel != null) {
            methodChannel.b(this);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f44743b;
        if (methodChannel == null) {
            Intrinsics.k("channel");
            throw null;
        }
        methodChannel.b(null);
        J.h(this.f44744c, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        String str = call.f47337a;
        Object obj = call.f47338b;
        if (str != null) {
            int hashCode = str.hashCode();
            il.d dVar = this.f44744c;
            switch (hashCode) {
                case -1551391069:
                    if (str.equals("getHitMatchId")) {
                        J.x(dVar, null, null, new f(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case -1308658756:
                    if (str.equals("getClientId")) {
                        J.x(dVar, null, null, new e(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case -137378029:
                    if (str.equals("perseusPushEvent")) {
                        J.x(dVar, null, null, new g(this, call, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case 598192027:
                    if (str.equals("getSessionId")) {
                        J.x(dVar, null, null, new d(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    break;
                case 645367112:
                    if (str.equals("setUserId")) {
                        String str2 = obj instanceof String ? (String) obj : null;
                        if (str2 != null) {
                            try {
                                boolean z5 = p.f44763a;
                                PerseusApp.setUserId(str2);
                                ((io.flutter.plugin.common.a) result).success(null);
                            } catch (Exception e10) {
                                ((io.flutter.plugin.common.a) result).error("setUserIdError", e10.getMessage(), kotlin.jvm.internal.k.X(e10));
                            }
                        } else {
                            ((io.flutter.plugin.common.a) result).success(null);
                        }
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 966193479:
                    if (str.equals("configurePerseus")) {
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        Map map = (Map) obj;
                        Context context = this.f44742a;
                        if (context == null) {
                            Intrinsics.k("applicationContext");
                            throw null;
                        }
                        try {
                            String valueOf = String.valueOf(map.get("advertisingId"));
                            String valueOf2 = String.valueOf(map.get("appId"));
                            String valueOf3 = String.valueOf(map.get("appName"));
                            String valueOf4 = String.valueOf(map.get("appVersionName"));
                            String valueOf5 = String.valueOf(map.get("adjustId"));
                            String valueOf6 = String.valueOf(map.get("uaId"));
                            String valueOf7 = String.valueOf(map.get("entity"));
                            Object obj2 = map.get("debuggable");
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                            p.a(context, new PerseusParamsConfig(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, valueOf6, valueOf7, ((Boolean) obj2).booleanValue(), String.valueOf(map.get("baseUrl")), 100, 30L, String.valueOf(map.get("countryCode")), String.valueOf(map.get("userId")), String.valueOf(map.get("globalEntityId")), null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67092480, null));
                            ((io.flutter.plugin.common.a) result).success(null);
                        } catch (Exception e11) {
                            ((io.flutter.plugin.common.a) result).error("initializationError", e11.getMessage(), kotlin.jvm.internal.k.X(e11));
                        }
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                    break;
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
        Unit unit3 = Unit.INSTANCE;
    }
}

package Yg;

import a.AbstractC1046a;
import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import com.huawei.hms.flutter.map.constants.Param;
import com.talabat.live_activity_plugin.LiveNotificationService;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LYg/e;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "live_activity_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class e implements Oh.b, io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f18857a;

    /* renamed from: b, reason: collision with root package name */
    public Context f18858b;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        this.f18858b = flutterPluginBinding.f47276a;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "com.talabat.flutter/live_activity_plugin");
        this.f18857a = methodChannel;
        methodChannel.b(this);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f18857a;
        if (methodChannel != null) {
            methodChannel.b(null);
        }
        this.f18857a = null;
        this.f18858b = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        List k10;
        Intrinsics.d(call, "call");
        Object obj = call.f47338b;
        String str = call.f47337a;
        if (str != null) {
            switch (str.hashCode()) {
                case -1203308616:
                    if (str.equals("showLiveActivity")) {
                        Context context = this.f18858b;
                        if (context == null) {
                            ((io.flutter.plugin.common.a) result).error("NO_CONTEXT", "Application context unavailable", null);
                            return;
                        }
                        try {
                            Map map = (Map) obj;
                            if (map == null) {
                                ((io.flutter.plugin.common.a) result).error("INVALID_ARGUMENTS", "Arguments cannot be null", null);
                                return;
                            }
                            d B10 = AbstractC1046a.B(map);
                            ConcurrentLinkedQueue concurrentLinkedQueue = LiveNotificationService.f41525c;
                            ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(android.support.v4.media.session.a.G(context, B10)));
                            return;
                        } catch (Exception e10) {
                            Log.e("LiveNotificationPlugin", "showLiveActivity failed", e10);
                            String message = e10.getMessage();
                            if (message == null) {
                                message = e10.getClass().getSimpleName();
                            }
                            ((io.flutter.plugin.common.a) result).error("SHOW_FAILED", message, null);
                            return;
                        }
                    }
                    break;
                case -791215228:
                    if (str.equals("updateLiveActivity")) {
                        Context context2 = this.f18858b;
                        if (context2 == null) {
                            ((io.flutter.plugin.common.a) result).error("NO_CONTEXT", "Application context unavailable", null);
                            return;
                        }
                        try {
                            Map map2 = (Map) obj;
                            if (map2 == null) {
                                ((io.flutter.plugin.common.a) result).error("INVALID_ARGUMENTS", "Arguments cannot be null", null);
                                return;
                            }
                            d B11 = AbstractC1046a.B(map2);
                            ConcurrentLinkedQueue concurrentLinkedQueue2 = LiveNotificationService.f41525c;
                            if (android.support.v4.media.session.a.y(B11.a())) {
                                boolean G5 = android.support.v4.media.session.a.G(context2, B11);
                                ((io.flutter.plugin.common.a) result).success(y.q(new Pair("result", G5 ? "success" : "failure"), new Pair(Param.REASON, G5 ? "Live activity updated successfully" : "Native Android update failed")));
                                return;
                            } else {
                                ((io.flutter.plugin.common.a) result).error("NOT_FOUND", "No active notification for orderId=" + B11.a(), null);
                                return;
                            }
                        } catch (Exception e11) {
                            String message2 = e11.getMessage();
                            if (message2 == null) {
                                message2 = e11.getClass().getSimpleName();
                            }
                            ((io.flutter.plugin.common.a) result).error("UPDATE_FAILED", message2, null);
                            return;
                        }
                    }
                    break;
                case -762972516:
                    if (str.equals("cleanupAllActiveLiveActivities")) {
                        try {
                            Context context3 = this.f18858b;
                            if (context3 == null) {
                                k10 = CollectionsKt.emptyList();
                            } else {
                                ConcurrentLinkedQueue concurrentLinkedQueue3 = LiveNotificationService.f41525c;
                                k10 = android.support.v4.media.session.a.k(context3);
                            }
                            ((io.flutter.plugin.common.a) result).success(k10);
                            return;
                        } catch (Exception e12) {
                            String message3 = e12.getMessage();
                            if (message3 == null) {
                                message3 = e12.getClass().getSimpleName();
                            }
                            ((io.flutter.plugin.common.a) result).error("CLEANUP_FAILED", message3, null);
                            return;
                        }
                    }
                    break;
                case 858987432:
                    if (str.equals("canShowLiveActivity")) {
                        Context context4 = this.f18858b;
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(context4 != null && NotificationManagerCompat.from(context4).areNotificationsEnabled()));
                        return;
                    }
                    break;
                case 1095363444:
                    if (str.equals("canUpdateLiveActivity")) {
                        try {
                            String str2 = (String) call.a("orderId");
                            if (str2 == null) {
                                ((io.flutter.plugin.common.a) result).error("INVALID_ARGUMENTS", "orderId is required", null);
                                return;
                            } else {
                                ConcurrentLinkedQueue concurrentLinkedQueue4 = LiveNotificationService.f41525c;
                                ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(android.support.v4.media.session.a.y(str2)));
                                return;
                            }
                        } catch (Exception e13) {
                            String message4 = e13.getMessage();
                            if (message4 == null) {
                                message4 = e13.getClass().getSimpleName();
                            }
                            ((io.flutter.plugin.common.a) result).error("CHECK_FAILED", message4, null);
                            return;
                        }
                    }
                    break;
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }
}

package Rh;

import android.util.Log;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.protocol.User;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class q implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ae.d f14536a;

    public q(Ae.d dVar) {
        this.f14536a = dVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Object obj;
        Ae.d dVar = this.f14536a;
        if (((s) dVar.f804b) == null) {
            return;
        }
        String str = methodCall.f47337a;
        obj = methodCall.f47338b;
        str.getClass();
        switch (str) {
            case "create":
                Map map = (Map) obj;
                boolean z5 = map.containsKey("hybrid") && ((Boolean) map.get("hybrid")).booleanValue();
                ByteBuffer wrap = map.containsKey("params") ? ByteBuffer.wrap((byte[]) map.get("params")) : null;
                try {
                    if (z5) {
                        ((s) dVar.f804b).t(n.b((String) map.get("viewType"), wrap, ((Integer) map.get(User.JsonKeys.ID)).intValue(), ((Integer) map.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)).intValue()));
                        ((io.flutter.plugin.common.a) result).success(null);
                        return;
                    }
                    boolean z6 = map.containsKey("hybridFallback") && ((Boolean) map.get("hybridFallback")).booleanValue();
                    long a2 = ((s) dVar.f804b).a(n.c(((Integer) map.get(User.JsonKeys.ID)).intValue(), (String) map.get("viewType"), map.containsKey("top") ? ((Double) map.get("top")).doubleValue() : 0.0d, map.containsKey("left") ? ((Double) map.get("left")).doubleValue() : 0.0d, ((Double) map.get(Param.WIDTH)).doubleValue(), ((Double) map.get(Param.HEIGHT)).doubleValue(), ((Integer) map.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)).intValue(), z6, wrap));
                    if (a2 != -2) {
                        ((io.flutter.plugin.common.a) result).success(Long.valueOf(a2));
                        return;
                    } else {
                        if (!z6) {
                            throw new AssertionError("Platform view attempted to fall back to hybrid mode when not requested.");
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        return;
                    }
                } catch (IllegalStateException e10) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e10), null);
                    return;
                }
            case "offset":
                Map map2 = (Map) obj;
                try {
                    ((s) dVar.f804b).B(((Integer) map2.get(User.JsonKeys.ID)).intValue(), ((Double) map2.get("top")).doubleValue(), ((Double) map2.get("left")).doubleValue());
                    ((io.flutter.plugin.common.a) result).success(null);
                    return;
                } catch (IllegalStateException e11) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e11), null);
                    return;
                }
            case "resize":
                Map map3 = (Map) obj;
                try {
                    ((s) dVar.f804b).z(new r(((Integer) map3.get(User.JsonKeys.ID)).intValue(), ((Double) map3.get(Param.WIDTH)).doubleValue(), ((Double) map3.get(Param.HEIGHT)).doubleValue()), new p((io.flutter.plugin.common.a) result, 0));
                    return;
                } catch (IllegalStateException e12) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e12), null);
                    return;
                }
            case "clearFocus":
                try {
                    ((s) dVar.f804b).J(((Integer) obj).intValue());
                    ((io.flutter.plugin.common.a) result).success(null);
                    return;
                } catch (IllegalStateException e13) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e13), null);
                    return;
                }
            case "synchronizeToNativeViewHierarchy":
                try {
                    ((s) dVar.f804b).c(((Boolean) obj).booleanValue());
                    ((io.flutter.plugin.common.a) result).success(null);
                    return;
                } catch (IllegalStateException e14) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e14), null);
                    return;
                }
            case "touch":
                List list = (List) obj;
                try {
                    ((s) dVar.f804b).l(new o(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                    ((io.flutter.plugin.common.a) result).success(null);
                    return;
                } catch (IllegalStateException e15) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e15), null);
                    return;
                }
            case "setDirection":
                Map map4 = (Map) obj;
                try {
                    ((s) dVar.f804b).f(((Integer) map4.get(User.JsonKeys.ID)).intValue(), ((Integer) map4.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)).intValue());
                    ((io.flutter.plugin.common.a) result).success(null);
                    return;
                } catch (IllegalStateException e16) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e16), null);
                    return;
                }
            case "dispose":
                try {
                    ((s) dVar.f804b).s(((Integer) ((Map) obj).get(User.JsonKeys.ID)).intValue());
                    ((io.flutter.plugin.common.a) result).success(null);
                    return;
                } catch (IllegalStateException e17) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e17), null);
                    return;
                }
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                return;
        }
    }
}

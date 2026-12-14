package Rh;

import android.util.Log;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.protocol.User;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class t implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ae.d f14540a;

    public t(Ae.d dVar) {
        this.f14540a = dVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Object obj;
        Ae.d dVar = this.f14540a;
        if (((Zg.a) dVar.f804b) == null) {
            return;
        }
        String str = methodCall.f47337a;
        obj = methodCall.f47338b;
        str.getClass();
        switch (str) {
            case "create":
                Map map = (Map) obj;
                try {
                    ((Zg.a) dVar.f804b).n(n.a((String) map.get("viewType"), map.containsKey("params") ? ByteBuffer.wrap((byte[]) map.get("params")) : null, ((Integer) map.get(User.JsonKeys.ID)).intValue(), ((Integer) map.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)).intValue()));
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (IllegalStateException e10) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e10), null);
                    return;
                }
            case "clearFocus":
                try {
                    ((Zg.a) dVar.f804b).J(((Integer) obj).intValue());
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (IllegalStateException e11) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e11), null);
                    return;
                }
            case "touch":
                List list = (List) obj;
                try {
                    ((Zg.a) dVar.f804b).l(new o(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (IllegalStateException e12) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e12), null);
                    return;
                }
            case "setDirection":
                Map map2 = (Map) obj;
                try {
                    ((Zg.a) dVar.f804b).f(((Integer) map2.get(User.JsonKeys.ID)).intValue(), ((Integer) map2.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)).intValue());
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (IllegalStateException e13) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e13), null);
                    return;
                }
            case "isSurfaceControlEnabled":
                FlutterJNI flutterJNI = ((io.flutter.plugin.platform.q) ((Zg.a) dVar.f804b).f19319b).f47450e;
                ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(flutterJNI != null ? flutterJNI.IsSurfaceControlEnabled() : false));
                break;
            case "dispose":
                try {
                    ((Zg.a) dVar.f804b).s(((Integer) ((Map) obj).get(User.JsonKeys.ID)).intValue());
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (IllegalStateException e14) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, Log.getStackTraceString(e14), null);
                    return;
                }
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                break;
        }
    }
}

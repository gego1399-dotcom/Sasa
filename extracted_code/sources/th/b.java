package th;

import Hh.AbstractActivityC0457m;
import Hh.ComponentCallbacks2C0456l;
import Hh.n;
import Hh.w;
import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import g2.ChoreographerFrameCallbackC3348a;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f55232a = false;

    /* renamed from: b, reason: collision with root package name */
    public static Handler f55233b;

    /* renamed from: c, reason: collision with root package name */
    public static Handler f55234c;

    public static void a(Activity activity, MethodChannel methodChannel, io.flutter.plugin.common.a aVar) {
        w wVar = activity instanceof AbstractActivityC0457m ? (w) activity.findViewById(ComponentCallbacks2C0456l.f6580H) : null;
        if (wVar == null) {
            aVar.error("Could not copy the pixels", "FlutterView is null", null);
            return;
        }
        if (!f55232a) {
            aVar.error("Could not copy the pixels", "Flutter surface must be converted to image first", null);
            return;
        }
        methodChannel.a("scheduleFrame", null, null);
        if (f55233b == null) {
            HandlerThread handlerThread = new HandlerThread("screenshot");
            handlerThread.start();
            f55233b = new Handler(handlerThread.getLooper());
        }
        if (f55234c == null) {
            f55234c = new Handler(Looper.getMainLooper());
        }
        Handler handler = f55233b;
        Handler handler2 = f55234c;
        n nVar = wVar.f6620e;
        Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC3348a(1, new RunnableC4886a(nVar != null ? nVar.c() : false, wVar, aVar, handler, handler2, 0)));
    }

    public static void b(Activity activity) {
        w wVar = activity instanceof AbstractActivityC0457m ? (w) activity.findViewById(ComponentCallbacks2C0456l.f6580H) : null;
        if (wVar == null || f55232a) {
            return;
        }
        wVar.a();
        f55232a = true;
    }

    public static void c(Activity activity) {
        w wVar = activity instanceof AbstractActivityC0457m ? (w) activity.findViewById(ComponentCallbacks2C0456l.f6580H) : null;
        if (wVar == null || !f55232a) {
            return;
        }
        wVar.e(new Fa.b(12));
    }
}

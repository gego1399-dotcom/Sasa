package Na;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import nc.C4415t;
import nc.J0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Na.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0623t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10709a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10710b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10711c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10712d;

    public /* synthetic */ RunnableC0623t(Context context, String str, String str2) {
        this.f10710b = context;
        this.f10711c = str;
        this.f10712d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        switch (this.f10709a) {
            case 0:
                String str = this.f10711c;
                Context context = this.f10710b;
                String str2 = this.f10712d;
                JSONObject a2 = AbstractC0624u.a();
                if (a2.length() != 0) {
                    AbstractC0624u.d(str, a2);
                    context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str2, a2.toString()).apply();
                    AbstractC0624u.f10716d = Long.valueOf(System.currentTimeMillis());
                }
                AbstractC0624u.e();
                AbstractC0624u.f10713a.set(false);
                return;
            default:
                Context context2 = this.f10710b;
                String str3 = this.f10711c;
                String str4 = this.f10712d;
                z zVar = z.f10739a;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
                C0626w c0626w = null;
                String string = sharedPreferences.getString(str3, null);
                if (!P4.y.l0(string)) {
                    if (string == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException unused) {
                        HashSet hashSet = ya.o.f58431a;
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        c0626w = z.d(str4, jSONObject);
                    }
                }
                JSONObject a10 = z.a();
                z.d(str4, a10);
                sharedPreferences.edit().putString(str3, a10.toString()).apply();
                if (c0626w != null) {
                    String str5 = c0626w.f10728i;
                    if (!z.f10744f && str5.length() > 0) {
                        z.f10744f = true;
                        Log.w("z", str5);
                    }
                }
                JSONObject a11 = AbstractC0624u.a();
                ya.o.a().getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{str4}, 1)), a11.toString()).apply();
                AbstractC0624u.d(str4, a11);
                J0 j02 = Ha.g.f6305a;
                Context a12 = ya.o.a();
                String b7 = ya.o.b();
                if (ya.E.a()) {
                    if (a12 instanceof Application) {
                        Application application = (Application) a12;
                        if (!ya.o.n.get()) {
                            throw new ya.i("The Facebook sdk must be initialized before calling activateApp");
                        }
                        ReentrantReadWriteLock reentrantReadWriteLock = za.c.f59081a;
                        if (!za.c.f59083c) {
                            if (za.j.f59113c == null) {
                                C4415t.h();
                            }
                            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = za.j.f59113c;
                            if (scheduledThreadPoolExecutor == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            scheduledThreadPoolExecutor.execute(new Aa.a(10));
                        }
                        if (!za.q.f59137c.get()) {
                            za.q.f59135a.a();
                        }
                        Context applicationContext = application.getApplicationContext();
                        if (applicationContext != null) {
                            ya.o.c().execute(new io.sentry.android.core.internal.util.n(6, applicationContext, b7));
                            C0622s c0622s = C0622s.f10707a;
                            if (C0622s.b(EnumC0621q.OnDeviceEventProcessing) && Ja.a.a()) {
                                ya.o.c().execute(new Aa.c(14, ya.o.a(), b7));
                            }
                        }
                        Ha.d.c(application, b7);
                    } else {
                        Log.w("Ha.g", "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
                    }
                }
                z.f10742d.set(z.f10741c.containsKey(str4) ? EnumC0628y.f10736c : EnumC0628y.f10737d);
                zVar.e();
                return;
        }
    }

    public /* synthetic */ RunnableC0623t(String str, Context context, String str2) {
        this.f10711c = str;
        this.f10710b = context;
        this.f10712d = str2;
    }
}

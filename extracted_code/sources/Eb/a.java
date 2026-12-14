package Eb;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import bc.AbstractC1514a;
import com.google.android.gms.cloudmessaging.zzd;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import tc.C4874j;
import tc.C4881q;
import y.U;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: h, reason: collision with root package name */
    public static int f4159h;

    /* renamed from: i, reason: collision with root package name */
    public static PendingIntent f4160i;

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f4161j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b, reason: collision with root package name */
    public final Context f4163b;

    /* renamed from: c, reason: collision with root package name */
    public final E3.g f4164c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f4165d;

    /* renamed from: f, reason: collision with root package name */
    public Messenger f4167f;

    /* renamed from: g, reason: collision with root package name */
    public zzd f4168g;

    /* renamed from: a, reason: collision with root package name */
    public final U f4162a = new U(0);

    /* renamed from: e, reason: collision with root package name */
    public final Messenger f4166e = new Messenger(new d(this, Looper.getMainLooper()));

    public a(Context context) {
        this.f4163b = context;
        this.f4164c = new E3.g(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f4165d = scheduledThreadPoolExecutor;
    }

    public final C4881q a(Bundle bundle) {
        String num;
        synchronized (a.class) {
            int i10 = f4159h;
            f4159h = i10 + 1;
            num = Integer.toString(i10);
        }
        C4874j c4874j = new C4874j();
        synchronized (this.f4162a) {
            this.f4162a.put(num, c4874j);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f4164c.e() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.f4163b;
        synchronized (a.class) {
            try {
                if (f4160i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f4160i = PendingIntent.getBroadcast(context, 0, intent2, AbstractC1514a.f22982a);
                }
                intent.putExtra("app", f4160i);
            } finally {
            }
        }
        intent.putExtra("kid", "|ID|" + num + HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.f4166e);
        if (this.f4167f != null || this.f4168g != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f4167f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    Messenger messenger2 = this.f4168g.f28681a;
                    messenger2.getClass();
                    messenger2.send(obtain);
                }
            } catch (RemoteException unused) {
                Log.isLoggable("Rpc", 3);
            }
            c4874j.f55147a.b(p.f4204a, new com.google.android.gms.auth.api.signin.internal.i(this, num, this.f4165d.schedule(new Dc.f(2, c4874j), 30L, TimeUnit.SECONDS), 5));
            return c4874j.f55147a;
        }
        if (this.f4164c.e() == 2) {
            this.f4163b.sendBroadcast(intent);
        } else {
            this.f4163b.startService(intent);
        }
        c4874j.f55147a.b(p.f4204a, new com.google.android.gms.auth.api.signin.internal.i(this, num, this.f4165d.schedule(new Dc.f(2, c4874j), 30L, TimeUnit.SECONDS), 5));
        return c4874j.f55147a;
    }

    public final void b(Bundle bundle, String str) {
        synchronized (this.f4162a) {
            try {
                C4874j c4874j = (C4874j) this.f4162a.remove(str);
                if (c4874j != null) {
                    c4874j.b(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

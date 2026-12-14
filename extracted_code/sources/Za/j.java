package za;

import Na.AbstractC0624u;
import Na.D;
import P4.y;
import Rd.A0;
import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;
import org.json.JSONException;
import ya.A;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f59113c;

    /* renamed from: d, reason: collision with root package name */
    public static final Object f59114d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static String f59115e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f59116f;

    /* renamed from: a, reason: collision with root package name */
    public final String f59117a;

    /* renamed from: b, reason: collision with root package name */
    public final C5410b f59118b;

    public j(String str, String str2) {
        A0.R();
        this.f59117a = str;
        Date date = AccessToken.f26711l;
        AccessToken y6 = Vb.c.y();
        if (y6 == null || new Date().after(y6.f26712a) || !(str2 == null || Intrinsics.areEqual(str2, y6.f26719h))) {
            if (str2 == null) {
                ya.o.a();
                str2 = ya.o.b();
            }
            this.f59118b = new C5410b(null, str2);
        } else {
            this.f59118b = new C5410b(y6.f26716e, ya.o.b());
        }
        C4415t.h();
    }

    public final void a(String str, Double d7, Bundle bundle, boolean z5, UUID uuid) {
        if (str == null || str.length() == 0) {
            return;
        }
        AtomicBoolean atomicBoolean = AbstractC0624u.f10713a;
        boolean b7 = AbstractC0624u.b("app_events_killswitch", ya.o.b(), false);
        A a2 = A.f58366c;
        if (b7) {
            io.sentry.util.g gVar = D.f10601c;
            io.sentry.util.g.m(a2, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
            return;
        }
        try {
            Ga.a.d(bundle, str);
            Ga.c.a(bundle);
            boolean z6 = false;
            String str2 = this.f59117a;
            if (Ha.d.f6299j == 0) {
                z6 = true;
            }
            C4415t.c(new e(str2, str, d7, bundle, z5, z6, uuid), this.f59118b);
        } catch (JSONException e10) {
            io.sentry.util.g gVar2 = D.f10601c;
            io.sentry.util.g.m(a2, "AppEvents", "JSON encoding for app event failed: '%s'", e10.toString());
        } catch (ya.i e11) {
            io.sentry.util.g gVar3 = D.f10601c;
            io.sentry.util.g.m(a2, "AppEvents", "Invalid app event: %s", e11.toString());
        }
    }

    public j(Context context, String str) {
        this(y.X(context), str);
    }
}

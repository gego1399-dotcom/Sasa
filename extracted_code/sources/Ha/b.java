package Ha;

import C2.C0210c;
import Na.C0626w;
import Na.z;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import nc.J0;
import ya.E;
import ya.o;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6287a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6288b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6289c;

    public /* synthetic */ b(int i10, long j10, String str) {
        this.f6287a = i10;
        this.f6288b = j10;
        this.f6289c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f6287a;
        long j10 = this.f6288b;
        switch (i10) {
            case 0:
                String str = this.f6289c;
                if (d.f6295f == null) {
                    d.f6295f = new C0210c(Long.valueOf(j10), null);
                }
                C0210c c0210c = d.f6295f;
                if (c0210c != null) {
                    c0210c.f2324c = Long.valueOf(j10);
                }
                int i11 = 1;
                if (d.f6294e.get() <= 0) {
                    b bVar = new b(i11, j10, str);
                    synchronized (d.f6293d) {
                        ScheduledExecutorService scheduledExecutorService = d.f6291b;
                        z zVar = z.f10739a;
                        d.f6292c = scheduledExecutorService.schedule(bVar, z.b(o.b()) == null ? 60 : r8.f10721b, TimeUnit.SECONDS);
                        Unit unit = Unit.INSTANCE;
                    }
                }
                long j11 = d.f6298i;
                long j12 = j11 > 0 ? (j10 - j11) / 1000 : 0L;
                J0 j02 = g.f6305a;
                Context a2 = o.a();
                C0626w f6 = z.f(o.b(), false);
                if (f6 != null && f6.f10723d && j12 > 0) {
                    za.j jVar = new za.j(a2, (String) null);
                    Bundle bundle = new Bundle(1);
                    bundle.putCharSequence("fb_aa_time_spent_view_name", str);
                    double d7 = j12;
                    if (E.a()) {
                        jVar.a("fb_aa_time_spent_on_view", Double.valueOf(d7), bundle, false, d.b());
                    }
                }
                C0210c c0210c2 = d.f6295f;
                if (c0210c2 == null) {
                    return;
                }
                c0210c2.g();
                return;
            default:
                String str2 = this.f6289c;
                if (d.f6295f == null) {
                    d.f6295f = new C0210c(Long.valueOf(j10), null);
                }
                if (d.f6294e.get() <= 0) {
                    String[] strArr = k.f6314a;
                    k.f(str2, d.f6295f, d.f6297h);
                    SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(o.a()).edit();
                    edit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
                    edit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
                    edit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
                    edit.remove("com.facebook.appevents.SessionInfo.sessionId");
                    edit.apply();
                    SharedPreferences.Editor edit2 = PreferenceManager.getDefaultSharedPreferences(o.a()).edit();
                    edit2.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
                    edit2.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
                    edit2.apply();
                    d.f6295f = null;
                }
                synchronized (d.f6293d) {
                    d.f6292c = null;
                    Unit unit2 = Unit.INSTANCE;
                }
                return;
        }
    }
}

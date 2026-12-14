package androidx.work.impl.background.systemjob;

import A.B;
import Ae.d;
import Bd.o;
import F1.a;
import I2.a0;
import O4.C0640g;
import O4.y;
import P4.C0686e;
import P4.C0692k;
import P4.InterfaceC0683b;
import P4.w;
import R4.e;
import W4.i;
import Y4.b;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC0683b {

    /* renamed from: e, reason: collision with root package name */
    public static final String f22602e = y.d("SystemJobService");

    /* renamed from: a, reason: collision with root package name */
    public w f22603a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f22604b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final C0640g f22605c = new C0640g(1);

    /* renamed from: d, reason: collision with root package name */
    public d f22606d;

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(B.m("Cannot invoke ", str, " on a background thread"));
        }
    }

    public static i b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new i(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // P4.InterfaceC0683b
    public final void e(i iVar, boolean z5) {
        a("onExecuted");
        y c2 = y.c();
        String str = iVar.f17570a;
        c2.getClass();
        JobParameters jobParameters = (JobParameters) this.f22604b.remove(iVar);
        this.f22605c.d(iVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z5);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            w a2 = w.a(getApplicationContext());
            this.f22603a = a2;
            C0686e c0686e = a2.f12335f;
            this.f22606d = new d(c0686e, a2.f12333d);
            c0686e.a(this);
        } catch (IllegalStateException e10) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
            }
            y.c().e(f22602e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        w wVar = this.f22603a;
        if (wVar != null) {
            C0686e c0686e = wVar.f12335f;
            synchronized (c0686e.f12287k) {
                c0686e.f12286j.remove(this);
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        if (this.f22603a == null) {
            y.c().getClass();
            jobFinished(jobParameters, true);
            return false;
        }
        i b7 = b(jobParameters);
        if (b7 == null) {
            y.c().a(f22602e, "WorkSpec id not found!");
            return false;
        }
        HashMap hashMap = this.f22604b;
        if (hashMap.containsKey(b7)) {
            y c2 = y.c();
            b7.toString();
            c2.getClass();
            return false;
        }
        y c4 = y.c();
        b7.toString();
        c4.getClass();
        hashMap.put(b7, jobParameters);
        int i10 = Build.VERSION.SDK_INT;
        o oVar = new o(8);
        if (jobParameters.getTriggeredContentUris() != null) {
            oVar.f1974c = Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            oVar.f1973b = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        if (i10 >= 28) {
            oVar.f1975d = a.f(jobParameters);
        }
        d dVar = this.f22606d;
        C0692k f6 = this.f22605c.f(b7);
        dVar.getClass();
        Y4.a aVar = (Y4.a) dVar.f804b;
        a0 a0Var = new a0(dVar, f6, oVar, 3);
        aVar.getClass();
        ((b) aVar).f18632a.execute(a0Var);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean contains;
        a("onStopJob");
        if (this.f22603a == null) {
            y.c().getClass();
            return true;
        }
        i b7 = b(jobParameters);
        if (b7 == null) {
            y.c().a(f22602e, "WorkSpec id not found!");
            return false;
        }
        y c2 = y.c();
        b7.toString();
        c2.getClass();
        this.f22604b.remove(b7);
        C0692k d7 = this.f22605c.d(b7);
        if (d7 != null) {
            int a2 = Build.VERSION.SDK_INT >= 31 ? e.a(jobParameters) : -512;
            d dVar = this.f22606d;
            dVar.getClass();
            dVar.z(d7, a2);
        }
        C0686e c0686e = this.f22603a.f12335f;
        String str = b7.f17570a;
        synchronized (c0686e.f12287k) {
            contains = c0686e.f12285i.contains(str);
        }
        return !contains;
    }
}

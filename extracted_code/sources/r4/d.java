package R4;

import A2.k;
import C5.g;
import C5.q;
import O4.C0635b;
import O4.H;
import O4.J;
import O4.y;
import P4.InterfaceC0688g;
import W4.h;
import W4.i;
import W4.o;
import W4.p;
import W4.u;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import j0.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d implements InterfaceC0688g {

    /* renamed from: f, reason: collision with root package name */
    public static final String f13749f = y.d("SystemJobScheduler");

    /* renamed from: a, reason: collision with root package name */
    public final Context f13750a;

    /* renamed from: b, reason: collision with root package name */
    public final JobScheduler f13751b;

    /* renamed from: c, reason: collision with root package name */
    public final c f13752c;

    /* renamed from: d, reason: collision with root package name */
    public final WorkDatabase f13753d;

    /* renamed from: e, reason: collision with root package name */
    public final C0635b f13754e;

    public d(Context context, WorkDatabase workDatabase, C0635b c0635b) {
        JobScheduler b7 = b.b(context);
        c cVar = new c(context, c0635b.f11102d, c0635b.f11110l);
        this.f13750a = context;
        this.f13751b = b7;
        this.f13752c = cVar;
        this.f13753d = workDatabase;
        this.f13754e = c0635b;
    }

    public static void a(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th2) {
            y.c().b(f13749f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th2);
        }
    }

    public static ArrayList e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> a2 = b.a(jobScheduler);
        if (a2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(a2.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : a2) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static i f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new i(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // P4.InterfaceC0688g
    public final void b(String workSpecId) {
        ArrayList arrayList;
        Context context = this.f13750a;
        JobScheduler jobScheduler = this.f13751b;
        ArrayList e10 = e(context, jobScheduler);
        if (e10 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            Iterator it = e10.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                i f6 = f(jobInfo);
                if (f6 != null && workSpecId.equals(f6.f17570a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a(jobScheduler, ((Integer) it2.next()).intValue());
        }
        h d7 = this.f13753d.d();
        d7.getClass();
        Intrinsics.d(workSpecId, "workSpecId");
        k.O(d7.f17568a, false, true, new g(workSpecId, 14));
    }

    @Override // P4.InterfaceC0688g
    public final void c(o... oVarArr) {
        int intValue;
        C0635b c0635b = this.f13754e;
        WorkDatabase workDatabase = this.f13753d;
        final X4.d dVar = new X4.d(workDatabase, 0);
        for (o oVar : oVarArr) {
            workDatabase.beginTransaction();
            try {
                u g8 = workDatabase.g();
                String str = oVar.f17583a;
                o c2 = g8.c(str);
                String str2 = f13749f;
                if (c2 == null) {
                    y.c().e(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.setTransactionSuccessful();
                } else if (c2.f17584b != J.f11079a) {
                    y.c().e(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.setTransactionSuccessful();
                } else {
                    i v10 = Vb.c.v(oVar);
                    W4.g a2 = workDatabase.d().a(v10);
                    if (a2 != null) {
                        intValue = a2.f17567c;
                    } else {
                        c0635b.getClass();
                        final int i10 = c0635b.f11107i;
                        Object runInTransaction = dVar.f18277a.runInTransaction((Callable<Object>) new Callable() { // from class: X4.c
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = d.this.f18277a;
                                Long a10 = workDatabase2.c().a("next_job_scheduler_id");
                                int i11 = 0;
                                int longValue = a10 != null ? (int) a10.longValue() : 0;
                                workDatabase2.c().b(new W4.d("next_job_scheduler_id", Long.valueOf(longValue == Integer.MAX_VALUE ? 0 : longValue + 1)));
                                if (longValue < 0 || longValue > i10) {
                                    workDatabase2.c().b(new W4.d("next_job_scheduler_id", Long.valueOf(1)));
                                } else {
                                    i11 = longValue;
                                }
                                return Integer.valueOf(i11);
                            }
                        });
                        Intrinsics.c(runInTransaction, "runInTransaction(...)");
                        intValue = ((Number) runInTransaction).intValue();
                    }
                    if (a2 == null) {
                        W4.g gVar = new W4.g(v10.f17570a, v10.f17571b, intValue);
                        h d7 = workDatabase.d();
                        d7.getClass();
                        k.O(d7.f17568a, false, true, new q(5, d7, gVar));
                    }
                    g(oVar, intValue);
                    workDatabase.setTransactionSuccessful();
                }
            } finally {
                workDatabase.endTransaction();
            }
        }
    }

    @Override // P4.InterfaceC0688g
    public final boolean d() {
        return true;
    }

    public final void g(o oVar, int i10) {
        String str;
        JobInfo a2 = this.f13752c.a(oVar, i10);
        String str2 = oVar.f17583a;
        y c2 = y.c();
        String str3 = f13749f;
        c2.getClass();
        try {
            if (this.f13751b.schedule(a2) == 0) {
                y.c().e(str3, "Unable to schedule work ID " + str2);
                if (oVar.f17597q && oVar.f17598r == H.f11076a) {
                    oVar.f17597q = false;
                    y.c().getClass();
                    g(oVar, i10);
                }
            }
        } catch (IllegalStateException e10) {
            String str4 = b.f13745a;
            Context context = this.f13750a;
            Intrinsics.d(context, "context");
            WorkDatabase workDatabase = this.f13753d;
            Intrinsics.d(workDatabase, "workDatabase");
            C0635b configuration = this.f13754e;
            Intrinsics.d(configuration, "configuration");
            int i11 = Build.VERSION.SDK_INT;
            int i12 = i11 >= 31 ? 150 : 100;
            int size = ((List) k.O(workDatabase.g().f17614a, true, false, new p(r3))).size();
            String str5 = "<faulty JobScheduler failed to getPendingJobs>";
            if (i11 >= 34) {
                JobScheduler b7 = b.b(context);
                List a10 = b.a(b7);
                if (a10 != null) {
                    ArrayList e11 = e(context, b7);
                    int size2 = e11 != null ? a10.size() - e11.size() : 0;
                    String str6 = null;
                    if (size2 == 0) {
                        str = null;
                    } else {
                        str = size2 + " of which are not owned by WorkManager";
                    }
                    Object systemService = context.getSystemService("jobscheduler");
                    Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                    ArrayList e12 = e(context, (JobScheduler) systemService);
                    r3 = e12 != null ? e12.size() : 0;
                    if (r3 != 0) {
                        str6 = r3 + " from WorkManager in the default namespace";
                    }
                    str5 = CollectionsKt.T(CollectionsKt.Y(a10.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str6), ",\n", null, null, null, 62);
                }
            } else {
                ArrayList e13 = e(context, b.b(context));
                if (e13 != null) {
                    str5 = e13.size() + " jobs from WorkManager";
                }
            }
            StringBuilder sb2 = new StringBuilder("JobScheduler ");
            sb2.append(i12);
            sb2.append(" job limit exceeded.\nIn JobScheduler there are ");
            sb2.append(str5);
            sb2.append(".\nThere are ");
            sb2.append(size);
            sb2.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
            String j10 = f.j(sb2, configuration.f11109k, '.');
            y.c().a(str3, j10);
            throw new IllegalStateException(j10, e10);
        } catch (Throwable th2) {
            y.c().b(str3, "Unable to schedule " + oVar, th2);
        }
    }
}

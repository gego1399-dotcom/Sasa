package R4;

import O4.A;
import O4.C0637d;
import O4.C0638e;
import O4.EnumC0634a;
import O4.y;
import O4.z;
import W4.o;
import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f13746a;

    /* renamed from: b, reason: collision with root package name */
    public final A f13747b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13748c;

    static {
        y.d("SystemJobInfoConverter");
    }

    public c(Context context, A a2, boolean z5) {
        this.f13747b = a2;
        this.f13746a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f13748c = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JobInfo a(o oVar, int i10) {
        int i11;
        String str;
        C0638e c0638e = oVar.f17592j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", oVar.f17583a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", oVar.f17600t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", oVar.c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i10, this.f13746a).setRequiresCharging(c0638e.f11118c);
        boolean z5 = c0638e.f11119d;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z5).setExtras(persistableBundle);
        NetworkRequest a2 = c0638e.a();
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 28 || a2 == null) {
            z zVar = c0638e.f11116a;
            if (i12 < 30 || zVar != z.f11167f) {
                int ordinal = zVar.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        i11 = 2;
                        if (ordinal != 2) {
                            i11 = 3;
                            if (ordinal != 3) {
                                i11 = 4;
                                if (ordinal != 4) {
                                    y c2 = y.c();
                                    zVar.toString();
                                    c2.getClass();
                                }
                            }
                        }
                    }
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                extras.setRequiredNetworkType(i11);
            } else {
                extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            }
        } else {
            D0.o.F(extras, a2);
        }
        if (!z5) {
            extras.setBackoffCriteria(oVar.m, oVar.f17594l == EnumC0634a.f11097b ? 0 : 1);
        }
        long a10 = oVar.a();
        this.f13747b.getClass();
        long max = Math.max(a10 - System.currentTimeMillis(), 0L);
        if (i12 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!oVar.f17597q && this.f13748c) {
            extras.setImportantWhileForeground(true);
        }
        if (c0638e.b()) {
            for (C0637d c0637d : c0638e.f11124i) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(c0637d.a(), c0637d.b() ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(c0638e.f11122g);
            extras.setTriggerContentMaxDelay(c0638e.f11123h);
        }
        extras.setPersisted(false);
        int i13 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(c0638e.f11120e);
        extras.setRequiresStorageNotLow(c0638e.f11121f);
        Object[] objArr = oVar.f17593k > 0;
        boolean z6 = max > 0;
        if (i13 >= 31 && oVar.f17597q && objArr == false && !z6) {
            extras.setExpedited(true);
        }
        if (i13 >= 35 && (str = oVar.f17603x) != null) {
            extras.setTraceTag(str);
        }
        return extras.build();
    }
}

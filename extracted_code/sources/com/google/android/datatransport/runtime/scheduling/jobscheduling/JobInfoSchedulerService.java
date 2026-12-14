package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import Bd.o;
import Wd.d;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.Executor;
import jb.i;
import jb.p;
import o2.RunnableC4486k;
import q9.j;
import ub.AbstractC4917a;

/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f28569a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i10 = jobParameters.getExtras().getInt(RemoteMessageConst.Notification.PRIORITY);
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        p.b(getApplicationContext());
        o a2 = i.a();
        a2.S(string);
        a2.f1975d = AbstractC4917a.b(i10);
        if (string2 != null) {
            a2.f1974c = Base64.decode(string2, 0);
        }
        d dVar = p.a().f50017d;
        ((Executor) dVar.f17990e).execute(new RunnableC4486k(dVar, a2.y(), i11, new j(1, this, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}

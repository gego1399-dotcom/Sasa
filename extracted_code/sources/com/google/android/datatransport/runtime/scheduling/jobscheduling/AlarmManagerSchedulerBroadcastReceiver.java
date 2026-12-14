package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import Bd.o;
import Fa.b;
import Wd.d;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.Executor;
import jb.i;
import jb.p;
import o2.RunnableC4486k;
import ub.AbstractC4917a;

/* loaded from: classes3.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f28568a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter(RemoteMessageConst.Notification.PRIORITY)).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        p.b(context);
        o a2 = i.a();
        a2.S(queryParameter);
        a2.f1975d = AbstractC4917a.b(intValue);
        if (queryParameter2 != null) {
            a2.f1974c = Base64.decode(queryParameter2, 0);
        }
        d dVar = p.a().f50017d;
        ((Executor) dVar.f17990e).execute(new RunnableC4486k(dVar, a2.y(), i10, new b(10)));
    }
}

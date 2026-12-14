package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import md.AbstractRunnableC4227c;
import md.C4225a;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class U5 {

    /* renamed from: a, reason: collision with root package name */
    public final C2230l5 f30004a;

    public U5(C2230l5 c2230l5) {
        this.f30004a = c2230l5;
    }

    public static C4225a f(Task task) {
        C2289r5 c2289r5 = new C2289r5();
        c2289r5.f30404h = task;
        V2 v22 = new V2(6, c2289r5);
        md.D d7 = md.D.f51784a;
        task.b(d7, v22);
        return AbstractRunnableC4227c.q(c2289r5, Fb.c.class, T5.f29977b, d7);
    }

    public final C4225a a(String str) {
        str.getClass();
        return f(this.f30004a.doRead(TaskApiCall.builder().run(new K6(str, 1)).build()).g(md.D.f51784a, new L7()));
    }

    public final C4225a b(String str) {
        str.getClass();
        return f(this.f30004a.c(str));
    }

    public final C4225a c(N5 n52) {
        TaskApiCall build = TaskApiCall.builder().run(new V2(3, n52)).setFeatures(AbstractC2150d5.f30184a).setAutoResolveMissingFeatures(false).build();
        C2230l5 c2230l5 = this.f30004a;
        return f(c2230l5.doRead(build).h(md.D.f51784a, new M2(1, c2230l5, n52)));
    }

    public final C4225a d() {
        TaskApiCall.Builder builder = TaskApiCall.builder();
        C2230l5 c2230l5 = this.f30004a;
        return f(c2230l5.doRead(builder.run(new V2(4, c2230l5)).setFeatures(AbstractC2150d5.f30186c).setAutoResolveMissingFeatures(false).build()));
    }

    public final C4225a e(R6 r6) {
        String sb2;
        String simpleName = C2260o5.class.getSimpleName();
        C2230l5 c2230l5 = this.f30004a;
        ListenerHolder registerListener = c2230l5.registerListener(r6, simpleName);
        String myProcessName = ProcessUtils.getMyProcessName();
        if (myProcessName == null) {
            sb2 = "__PH_INTERNAL__NO_PROCESS__";
        } else {
            int length = myProcessName.length() + 1;
            int identityHashCode = System.identityHashCode(C2260o5.class);
            StringBuilder sb3 = new StringBuilder(length + String.valueOf(identityHashCode).length());
            sb3.append(myProcessName);
            sb3.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb3.append(identityHashCode);
            sb2 = sb3.toString();
        }
        C5066c c5066c = new C5066c(c2230l5, sb2, registerListener, 25);
        return f(c2230l5.doRegisterEventListener(RegistrationMethods.builder().withHolder(registerListener).register(c5066c).unregister(L7.f29815c).setFeatures(AbstractC2150d5.f30185b).setAutoResolveMissingFeatures(false).build()));
    }
}

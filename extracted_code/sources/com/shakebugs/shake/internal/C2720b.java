package com.shakebugs.shake.internal;

import android.app.Activity;
import com.shakebugs.shake.internal.domain.models.ActivityEvent;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.shakebugs.shake.internal.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2720b {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2758k1 f40313a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2803w1 f40314b;

    /* renamed from: c, reason: collision with root package name */
    private final ExecutorService f40315c = Executors.newCachedThreadPool();

    public C2720b(InterfaceC2758k1 interfaceC2758k1, InterfaceC2803w1 interfaceC2803w1) {
        this.f40313a = interfaceC2758k1;
        this.f40314b = interfaceC2803w1;
    }

    public List a() {
        return this.f40313a.g();
    }

    public void a(Activity activity) {
        if (this.f40314b.k()) {
            String className = activity.getComponentName().getClassName();
            if (className.startsWith("com.shakebugs.shake")) {
                return;
            }
            String str = className.split("[.]")[r5.length - 1];
            ActivityEvent activityEvent = new ActivityEvent();
            activityEvent.setActivity(str);
            activityEvent.setMethod("onStart");
            activityEvent.setTimestamp(C2762l1.a());
            this.f40315c.execute(new md.K(21, this, activityEvent, false));
        }
    }
}

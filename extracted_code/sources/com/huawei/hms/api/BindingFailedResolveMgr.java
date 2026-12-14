package com.huawei.hms.api;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
class BindingFailedResolveMgr {

    /* renamed from: b, reason: collision with root package name */
    static final BindingFailedResolveMgr f33677b = new BindingFailedResolveMgr();

    /* renamed from: c, reason: collision with root package name */
    private static final Object f33678c = new Object();

    /* renamed from: a, reason: collision with root package name */
    List<Activity> f33679a = new ArrayList(1);

    public void a(Activity activity) {
        synchronized (f33678c) {
            try {
                for (Activity activity2 : this.f33679a) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f33679a.add(activity);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(Activity activity) {
        synchronized (f33678c) {
            this.f33679a.remove(activity);
        }
    }
}

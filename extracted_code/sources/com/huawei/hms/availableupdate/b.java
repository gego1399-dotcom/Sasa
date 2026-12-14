package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    public static final b f33731b = new b();

    /* renamed from: c, reason: collision with root package name */
    private static final Object f33732c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final List<Activity> f33733a = new ArrayList(1);

    public void a(Activity activity) {
        synchronized (f33732c) {
            try {
                for (Activity activity2 : this.f33733a) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f33733a.add(activity);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(Activity activity) {
        synchronized (f33732c) {
            this.f33733a.remove(activity);
        }
    }
}

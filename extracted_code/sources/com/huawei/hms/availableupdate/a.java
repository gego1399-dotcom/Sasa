package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f33727c = new a();

    /* renamed from: d, reason: collision with root package name */
    private static final Object f33728d = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f33729a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    private final List<Activity> f33730b = new ArrayList(1);

    public void a(Activity activity) {
        synchronized (f33728d) {
            try {
                for (Activity activity2 : this.f33730b) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f33730b.add(activity);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(Activity activity) {
        synchronized (f33728d) {
            this.f33730b.remove(activity);
        }
    }

    public void a(boolean z5) {
        this.f33729a.set(z5);
    }

    public AtomicBoolean a() {
        return this.f33729a;
    }
}

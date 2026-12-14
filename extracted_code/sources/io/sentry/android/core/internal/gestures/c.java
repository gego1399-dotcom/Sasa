package io.sentry.android.core.internal.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import io.sentry.util.AutoClosableReentrantLock;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final g f48418a;

    /* renamed from: b, reason: collision with root package name */
    public final int f48419b;

    /* renamed from: c, reason: collision with root package name */
    public final int f48420c;

    /* renamed from: d, reason: collision with root package name */
    public final int f48421d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f48422e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f48423f;

    /* renamed from: g, reason: collision with root package name */
    public float f48424g;

    /* renamed from: h, reason: collision with root package name */
    public float f48425h;

    /* renamed from: i, reason: collision with root package name */
    public float f48426i;

    /* renamed from: j, reason: collision with root package name */
    public float f48427j;

    /* renamed from: k, reason: collision with root package name */
    public MotionEvent f48428k;

    /* renamed from: l, reason: collision with root package name */
    public VelocityTracker f48429l;
    public final AutoClosableReentrantLock m = new AutoClosableReentrantLock();

    public c(Context context, g gVar) {
        this.f48418a = gVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.f48419b = scaledTouchSlop * scaledTouchSlop;
        this.f48420c = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f48421d = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public final void a() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.m;
        autoClosableReentrantLock.a();
        try {
            MotionEvent motionEvent = this.f48428k;
            this.f48428k = null;
            VelocityTracker velocityTracker = this.f48429l;
            this.f48429l = null;
            autoClosableReentrantLock.close();
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}

package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.Window;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h extends j {

    /* renamed from: b, reason: collision with root package name */
    public final Window.Callback f48442b;

    /* renamed from: c, reason: collision with root package name */
    public final g f48443c;

    /* renamed from: d, reason: collision with root package name */
    public final c f48444d;

    /* renamed from: e, reason: collision with root package name */
    public final SentryOptions f48445e;

    /* renamed from: f, reason: collision with root package name */
    public final io.sentry.util.g f48446f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f48447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Window.Callback callback, Activity activity, g gVar, SentryOptions sentryOptions) {
        super(callback);
        c cVar = new c(activity, gVar);
        io.sentry.util.g gVar2 = new io.sentry.util.g(14);
        this.f48442b = callback;
        this.f48443c = gVar;
        this.f48445e = sentryOptions;
        this.f48444d = cVar;
        this.f48446f = gVar2;
    }

    public final void a(MotionEvent motionEvent) {
        if (this.f48447g) {
            return;
        }
        c cVar = this.f48444d;
        int i10 = cVar.f48420c;
        g gVar = cVar.f48418a;
        AutoClosableReentrantLock autoClosableReentrantLock = cVar.m;
        autoClosableReentrantLock.a();
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (cVar.f48429l == null) {
                cVar.f48429l = VelocityTracker.obtain();
            }
            cVar.f48429l.addMovement(motionEvent);
            if (actionMasked == 0) {
                cVar.f48424g = motionEvent.getX();
                float y6 = motionEvent.getY();
                cVar.f48425h = y6;
                cVar.f48426i = cVar.f48424g;
                cVar.f48427j = y6;
                cVar.f48422e = true;
                cVar.f48423f = false;
                MotionEvent motionEvent2 = cVar.f48428k;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                cVar.f48428k = MotionEvent.obtain(motionEvent);
                gVar.onDown(motionEvent);
            } else if (actionMasked != 1) {
                if (actionMasked == 2) {
                    float x10 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    float f6 = x10 - cVar.f48424g;
                    float f10 = y10 - cVar.f48425h;
                    if ((f10 * f10) + (f6 * f6) > cVar.f48419b) {
                        gVar.onScroll(cVar.f48428k, motionEvent, cVar.f48426i - x10, cVar.f48427j - y10);
                        cVar.f48422e = false;
                        cVar.f48426i = x10;
                        cVar.f48427j = y10;
                    }
                } else if (actionMasked == 3) {
                    cVar.a();
                } else if (actionMasked == 5) {
                    cVar.f48422e = false;
                    cVar.f48423f = true;
                }
            } else if (cVar.f48423f) {
                cVar.a();
            } else {
                if (cVar.f48422e) {
                    gVar.onSingleTapUp(motionEvent);
                } else {
                    int pointerId = motionEvent.getPointerId(0);
                    cVar.f48429l.computeCurrentVelocity(1000, cVar.f48421d);
                    float xVelocity = cVar.f48429l.getXVelocity(pointerId);
                    float yVelocity = cVar.f48429l.getYVelocity(pointerId);
                    float f11 = i10;
                    if (Math.abs(xVelocity) > f11 || Math.abs(yVelocity) > f11) {
                        gVar.onFling(cVar.f48428k, motionEvent, xVelocity, yVelocity);
                    }
                }
                cVar.a();
            }
            autoClosableReentrantLock.close();
            if (motionEvent.getActionMasked() == 1) {
                g gVar2 = this.f48443c;
                View b7 = gVar2.b("onUp");
                f fVar = gVar2.f48441g;
                io.sentry.internal.gestures.b bVar = fVar.f48432b;
                if (b7 == null || bVar == null) {
                    return;
                }
                e eVar = fVar.f48431a;
                e eVar2 = e.Unknown;
                if (eVar == eVar2) {
                    gVar2.f48437c.getLogger().n(SentryLevel.DEBUG, "Unable to define scroll type. No breadcrumb captured.", new Object[0]);
                    return;
                }
                float x11 = motionEvent.getX() - fVar.f48433c;
                float y11 = motionEvent.getY() - fVar.f48434d;
                gVar2.a(bVar, fVar.f48431a, Collections.singletonMap(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, Math.abs(x11) > Math.abs(y11) ? x11 > BitmapDescriptorFactory.HUE_RED ? "right" : "left" : y11 > BitmapDescriptorFactory.HUE_RED ? "down" : "up"), motionEvent);
                gVar2.c(bVar, fVar.f48431a);
                fVar.f48432b = null;
                fVar.f48431a = eVar2;
                fVar.f48433c = BitmapDescriptorFactory.HUE_RED;
                fVar.f48434d = BitmapDescriptorFactory.HUE_RED;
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

    @Override // io.sentry.android.core.internal.gestures.j, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SentryOptions sentryOptions;
        if (motionEvent != null) {
            this.f48446f.getClass();
            try {
                a(MotionEvent.obtain(motionEvent));
            } finally {
                if (sentryOptions != null) {
                    try {
                    } finally {
                    }
                }
            }
        }
        return this.f48451a.dispatchTouchEvent(motionEvent);
    }
}

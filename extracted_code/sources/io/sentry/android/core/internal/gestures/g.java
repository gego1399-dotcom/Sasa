package io.sentry.android.core.internal.gestures;

import A.B;
import B5.K;
import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import i1.C3642E;
import io.sentry.B1;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.ITransaction;
import io.sentry.SentryLevel;
import io.sentry.TransactionContext;
import io.sentry.TransactionOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.w0;
import io.sentry.protocol.y;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class g implements GestureDetector.OnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f48435a;

    /* renamed from: b, reason: collision with root package name */
    public final IScopes f48436b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryAndroidOptions f48437c;

    /* renamed from: d, reason: collision with root package name */
    public io.sentry.internal.gestures.b f48438d = null;

    /* renamed from: e, reason: collision with root package name */
    public ITransaction f48439e = null;

    /* renamed from: f, reason: collision with root package name */
    public e f48440f;

    /* renamed from: g, reason: collision with root package name */
    public final f f48441g;

    public g(Activity activity, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        e eVar = e.Unknown;
        this.f48440f = eVar;
        f fVar = new f();
        fVar.f48431a = eVar;
        fVar.f48433c = BitmapDescriptorFactory.HUE_RED;
        fVar.f48434d = BitmapDescriptorFactory.HUE_RED;
        this.f48441g = fVar;
        this.f48435a = new WeakReference(activity);
        this.f48436b = iScopes;
        this.f48437c = sentryAndroidOptions;
    }

    public final void a(io.sentry.internal.gestures.b bVar, e eVar, Map map, MotionEvent motionEvent) {
        if (this.f48437c.isEnableUserInteractionBreadcrumbs()) {
            int i10 = d.f48430a[eVar.ordinal()];
            String str = i10 != 1 ? i10 != 2 ? i10 != 3 ? SystemUtils.UNKNOWN : "swipe" : "scroll" : "click";
            Hint hint = new Hint();
            hint.set("android:motionEvent", motionEvent);
            hint.set("android:view", bVar.f49156a.get());
            this.f48436b.addBreadcrumb(Breadcrumb.userInteraction(str, bVar.f49158c, bVar.f49157b, null, map), hint);
        }
    }

    public final View b(String str) {
        Activity activity = (Activity) this.f48435a.get();
        SentryAndroidOptions sentryAndroidOptions = this.f48437c;
        if (activity == null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, B.m("Activity is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, B.m("Window is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        View peekDecorView = window.peekDecorView();
        if (peekDecorView != null) {
            return peekDecorView;
        }
        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, B.m("DecorView is null in ", str, ". No breadcrumb captured."), new Object[0]);
        return null;
    }

    public final void c(io.sentry.internal.gestures.b bVar, e eVar) {
        boolean z5 = eVar == e.Click || !(eVar == this.f48440f && bVar.equals(this.f48438d));
        SentryAndroidOptions sentryAndroidOptions = this.f48437c;
        boolean isTracingEnabled = sentryAndroidOptions.isTracingEnabled();
        IScopes iScopes = this.f48436b;
        if (!isTracingEnabled || !sentryAndroidOptions.isEnableUserInteractionTracing()) {
            if (z5) {
                if (sentryAndroidOptions.isEnableAutoTraceIdGeneration()) {
                    iScopes.configureScope(new C3642E(7));
                }
                this.f48438d = bVar;
                this.f48440f = eVar;
                return;
            }
            return;
        }
        Activity activity = (Activity) this.f48435a.get();
        if (activity == null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Activity is null, no transaction captured.", new Object[0]);
            return;
        }
        String str = bVar.f49158c;
        if (str == null) {
            io.sentry.util.a.p(null, "UiElement.tag can't be null");
            str = null;
        }
        ITransaction iTransaction = this.f48439e;
        if (iTransaction != null) {
            if (!z5 && !iTransaction.c()) {
                sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, B.m("The view with id: ", str, " already has an ongoing transaction assigned. Rescheduling finish"), new Object[0]);
                if (sentryAndroidOptions.getIdleTimeout() != null) {
                    this.f48439e.p();
                    return;
                }
                return;
            }
            d(B1.OK);
        }
        ITransaction[] iTransactionArr = {null};
        iScopes.configureScope(new Va.j(29, iTransactionArr));
        if (iTransactionArr[0] != null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Transaction won't be created for view with id: %s since there's already a transaction bound to the Scope.", str);
            return;
        }
        String str2 = activity.getClass().getSimpleName() + "." + str;
        int i10 = d.f48430a[eVar.ordinal()];
        String concat = "ui.action.".concat(i10 != 1 ? i10 != 2 ? i10 != 3 ? SystemUtils.UNKNOWN : "swipe" : "scroll" : "click");
        TransactionOptions transactionOptions = new TransactionOptions();
        transactionOptions.e0();
        long deadlineTimeout = sentryAndroidOptions.getDeadlineTimeout();
        transactionOptions.b0(deadlineTimeout > 0 ? Long.valueOf(deadlineTimeout) : null);
        transactionOptions.c0(sentryAndroidOptions.getIdleTimeout());
        transactionOptions.G();
        transactionOptions.E("auto.ui.gesture_listener." + bVar.f49159d);
        ITransaction startTransaction = iScopes.startTransaction(new TransactionContext(str2, y.COMPONENT, concat), transactionOptions);
        iScopes.configureScope(new w0(1, this, startTransaction));
        this.f48439e = startTransaction;
        this.f48438d = bVar;
        this.f48440f = eVar;
    }

    public final void d(B1 b12) {
        ITransaction iTransaction = this.f48439e;
        if (iTransaction != null) {
            if (iTransaction.getStatus() == null) {
                this.f48439e.l(b12);
            } else {
                this.f48439e.finish();
            }
        }
        this.f48436b.configureScope(new K(22, this));
        this.f48439e = null;
        if (this.f48438d != null) {
            this.f48438d = null;
        }
        this.f48440f = e.Unknown;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        f fVar = this.f48441g;
        fVar.f48432b = null;
        fVar.f48431a = e.Unknown;
        fVar.f48433c = BitmapDescriptorFactory.HUE_RED;
        fVar.f48434d = BitmapDescriptorFactory.HUE_RED;
        fVar.f48433c = motionEvent.getX();
        fVar.f48434d = motionEvent.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f10) {
        this.f48441g.f48431a = e.Swipe;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f10) {
        View b7 = b("onScroll");
        if (b7 != null && motionEvent != null) {
            f fVar = this.f48441g;
            if (fVar.f48431a == e.Unknown) {
                float x10 = motionEvent.getX();
                float y6 = motionEvent.getY();
                io.sentry.internal.gestures.a aVar = io.sentry.internal.gestures.a.SCROLLABLE;
                SentryAndroidOptions sentryAndroidOptions = this.f48437c;
                io.sentry.internal.gestures.b t9 = Ol.d.t(sentryAndroidOptions, b7, x10, y6, aVar);
                if (t9 == null) {
                    sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Unable to find scroll target. No breadcrumb captured.", new Object[0]);
                    fVar.f48431a = e.Scroll;
                    return false;
                }
                ILogger logger = sentryAndroidOptions.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                StringBuilder sb2 = new StringBuilder("Scroll target found: ");
                String str = t9.f49158c;
                if (str == null) {
                    io.sentry.util.a.p(null, "UiElement.tag can't be null");
                    str = null;
                }
                sb2.append(str);
                logger.n(sentryLevel, sb2.toString(), new Object[0]);
                fVar.f48432b = t9;
                fVar.f48431a = e.Scroll;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View b7 = b("onSingleTapUp");
        if (b7 != null && motionEvent != null) {
            float x10 = motionEvent.getX();
            float y6 = motionEvent.getY();
            io.sentry.internal.gestures.a aVar = io.sentry.internal.gestures.a.CLICKABLE;
            SentryAndroidOptions sentryAndroidOptions = this.f48437c;
            io.sentry.internal.gestures.b t9 = Ol.d.t(sentryAndroidOptions, b7, x10, y6, aVar);
            if (t9 == null) {
                sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Unable to find click target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            e eVar = e.Click;
            a(t9, eVar, Collections.EMPTY_MAP, motionEvent);
            c(t9, eVar);
        }
        return false;
    }
}

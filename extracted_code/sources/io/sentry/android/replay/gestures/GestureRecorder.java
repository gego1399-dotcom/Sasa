package io.sentry.android.replay.gestures;

import Rd.A0;
import android.view.View;
import android.view.Window;
import com.bumptech.glide.c;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.D;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.h;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GestureRecorder implements h {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f48836a;

    /* renamed from: b, reason: collision with root package name */
    public final ReplayIntegration f48837b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f48838c;

    /* renamed from: d, reason: collision with root package name */
    public final AutoClosableReentrantLock f48839d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakHashMap f48840e;

    /* renamed from: f, reason: collision with root package name */
    public final AutoClosableReentrantLock f48841f;

    public GestureRecorder(SentryOptions options, ReplayIntegration replayIntegration) {
        Intrinsics.d(options, "options");
        this.f48836a = options;
        this.f48837b = replayIntegration;
        this.f48838c = new ArrayList();
        this.f48839d = new AutoClosableReentrantLock();
        this.f48840e = new WeakHashMap();
        this.f48841f = new AutoClosableReentrantLock();
    }

    @Override // io.sentry.android.replay.h
    public final void a(View root, boolean z5) {
        Intrinsics.d(root, "root");
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48839d;
        autoClosableReentrantLock.a();
        ArrayList arrayList = this.f48838c;
        try {
            if (z5) {
                arrayList.add(new WeakReference(root));
                b(root);
                Unit unit = Unit.INSTANCE;
            } else {
                d(root);
                CollectionsKt.k0(arrayList, new D(root, 1));
            }
            A0.n(autoClosableReentrantLock, null);
        } finally {
        }
    }

    public final void b(View view) {
        WeakHashMap weakHashMap = this.f48840e;
        Window y6 = c.y(view);
        SentryOptions sentryOptions = this.f48836a;
        if (y6 == null) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Window is invalid, not tracking gestures", new Object[0]);
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48841f;
        autoClosableReentrantLock.a();
        try {
            WeakReference weakReference = (WeakReference) weakHashMap.get(y6);
            if ((weakReference != null ? (a) weakReference.get() : null) != null) {
                A0.n(autoClosableReentrantLock, null);
                return;
            }
            Unit unit = Unit.INSTANCE;
            A0.n(autoClosableReentrantLock, null);
            a aVar = new a(sentryOptions, this.f48837b, y6.getCallback());
            y6.setCallback(aVar);
            autoClosableReentrantLock.a();
            try {
                weakHashMap.put(y6, new WeakReference(aVar));
                A0.n(autoClosableReentrantLock, null);
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void c() {
        ArrayList arrayList = this.f48838c;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48839d;
        autoClosableReentrantLock.a();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    Intrinsics.checkNotNull(view);
                    d(view);
                }
            }
            arrayList.clear();
            Unit unit = Unit.INSTANCE;
            A0.n(autoClosableReentrantLock, null);
        } finally {
        }
    }

    public final void d(View view) {
        AutoClosableReentrantLock autoClosableReentrantLock;
        Window y6 = c.y(view);
        if (y6 == null) {
            this.f48836a.getLogger().n(SentryLevel.DEBUG, "Window was null in stopGestureTracking", new Object[0]);
            return;
        }
        Window.Callback callback = y6.getCallback();
        if (callback instanceof a) {
            y6.setCallback(((a) callback).f48842a);
            autoClosableReentrantLock = this.f48841f;
            autoClosableReentrantLock.a();
            try {
                A0.n(autoClosableReentrantLock, null);
                return;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        autoClosableReentrantLock = this.f48841f;
        autoClosableReentrantLock.a();
        try {
            WeakReference weakReference = (WeakReference) this.f48840e.get(y6);
            a aVar = weakReference != null ? (a) weakReference.get() : null;
            A0.n(autoClosableReentrantLock, null);
            if (aVar != null) {
                aVar.f48844c = null;
            }
        } catch (Throwable th2) {
        }
    }
}

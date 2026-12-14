package io.sentry.android.core;

import P.RunnableC0674s;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.Attachment;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.thread.IThreadChecker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ViewHierarchyEventProcessor implements EventProcessor {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f48265a;

    /* renamed from: b, reason: collision with root package name */
    public final io.sentry.android.core.internal.util.h f48266b = new io.sentry.android.core.internal.util.h(2000, 3);

    public ViewHierarchyEventProcessor(SentryAndroidOptions sentryAndroidOptions) {
        this.f48265a = sentryAndroidOptions;
        if (sentryAndroidOptions.isAttachViewHierarchy()) {
            io.sentry.util.a.a("ViewHierarchy");
        }
    }

    public static void d(View view, io.sentry.protocol.A a2, List list) {
        if (view instanceof ViewGroup) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                A.B.u(it.next());
                throw null;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            if (childCount == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(childCount);
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    io.sentry.protocol.A e10 = e(childAt);
                    arrayList.add(e10);
                    d(childAt, e10, list);
                }
            }
            a2.f49235k = arrayList;
        }
    }

    public static io.sentry.protocol.A e(View view) {
        io.sentry.protocol.A a2 = new io.sentry.protocol.A();
        a2.f49226b = Ol.l.E(view);
        try {
            String z5 = Ol.d.z(view);
            if (z5 != null) {
                a2.f49227c = z5;
            }
        } catch (Throwable unused) {
        }
        a2.f49231g = Double.valueOf(view.getX());
        a2.f49232h = Double.valueOf(view.getY());
        a2.f49229e = Double.valueOf(view.getWidth());
        a2.f49230f = Double.valueOf(view.getHeight());
        a2.f49234j = Double.valueOf(view.getAlpha());
        int visibility = view.getVisibility();
        if (visibility == 0) {
            a2.f49233i = Param.VISIBLE;
        } else if (visibility == 4) {
            a2.f49233i = "invisible";
        } else if (visibility == 8) {
            a2.f49233i = "gone";
        }
        return a2;
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent b(SentryEvent sentryEvent, Hint hint) {
        if (sentryEvent.isErrored()) {
            SentryAndroidOptions sentryAndroidOptions = this.f48265a;
            if (!sentryAndroidOptions.isAttachViewHierarchy()) {
                sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "attachViewHierarchy is disabled.", new Object[0]);
                return sentryEvent;
            }
            if (!io.sentry.util.a.k(hint)) {
                boolean a2 = this.f48266b.a();
                SentryAndroidOptions.BeforeCaptureCallback beforeViewHierarchyCaptureCallback = sentryAndroidOptions.getBeforeViewHierarchyCaptureCallback();
                if (beforeViewHierarchyCaptureCallback == null ? !a2 : beforeViewHierarchyCaptureCallback.execute(sentryEvent, hint, a2)) {
                    Activity a10 = N.f48191b.a();
                    List<Object> viewHierarchyExporters = sentryAndroidOptions.getViewHierarchyExporters();
                    IThreadChecker threadChecker = sentryAndroidOptions.getThreadChecker();
                    ILogger logger = sentryAndroidOptions.getLogger();
                    io.sentry.protocol.z zVar = null;
                    if (a10 == null) {
                        logger.n(SentryLevel.INFO, "Missing activity for view hierarchy snapshot.", new Object[0]);
                    } else {
                        Window window = a10.getWindow();
                        if (window == null) {
                            logger.n(SentryLevel.INFO, "Missing window for view hierarchy snapshot.", new Object[0]);
                        } else {
                            View peekDecorView = window.peekDecorView();
                            if (peekDecorView == null) {
                                logger.n(SentryLevel.INFO, "Missing decor view for view hierarchy snapshot.", new Object[0]);
                            } else {
                                try {
                                    if (threadChecker.a()) {
                                        ArrayList arrayList = new ArrayList(1);
                                        io.sentry.protocol.z zVar2 = new io.sentry.protocol.z("android_view_system", arrayList);
                                        io.sentry.protocol.A e10 = e(peekDecorView);
                                        arrayList.add(e10);
                                        d(peekDecorView, e10, viewHierarchyExporters);
                                        zVar = zVar2;
                                    } else {
                                        CountDownLatch countDownLatch = new CountDownLatch(1);
                                        AtomicReference atomicReference = new AtomicReference(null);
                                        a10.runOnUiThread(new RunnableC0674s(atomicReference, peekDecorView, viewHierarchyExporters, countDownLatch, logger, 5));
                                        if (countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                                            zVar = (io.sentry.protocol.z) atomicReference.get();
                                        }
                                    }
                                } catch (Throwable th2) {
                                    logger.j(SentryLevel.ERROR, "Failed to process view hierarchy.", th2);
                                }
                            }
                        }
                    }
                    if (zVar != null) {
                        hint.setViewHierarchy(new Attachment(zVar));
                    }
                }
            }
        }
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction c(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 11000L;
    }
}

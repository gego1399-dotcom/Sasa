package io.sentry.android.core;

import A0.C0065i;
import E1.WindowOnFrameMetricsAvailableListenerC0269i;
import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import io.sentry.util.LazyEvaluator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: io.sentry.android.core.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class RunnableC3805b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48324a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ud.c f48325b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f48326c;

    public /* synthetic */ RunnableC3805b(Ud.c cVar, Activity activity, int i10) {
        this.f48324a = i10;
        this.f48325b = cVar;
        this.f48326c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        switch (this.f48324a) {
            case 0:
                C0065i c0065i = ((FrameMetricsAggregator) ((LazyEvaluator) this.f48325b.f16223b).a()).f21151a;
                c0065i.getClass();
                if (C0065i.f301e == null) {
                    HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                    C0065i.f301e = handlerThread;
                    handlerThread.start();
                    C0065i.f302f = new Handler(C0065i.f301e.getLooper());
                }
                for (int i10 = 0; i10 <= 8; i10++) {
                    SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) c0065i.f304b;
                    if (sparseIntArrayArr[i10] == null && (c0065i.f303a & (1 << i10)) != 0) {
                        sparseIntArrayArr[i10] = new SparseIntArray();
                    }
                }
                Activity activity2 = this.f48326c;
                activity2.getWindow().addOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC0269i) c0065i.f306d, C0065i.f302f);
                ((ArrayList) c0065i.f305c).add(new WeakReference(activity2));
                break;
            default:
                C0065i c0065i2 = ((FrameMetricsAggregator) ((LazyEvaluator) this.f48325b.f16223b).a()).f21151a;
                ArrayList arrayList = (ArrayList) c0065i2.f305c;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    activity = this.f48326c;
                    if (hasNext) {
                        WeakReference weakReference = (WeakReference) it.next();
                        if (weakReference.get() == activity) {
                            arrayList.remove(weakReference);
                        }
                    }
                }
                activity.getWindow().removeOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC0269i) c0065i2.f306d);
                break;
        }
    }
}

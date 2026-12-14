package Fa;

import I2.C0484b;
import Na.C0626w;
import Na.z;
import T0.AbstractC0939y0;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidComposeView;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.incognia.internal.Lsv;
import io.flutter.plugins.firebase.crashlytics.FirebaseCrashlyticsTestCrash;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox;
import y.C5248F;
import ya.o;
import za.C5410b;
import za.p;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5056a;

    public /* synthetic */ b(int i10) {
        this.f5056a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        Class c2;
        ArrayList<String> stringArrayList;
        String str;
        ArrayList arrayList;
        int i10 = 0;
        switch (this.f5056a) {
            case 0:
                Context a2 = o.a();
                HashMap hashMap = g.f5086a;
                ArrayList b7 = g.b(g.e(a2, d.f5063g, "inapp"));
                if (b7.isEmpty()) {
                    Object obj = d.f5063g;
                    ArrayList arrayList2 = new ArrayList();
                    if (obj == null || (c2 = g.c(a2, "com.android.vending.billing.IInAppBillingService")) == null || g.d("getPurchaseHistory", c2) == null) {
                        b7 = arrayList2;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        if (g.i(a2, obj, "inapp")) {
                            int i11 = 0;
                            boolean z6 = false;
                            String str2 = null;
                            do {
                                Object h6 = g.h(a2, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj, new Object[]{6, g.f5088c, "inapp", str2, new Bundle()});
                                if (h6 != null) {
                                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                                    Bundle bundle = (Bundle) h6;
                                    if (bundle.getInt("RESPONSE_CODE") == 0 && (stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) != null) {
                                        Iterator<String> it = stringArrayList.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                String next = it.next();
                                                if (currentTimeMillis - (new JSONObject(next).getLong("purchaseTime") / 1000) > 1200) {
                                                    z6 = true;
                                                } else {
                                                    arrayList3.add(next);
                                                    i11++;
                                                }
                                            }
                                        }
                                        str2 = bundle.getString("INAPP_CONTINUATION_TOKEN");
                                        if (i11 >= 30 && str2 != null) {
                                        }
                                    }
                                }
                                str2 = null;
                                if (i11 >= 30) {
                                }
                            } while (!z6);
                        }
                        b7 = g.b(arrayList3);
                    }
                    z5 = false;
                } else {
                    z5 = false;
                }
                d.a(a2, b7, z5);
                return;
            case 1:
                Context a10 = o.a();
                HashMap hashMap2 = g.f5086a;
                d.a(a10, g.b(g.e(a10, d.f5063g, "inapp")), false);
                d.a(a10, g.b(g.e(a10, d.f5063g, SubSampleInformationBox.TYPE)), true);
                return;
            case 2:
                com.bumptech.glide.c.G();
                return;
            case 3:
                com.bumptech.glide.c.G();
                return;
            case 4:
                AtomicBoolean atomicBoolean = La.c.f9805a;
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                try {
                    z zVar = z.f10739a;
                    C0626w f6 = z.f(o.b(), false);
                    if (f6 != null && (str = f6.f10730k) != null) {
                        La.c.a(str);
                        if (La.c.f9806b.isEmpty() && La.c.f9807c.isEmpty()) {
                            return;
                        }
                        ConcurrentHashMap concurrentHashMap = Ia.e.f7752a;
                        Ia.d dVar = (Ia.d) Ia.e.f7752a.get(Ia.c.f7742b.b());
                        File file = dVar == null ? null : dVar.f7749f;
                        if (file == null) {
                            return;
                        }
                        za.i.T(file);
                        WeakReference weakReference = Ha.d.f6300k;
                        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                        if (activity != null) {
                            La.c.b(activity);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                C5248F c5248f = AndroidComposeView.f21019z1;
                synchronized (c5248f) {
                    try {
                        if (Build.VERSION.SDK_INT < 30) {
                            Object[] objArr = c5248f.f57893a;
                            int i12 = c5248f.f57894b;
                            while (i10 < i12) {
                                AndroidComposeView androidComposeView = (AndroidComposeView) objArr[i10];
                                boolean showLayoutBounds = androidComposeView.getShowLayoutBounds();
                                Class cls = AndroidComposeView.f21016w1;
                                androidComposeView.setShowLayoutBounds(AbstractC0939y0.h());
                                if (showLayoutBounds != androidComposeView.getShowLayoutBounds()) {
                                    AndroidComposeView.k(androidComposeView.getRoot());
                                }
                                i10++;
                            }
                        } else {
                            Object[] objArr2 = c5248f.f57893a;
                            int i13 = c5248f.f57894b;
                            while (i10 < i13) {
                                AndroidComposeView.k(((AndroidComposeView) objArr2[i10]).getRoot());
                                i10++;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 6:
                Unit unit2 = Unit.INSTANCE;
                return;
            case 7:
                Unit unit3 = Unit.INSTANCE;
                return;
            case 8:
                throw new FirebaseCrashlyticsTestCrash();
            case 9:
                Lsv.W();
                return;
            case 10:
                int i14 = AlarmManagerSchedulerBroadcastReceiver.f28568a;
                return;
            case 11:
                DefaultInAppMessageViewWrapper.addDismissRunnable$lambda$23();
                return;
            case 12:
                th.b.f55232a = false;
                return;
            default:
                C0484b eventsToPersist = za.h.f59099a;
                synchronized (za.i.class) {
                    Intrinsics.d(eventsToPersist, "eventsToPersist");
                    za.o r02 = za.f.r0();
                    for (C5410b c5410b : eventsToPersist.c()) {
                        p a11 = eventsToPersist.a(c5410b);
                        if (a11 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        synchronized (a11) {
                            arrayList = a11.f59132c;
                            a11.f59132c = new ArrayList();
                        }
                        r02.a(c5410b, arrayList);
                    }
                    za.f.t0(r02);
                }
                za.h.f59099a = new C0484b(2);
                return;
        }
    }

    public /* synthetic */ b(W8.c cVar, int i10) {
        this.f5056a = i10;
    }
}

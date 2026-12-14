package Yg;

import B.F;
import B.V0;
import D.C0230c;
import E1.C0280u;
import P.RunnableC0674s;
import V2.r;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f18871a;

    /* renamed from: b, reason: collision with root package name */
    public final NotificationManager f18872b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f18873c;

    /* renamed from: d, reason: collision with root package name */
    public final r f18874d;

    /* renamed from: e, reason: collision with root package name */
    public final Ve.a f18875e;

    /* renamed from: f, reason: collision with root package name */
    public final c f18876f;

    /* renamed from: g, reason: collision with root package name */
    public final V0 f18877g;

    /* renamed from: h, reason: collision with root package name */
    public Dc.f f18878h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f18879i;

    public i(Context context) {
        this.f18871a = context;
        Object systemService = context.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.f18872b = (NotificationManager) systemService;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f18873c = handler;
        this.f18874d = new r(6, (byte) 0);
        this.f18875e = new Ve.a(handler);
        this.f18876f = new c(context);
        this.f18877g = new V0(handler, new C0230c(1, this, i.class, "onDismiss", "onDismiss(Ljava/lang/String;)V", 0, 13));
    }

    public final Notification a() {
        NotificationManager notificationManager = this.f18872b;
        if (notificationManager.getNotificationChannel("live_activity_silent") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("live_activity_silent", "Order Tracking Service", 1);
            notificationChannel.setDescription("Keeps the live order tracker alive in the background.");
            notificationChannel.setShowBadge(false);
            notificationChannel.enableVibration(false);
            notificationChannel.setSound(null, null);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        Context context = this.f18871a;
        C0280u c0280u = new C0280u(context, "live_activity_silent");
        Intrinsics.d(context, "context");
        String packageName = context.getPackageName();
        int identifier = context.getResources().getIdentifier("talabat_notification_small_white", "mipmap", packageName);
        if (identifier == 0 && (identifier = context.getResources().getIdentifier("ic_launcher", "mipmap", packageName)) == 0) {
            identifier = 2131231096;
        }
        c0280u.f3731A.icon = identifier;
        c0280u.f3737e = C0280u.c("Tracking your order");
        c0280u.f3742j = -2;
        c0280u.f3745o = "service";
        c0280u.f3748r = -1;
        c0280u.k(2, true);
        c0280u.f3743k = false;
        c0280u.k(8, true);
        c0280u.f3754y = 1;
        Notification b7 = c0280u.b();
        Intrinsics.c(b7, "build(...)");
        return b7;
    }

    public final boolean b() {
        n nVar;
        Collection allData = this.f18874d.i().values();
        Intrinsics.d(allData, "allData");
        double currentTimeMillis = System.currentTimeMillis() / 1000.0d;
        Collection collection = allData;
        if (collection.isEmpty()) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b bVar = ((d) it.next()).f18852b;
            if (bVar != null && (nVar = bVar.f18843f) != null) {
                ArrayList<o> arrayList = nVar.f18895f;
                if (arrayList.isEmpty()) {
                    continue;
                } else {
                    for (o oVar : arrayList) {
                        Double d7 = oVar.f18897b;
                        Double d8 = oVar.f18898c;
                        if (d7 != null && d8 != null && d7.doubleValue() > 0.0d && d8.doubleValue() > d7.doubleValue() && currentTimeMillis >= d7.doubleValue() && currentTimeMillis < d8.doubleValue()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void c(d dVar) {
        String str = dVar.f18856f;
        String str2 = dVar.f18851a;
        if (str == null) {
            b bVar = dVar.f18852b;
            str = bVar != null ? bVar.f18845h : null;
        }
        String str3 = str;
        if (this.f18874d.o(str2) != null || str3 == null || str3.length() == 0) {
            return;
        }
        W7.h hVar = new W7.h(2, this, dVar);
        W8.c cVar = new W8.c(26);
        Ve.a aVar = this.f18875e;
        aVar.getClass();
        ((ExecutorService) aVar.f17034c).execute(new RunnableC0674s(str3, aVar, str2, hVar, cVar));
    }

    public final d d(d data) {
        Intrinsics.d(data, "data");
        boolean z5 = data.f18854d;
        String str = data.f18851a;
        boolean z6 = data.f18855e;
        r rVar = this.f18874d;
        if (z6) {
            rVar.getClass();
            m mVar = (m) ((ConcurrentHashMap) rVar.f16520b).get(str);
            Boolean valueOf = mVar != null ? Boolean.valueOf(mVar.f18889d) : null;
            z5 = valueOf != null ? valueOf.booleanValue() : false;
        } else {
            rVar.getClass();
            ((ConcurrentHashMap) rVar.f16520b).computeIfPresent(str, new l(0, new k(z5)));
        }
        return new d(str, data.f18852b, data.f18853c, z5, false, data.f18856f);
    }

    public final void e(d dVar) {
        Integer num = dVar.f18853c;
        final String str = dVar.f18851a;
        final V0 v02 = this.f18877g;
        if (num != null) {
            int intValue = num.intValue();
            v02.getClass();
            LinkedHashMap linkedHashMap = (LinkedHashMap) v02.f1078c;
            Handler handler = (Handler) v02.f1080e;
            Runnable runnable = (Runnable) ((LinkedHashMap) v02.f1079d).remove(str);
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            long j10 = intValue * 1000;
            Runnable runnable2 = (Runnable) linkedHashMap.remove(str);
            if (runnable2 != null) {
                handler.removeCallbacks(runnable2);
            }
            final int i10 = 1;
            Runnable runnable3 = new Runnable() { // from class: Yg.j
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            ((C0230c) v02.f1077b).invoke(str);
                            break;
                        default:
                            ((C0230c) v02.f1077b).invoke(str);
                            break;
                    }
                }
            };
            linkedHashMap.put(str, runnable3);
            handler.postDelayed(runnable3, j10);
        }
        m mVar = (m) ((ConcurrentHashMap) this.f18874d.f16520b).get(str);
        Long valueOf = mVar != null ? Long.valueOf(mVar.f18888c) : null;
        long longValue = valueOf != null ? valueOf.longValue() : System.currentTimeMillis();
        v02.getClass();
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) v02.f1079d;
        if (linkedHashMap2.containsKey(str)) {
            return;
        }
        long currentTimeMillis = (longValue + 7200000) - System.currentTimeMillis();
        if (currentTimeMillis < 0) {
            currentTimeMillis = 0;
        }
        final int i11 = 0;
        Runnable runnable4 = new Runnable() { // from class: Yg.j
            @Override // java.lang.Runnable
            public final void run() {
                switch (i11) {
                    case 0:
                        ((C0230c) v02.f1077b).invoke(str);
                        break;
                    default:
                        ((C0230c) v02.f1077b).invoke(str);
                        break;
                }
            }
        };
        linkedHashMap2.put(str, runnable4);
        ((Handler) v02.f1080e).postDelayed(runnable4, currentTimeMillis);
    }

    public final void f(d dVar) {
        NotificationManager notificationManager = this.f18872b;
        String str = dVar.f18851a;
        r rVar = this.f18874d;
        rVar.getClass();
        if (((ConcurrentHashMap.KeySetView) rVar.f16521c).contains(str)) {
            return;
        }
        try {
            if (notificationManager.getNotificationChannel("live_activity_high") == null) {
                NotificationChannel notificationChannel = new NotificationChannel("live_activity_high", "Live Order Updates", 4);
                notificationChannel.setDescription("Real-time order progress updates on your lock screen.");
                notificationChannel.enableVibration(true);
                notificationChannel.setShowBadge(true);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            ((ConcurrentHashMap) rVar.f16520b).compute(str, new l(1, new F(16, dVar)));
            notificationManager.notify(str.hashCode(), this.f18876f.a(dVar, rVar.o(str)));
            c(dVar);
            g();
            if (b()) {
                this.f18879i = true;
                Dc.f fVar = new Dc.f(11, this);
                this.f18878h = fVar;
                Handler handler = this.f18873c;
                Intrinsics.checkNotNull(fVar);
                handler.postDelayed(fVar, 15000L);
            }
            e(dVar);
        } catch (Exception e10) {
            Log.e("OngoingNotificationManager", "Failed to show notification for orderId=".concat(str), e10);
        }
    }

    public final void g() {
        Dc.f fVar = this.f18878h;
        if (fVar != null) {
            this.f18873c.removeCallbacks(fVar);
        }
        this.f18878h = null;
        this.f18879i = false;
    }
}

package com.shakebugs.shake.internal;

import android.content.Context;
import com.shakebugs.shake.internal.domain.models.AppMemoryUsage;
import com.shakebugs.shake.internal.domain.models.BatteryUsage;
import com.shakebugs.shake.internal.domain.models.BlackBox;
import com.shakebugs.shake.internal.domain.models.DiskUsage;
import com.shakebugs.shake.internal.domain.models.MemoryUsage;
import com.shakebugs.shake.internal.domain.models.NetworkUsage;
import com.shakebugs.shake.internal.domain.models.Orientation;
import com.shakebugs.shake.internal.domain.models.TimeOccurred;
import com.shakebugs.shake.internal.domain.models.deviceinfo.DeviceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.shakebugs.shake.internal.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2801w {

    /* renamed from: a, reason: collision with root package name */
    private final Context f41354a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2803w1 f41355b;

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f41356c = new ScheduledThreadPoolExecutor(6);

    /* renamed from: d, reason: collision with root package name */
    private final DeviceInfo f41357d;

    /* renamed from: e, reason: collision with root package name */
    private ScheduledFuture f41358e;

    /* renamed from: f, reason: collision with root package name */
    private ScheduledFuture f41359f;

    /* renamed from: g, reason: collision with root package name */
    private final CopyOnWriteArrayList f41360g;

    /* renamed from: h, reason: collision with root package name */
    private final CopyOnWriteArrayList f41361h;

    /* renamed from: i, reason: collision with root package name */
    private final CopyOnWriteArrayList f41362i;

    /* renamed from: j, reason: collision with root package name */
    private final CopyOnWriteArrayList f41363j;

    /* renamed from: k, reason: collision with root package name */
    private final CopyOnWriteArrayList f41364k;

    /* renamed from: l, reason: collision with root package name */
    private final CopyOnWriteArrayList f41365l;

    public C2801w(Context context, InterfaceC2803w1 interfaceC2803w1) {
        this.f41354a = context;
        this.f41355b = interfaceC2803w1;
        this.f41357d = new DeviceInfo(context);
        this.f41360g = l8.a(context, "KEY_MEMORY_USAGES", MemoryUsage.class);
        this.f41361h = l8.a(context, "KEY_APP_MEMORY_USAGES", AppMemoryUsage.class);
        this.f41362i = l8.a(context, "KEY_DISK_USAGES", DiskUsage.class);
        this.f41363j = l8.a(context, "KEY_BATTERY_USAGES", BatteryUsage.class);
        this.f41364k = l8.a(context, "KEY_NETWORK_USAGES", NetworkUsage.class);
        this.f41365l = l8.a(context, "KEY_ORIENTATIONS", Orientation.class);
    }

    private void c() {
        ScheduledFuture scheduledFuture = this.f41358e;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            e();
        }
        ScheduledFuture scheduledFuture2 = this.f41359f;
        if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
            f();
        }
    }

    private void d() {
        ScheduledFuture scheduledFuture = this.f41359f;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.f41359f.cancel(false);
        }
        ScheduledFuture scheduledFuture2 = this.f41358e;
        if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
            return;
        }
        this.f41358e.cancel(false);
    }

    private void e() {
        this.f41358e = this.f41356c.scheduleAtFixedRate(new F2(this, 0), 0L, 500L, TimeUnit.MILLISECONDS);
    }

    private void f() {
        this.f41359f = this.f41356c.scheduleAtFixedRate(new F2(this, 1), 0L, 2000L, TimeUnit.MILLISECONDS);
    }

    public void a() {
        if (this.f41355b.a()) {
            c();
        } else {
            d();
        }
    }

    public BlackBox b() {
        if (this.f41355b.a()) {
            return new BlackBox(a(this.f41360g), a(this.f41361h), a(this.f41362i), a(this.f41363j), a(this.f41364k), a(this.f41365l));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        if (this.f41364k.size() >= 30) {
            this.f41364k.remove(0);
        }
        this.f41364k.add(new NetworkUsage(this.f41357d.getNetworkType(), this.f41357d.getSSID(), str));
        l8.a(this.f41354a, new ArrayList(this.f41364k), "KEY_NETWORK_USAGES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        if (this.f41365l.size() >= 30) {
            this.f41365l.remove(0);
        }
        this.f41365l.add(new Orientation(this.f41357d.getOrientation(), str));
        l8.a(this.f41354a, new ArrayList(this.f41365l), "KEY_ORIENTATIONS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.f41361h.size() >= 120) {
            this.f41361h.remove(0);
        }
        this.f41361h.add(new AppMemoryUsage(this.f41357d.getAppUsedMemory(), str));
        l8.a(this.f41354a, new ArrayList(this.f41361h), "KEY_APP_MEMORY_USAGES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        if (this.f41362i.size() >= 120) {
            this.f41362i.remove(0);
        }
        this.f41362i.add(new DiskUsage(this.f41357d.getUsedDiskSpace(), str));
        l8.a(this.f41354a, new ArrayList(this.f41362i), "KEY_DISK_USAGES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        if (this.f41360g.size() >= 120) {
            this.f41360g.remove(0);
        }
        this.f41360g.add(new MemoryUsage(this.f41357d.getUsedMemory(), str));
        l8.a(this.f41354a, new ArrayList(this.f41360g), "KEY_MEMORY_USAGES");
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        long c2 = C2762l1.c(((TimeOccurred) j0.f.d(1, arrayList)).getTimeOccurred());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TimeOccurred timeOccurred = (TimeOccurred) it.next();
            if (C2762l1.c(timeOccurred.getTimeOccurred()) >= c2 - TimeUnit.MINUTES.toMillis(1L)) {
                arrayList2.add(timeOccurred);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if (this.f41363j.size() >= 30) {
            this.f41363j.remove(0);
        }
        this.f41363j.add(new BatteryUsage(this.f41357d.getBatteryStatus(), this.f41357d.getBatteryLevel(), str));
        l8.a(this.f41354a, new ArrayList(this.f41363j), "KEY_BATTERY_USAGES");
    }
}

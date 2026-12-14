package com.incognia.internal;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class SWf {
    public static final long sVU = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: W, reason: collision with root package name */
    public final Nkf f36393W;

    /* renamed from: b, reason: collision with root package name */
    public final Nkf f36394b;

    /* renamed from: f9, reason: collision with root package name */
    public final AccessibilityManager f36395f9;

    public SWf(Context context, W6 w6) {
        long j10 = sVU;
        this.f36394b = new Nkf(w6, j10);
        this.f36393W = new Nkf(w6, j10);
        this.f36395f9 = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public final synchronized List W() {
        AccessibilityManager accessibilityManager;
        if (this.f36393W.b() && (accessibilityManager = this.f36395f9) != null) {
            Nkf nkf = this.f36393W;
            List<AccessibilityServiceInfo> installedAccessibilityServiceList = accessibilityManager.getInstalledAccessibilityServiceList();
            ArrayList arrayList = new ArrayList();
            Iterator<AccessibilityServiceInfo> it = installedAccessibilityServiceList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(it.next().getResolveInfo().serviceInfo.packageName);
                } catch (Throwable unused) {
                }
            }
            nkf.b(arrayList);
        }
        return (List) this.f36393W.sVU;
    }

    public final synchronized List b() {
        AccessibilityManager accessibilityManager;
        if (this.f36394b.b() && (accessibilityManager = this.f36395f9) != null) {
            Nkf nkf = this.f36394b;
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            ArrayList arrayList = new ArrayList();
            Iterator<AccessibilityServiceInfo> it = enabledAccessibilityServiceList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(it.next().getResolveInfo().serviceInfo.packageName);
                } catch (Throwable unused) {
                }
            }
            nkf.b(arrayList);
        }
        return (List) this.f36394b.sVU;
    }
}

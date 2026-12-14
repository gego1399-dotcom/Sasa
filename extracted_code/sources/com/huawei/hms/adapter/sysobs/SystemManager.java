package com.huawei.hms.adapter.sysobs;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class SystemManager {

    /* renamed from: a, reason: collision with root package name */
    private static SystemManager f33628a = new SystemManager();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f33629b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static SystemNotifier f33630c = new a();

    private SystemManager() {
    }

    public static SystemManager getInstance() {
        return f33628a;
    }

    public static SystemNotifier getSystemNotifier() {
        return f33630c;
    }

    public void notifyNoticeResult(int i10) {
        f33630c.notifyNoticeObservers(i10);
    }

    public void notifyResolutionResult(Intent intent, String str) {
        f33630c.notifyObservers(intent, str);
    }

    public void notifyUpdateResult(int i10) {
        f33630c.notifyObservers(i10);
    }

    public class a implements SystemNotifier {

        /* renamed from: a, reason: collision with root package name */
        private final List<SystemObserver> f33631a = new ArrayList();

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyNoticeObservers(int i10) {
            synchronized (SystemManager.f33629b) {
                try {
                    Iterator<SystemObserver> it = this.f33631a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onNoticeResult(i10)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(Intent intent, String str) {
            synchronized (SystemManager.f33629b) {
                try {
                    Iterator<SystemObserver> it = this.f33631a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onSolutionResult(intent, str)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void registerObserver(SystemObserver systemObserver) {
            if (systemObserver == null || this.f33631a.contains(systemObserver)) {
                return;
            }
            synchronized (SystemManager.f33629b) {
                this.f33631a.add(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void unRegisterObserver(SystemObserver systemObserver) {
            synchronized (SystemManager.f33629b) {
                this.f33631a.remove(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(int i10) {
            synchronized (SystemManager.f33629b) {
                try {
                    Iterator<SystemObserver> it = this.f33631a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onUpdateResult(i10)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}

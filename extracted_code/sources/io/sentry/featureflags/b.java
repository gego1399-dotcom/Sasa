package io.sentry.featureflags;

import io.sentry.protocol.FeatureFlags;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class b implements IFeatureFlagBuffer {

    /* renamed from: a, reason: collision with root package name */
    public volatile CopyOnWriteArrayList f49100a;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f49101b;

    /* renamed from: c, reason: collision with root package name */
    public final int f49102c;

    public b(int i10) {
        this.f49101b = new AutoClosableReentrantLock();
        this.f49102c = i10;
        this.f49100a = new CopyOnWriteArrayList();
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final void clear() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49101b;
        autoClosableReentrantLock.a();
        try {
            this.f49100a.clear();
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final IFeatureFlagBuffer clone() {
        return new b(this);
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final FeatureFlags getFeatureFlags() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f49100a.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).c());
        }
        return new FeatureFlags(arrayList);
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final void y(String str, Boolean bool) {
        String str2;
        if (str == null || bool == null) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49101b;
        autoClosableReentrantLock.a();
        try {
            int size = this.f49100a.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                str2 = ((a) this.f49100a.get(i10)).f49097a;
                if (str2.equals(str)) {
                    this.f49100a.remove(i10);
                    break;
                }
                i10++;
            }
            this.f49100a.add(new a(str, bool.booleanValue(), Long.valueOf(System.nanoTime())));
            if (this.f49100a.size() > this.f49102c) {
                this.f49100a.remove(0);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m60clone() {
        return new b(this);
    }

    public b(int i10, CopyOnWriteArrayList copyOnWriteArrayList) {
        this.f49101b = new AutoClosableReentrantLock();
        this.f49102c = i10;
        this.f49100a = copyOnWriteArrayList;
    }

    public b(b bVar) {
        this.f49101b = new AutoClosableReentrantLock();
        this.f49102c = bVar.f49102c;
        this.f49100a = new CopyOnWriteArrayList(bVar.f49100a);
    }
}

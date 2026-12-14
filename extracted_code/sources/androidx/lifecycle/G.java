package androidx.lifecycle;

import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import r.C4674a;
import s.AbstractC4755f;
import s.C4754e;
import s.C4757h;

/* loaded from: classes.dex */
public abstract class G {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private C4757h mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    public G(Object obj) {
        this.mDataLock = new Object();
        this.mObservers = new C4757h();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new C(this);
        this.mData = obj;
        this.mVersion = 0;
    }

    public static void assertMainThread(String str) {
        C4674a.Z().f54419b.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(A.B.m("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void a(F f6) {
        if (f6.f21659b) {
            if (!f6.e()) {
                f6.b(false);
                return;
            }
            int i10 = f6.f21660c;
            int i11 = this.mVersion;
            if (i10 >= i11) {
                return;
            }
            f6.f21660c = i11;
            f6.f21658a.a(this.mData);
        }
    }

    public void changeActiveCounter(int i10) {
        int i11 = this.mActiveCount;
        this.mActiveCount = i10 + i11;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i12 = this.mActiveCount;
                if (i11 == i12) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z5 = i11 == 0 && i12 > 0;
                boolean z6 = i11 > 0 && i12 == 0;
                if (z5) {
                    onActive();
                } else if (z6) {
                    onInactive();
                }
                i11 = i12;
            } catch (Throwable th2) {
                this.mChangingActiveState = false;
                throw th2;
            }
        }
    }

    public void dispatchingValue(F f6) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (f6 != null) {
                a(f6);
                f6 = null;
            } else {
                C4757h c4757h = this.mObservers;
                c4757h.getClass();
                C4754e c4754e = new C4754e(c4757h);
                c4757h.f54714c.put(c4754e, Boolean.FALSE);
                while (c4754e.hasNext()) {
                    a((F) ((Map.Entry) c4754e.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public Object getValue() {
        Object obj = this.mData;
        if (obj != NOT_SET) {
            return obj;
        }
        return null;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.f54715d > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(InterfaceC1349x interfaceC1349x, K k10) {
        assertMainThread("observe");
        if (interfaceC1349x.getLifecycle().b() == EnumC1343q.f21740a) {
            return;
        }
        E e10 = new E(this, interfaceC1349x, k10);
        F f6 = (F) this.mObservers.n(k10, e10);
        if (f6 != null && !f6.d(interfaceC1349x)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (f6 != null) {
            return;
        }
        interfaceC1349x.getLifecycle().a(e10);
    }

    public void observeForever(K k10) {
        assertMainThread("observeForever");
        D d7 = new D(this, k10);
        F f6 = (F) this.mObservers.n(k10, d7);
        if (f6 instanceof E) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (f6 != null) {
            return;
        }
        d7.b(true);
    }

    public void onActive() {
    }

    public void onInactive() {
    }

    public void postValue(Object obj) {
        boolean z5;
        synchronized (this.mDataLock) {
            z5 = this.mPendingData == NOT_SET;
            this.mPendingData = obj;
        }
        if (z5) {
            C4674a Z10 = C4674a.Z();
            Runnable runnable = this.mPostValueRunnable;
            r.c cVar = Z10.f54419b;
            if (cVar.f54423d == null) {
                synchronized (cVar.f54421b) {
                    try {
                        if (cVar.f54423d == null) {
                            cVar.f54423d = r.c.Z(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            cVar.f54423d.post(runnable);
        }
    }

    public void removeObserver(K k10) {
        assertMainThread("removeObserver");
        F f6 = (F) this.mObservers.r(k10);
        if (f6 == null) {
            return;
        }
        f6.c();
        f6.b(false);
    }

    public void removeObservers(InterfaceC1349x interfaceC1349x) {
        assertMainThread("removeObservers");
        Iterator it = this.mObservers.iterator();
        while (true) {
            AbstractC4755f abstractC4755f = (AbstractC4755f) it;
            if (!abstractC4755f.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) abstractC4755f.next();
            if (((F) entry.getValue()).d(interfaceC1349x)) {
                removeObserver((K) entry.getKey());
            }
        }
    }

    public void setValue(Object obj) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = obj;
        dispatchingValue(null);
    }

    public G() {
        this.mDataLock = new Object();
        this.mObservers = new C4757h();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new C(this);
        this.mData = obj;
        this.mVersion = -1;
    }
}

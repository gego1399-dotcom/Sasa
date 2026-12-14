package C2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: C2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0223p {

    /* renamed from: a, reason: collision with root package name */
    public final Thread f2359a;

    /* renamed from: b, reason: collision with root package name */
    public final K f2360b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0221n f2361c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f2362d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayDeque f2363e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f2364f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f2365g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2366h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2367i;

    public C0223p(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.f2365g) {
            try {
                if (this.f2366h) {
                    return;
                }
                this.f2362d.add(new C0222o(obj));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        f();
        ArrayDeque arrayDeque = this.f2364f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.f2361c != null) {
            K k10 = this.f2360b;
            k10.getClass();
            Handler handler = k10.f2281a;
            if (!handler.hasMessages(1)) {
                J b7 = K.b();
                Message obtainMessage = handler.obtainMessage(1);
                b7.f2279a = obtainMessage;
                obtainMessage.getClass();
                handler.sendMessageAtFrontOfQueue(obtainMessage);
                b7.a();
            }
        }
        ArrayDeque arrayDeque2 = this.f2363e;
        boolean isEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (isEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(final int i10, final InterfaceC0220m interfaceC0220m) {
        f();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f2362d);
        this.f2364f.add(new Runnable() { // from class: C2.l
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    C0222o c0222o = (C0222o) it.next();
                    if (!c0222o.f2358d) {
                        int i11 = i10;
                        if (i11 != -1) {
                            c0222o.f2356b.a(i11);
                        }
                        c0222o.f2357c = true;
                        interfaceC0220m.invoke(c0222o.f2355a);
                    }
                }
            }
        });
    }

    public final void d() {
        f();
        synchronized (this.f2365g) {
            this.f2366h = true;
        }
        Iterator it = this.f2362d.iterator();
        while (it.hasNext()) {
            C0222o c0222o = (C0222o) it.next();
            InterfaceC0221n interfaceC0221n = this.f2361c;
            c0222o.f2358d = true;
            if (interfaceC0221n != null && c0222o.f2357c) {
                c0222o.f2357c = false;
                interfaceC0221n.a(c0222o.f2355a, c0222o.f2356b.b());
            }
        }
        this.f2362d.clear();
    }

    public final void e(int i10, InterfaceC0220m interfaceC0220m) {
        c(i10, interfaceC0220m);
        b();
    }

    public final void f() {
        if (this.f2367i) {
            P4.y.x(Thread.currentThread() == this.f2359a);
        }
    }

    public C0223p(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, I i10, InterfaceC0221n interfaceC0221n, boolean z5) {
        this.f2359a = thread;
        this.f2362d = copyOnWriteArraySet;
        this.f2361c = interfaceC0221n;
        this.f2365g = new Object();
        this.f2363e = new ArrayDeque();
        this.f2364f = new ArrayDeque();
        if (looper == null || i10 == null || interfaceC0221n == null) {
            this.f2360b = null;
        } else {
            this.f2360b = i10.a(looper, new C0218k(0, this));
        }
        this.f2367i = z5;
    }
}

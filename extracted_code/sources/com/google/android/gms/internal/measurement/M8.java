package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import mj.InterfaceC4326a;

/* loaded from: classes3.dex */
public abstract class M8 {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f29836a;

    public M8(int i10) {
        switch (i10) {
            case 1:
                this.f29836a = new ConcurrentHashMap();
                break;
            default:
                this.f29836a = new ConcurrentHashMap();
                break;
        }
    }

    public M8 a(String str, Object... objArr) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f29836a.get(str);
        if (concurrentLinkedQueue != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                ((InterfaceC4326a) it.next()).call(objArr);
            }
        }
        return this;
    }

    public void b(String str, InterfaceC4326a interfaceC4326a) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f29836a.get(str);
        if (concurrentLinkedQueue != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                InterfaceC4326a interfaceC4326a2 = (InterfaceC4326a) it.next();
                if (interfaceC4326a.equals(interfaceC4326a2) ? true : interfaceC4326a2 instanceof mj.b ? interfaceC4326a.equals(((mj.b) interfaceC4326a2).f52079b) : false) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public void c(String str, InterfaceC4326a interfaceC4326a) {
        ConcurrentHashMap concurrentHashMap = this.f29836a;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) concurrentHashMap.get(str);
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) concurrentHashMap.putIfAbsent(str, concurrentLinkedQueue);
            if (concurrentLinkedQueue2 != null) {
                concurrentLinkedQueue = concurrentLinkedQueue2;
            }
        }
        concurrentLinkedQueue.add(interfaceC4326a);
    }

    public void d(String str, InterfaceC4326a interfaceC4326a) {
        c(str, new mj.b(this, str, interfaceC4326a));
    }

    public abstract Object e();

    public Object f(L8 l82, AbstractC2184h abstractC2184h) {
        ConcurrentHashMap concurrentHashMap = this.f29836a;
        Object obj = concurrentHashMap.get(l82);
        if (obj != null) {
            return obj;
        }
        Object e10 = e();
        Object putIfAbsent = concurrentHashMap.putIfAbsent(l82, e10);
        if (putIfAbsent != null) {
            return putIfAbsent;
        }
        int a2 = abstractC2184h.a();
        for (int i10 = 0; i10 < a2; i10++) {
            if (G8.f29705f.equals(abstractC2184h.c(i10))) {
                abstractC2184h.d(i10);
            }
        }
        return e10;
    }
}

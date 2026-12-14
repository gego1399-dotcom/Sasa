package Xe;

import B.O0;
import af.C1151a;
import cf.C1602a;
import ci.C1611G;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import y.C5278v;

/* loaded from: classes3.dex */
public final class c extends O0 {

    /* renamed from: b, reason: collision with root package name */
    public final b f18321b;

    /* renamed from: c, reason: collision with root package name */
    public final C5278v f18322c;

    /* renamed from: d, reason: collision with root package name */
    public final ReentrantReadWriteLock f18323d;

    /* renamed from: e, reason: collision with root package name */
    public final ExecutorService f18324e;

    public c(b bVar) {
        super(5);
        this.f18322c = new C5278v(5);
        this.f18323d = new ReentrantReadWriteLock();
        this.f18324e = Executors.newCachedThreadPool();
        this.f18321b = bVar;
    }

    public final boolean b3(Collection collection) {
        boolean add;
        b bVar = this.f18321b;
        bVar.getClass();
        Iterator it = collection.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            a aVar = new a((C1611G) it.next());
            synchronized (bVar.f18320d) {
                try {
                    add = bVar.f18319c.add(aVar);
                    if (add) {
                        df.b bVar2 = bVar.f18320d;
                        bVar2.getClass();
                        C1602a a2 = aVar.a();
                        if (bVar2.f42470a.a(a2.f23730a, a2.f23731b)) {
                            bVar2.a(a2.f23730a, a2.f23731b, aVar);
                        }
                    }
                } finally {
                }
            }
            if (add) {
                z5 = true;
            }
        }
        if (z5) {
            this.f18322c.h(-1);
        }
        return z5;
    }

    public final Set c3(float f6) {
        int i10 = (int) f6;
        Set d32 = d3(i10);
        int i11 = i10 + 1;
        Integer valueOf = Integer.valueOf(i11);
        C5278v c5278v = this.f18322c;
        Object c2 = c5278v.c(valueOf);
        ExecutorService executorService = this.f18324e;
        if (c2 == null) {
            executorService.execute(new O1.a(i11, 1, this));
        }
        int i12 = i10 - 1;
        if (c5278v.c(Integer.valueOf(i12)) == null) {
            executorService.execute(new O1.a(i12, 1, this));
        }
        return d32;
    }

    public final Set d3(int i10) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock reentrantReadWriteLock2 = this.f18323d;
        reentrantReadWriteLock2.readLock().lock();
        C5278v c5278v = this.f18322c;
        Set set = (Set) c5278v.c(Integer.valueOf(i10));
        reentrantReadWriteLock2.readLock().unlock();
        if (set == null) {
            reentrantReadWriteLock2.writeLock().lock();
            set = (Set) c5278v.c(Integer.valueOf(i10));
            if (set == null) {
                b bVar = this.f18321b;
                double d7 = 2.0d;
                double pow = (bVar.f18318b / Math.pow(2.0d, i10)) / 256.0d;
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                synchronized (bVar.f18320d) {
                    try {
                        for (a aVar : bVar.f18319c) {
                            if (!hashSet.contains(aVar)) {
                                double d8 = d7;
                                C1602a c1602a = aVar.f18315b;
                                double d10 = pow / d8;
                                ReentrantReadWriteLock reentrantReadWriteLock3 = reentrantReadWriteLock2;
                                double d11 = c1602a.f23730a;
                                double d12 = d11 - d10;
                                double d13 = d11 + d10;
                                double d14 = c1602a.f23731b;
                                C1151a c1151a = new C1151a(d12, d13, d14 - d10, d14 + d10);
                                df.b bVar2 = bVar.f18320d;
                                bVar2.getClass();
                                ArrayList arrayList = new ArrayList();
                                bVar2.c(c1151a, arrayList);
                                if (arrayList.size() == 1) {
                                    hashSet2.add(aVar);
                                    hashSet.add(aVar);
                                    hashMap.put(aVar, Double.valueOf(0.0d));
                                    reentrantReadWriteLock2 = reentrantReadWriteLock3;
                                    d7 = d8;
                                } else {
                                    e eVar = new e(aVar.f18314a.f23779a.f30728a);
                                    hashSet2.add(eVar);
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = it;
                                        a aVar2 = (a) it.next();
                                        Double d15 = (Double) hashMap.get(aVar2);
                                        b bVar3 = bVar;
                                        C1602a c1602a2 = aVar2.f18315b;
                                        C1602a c1602a3 = aVar.f18315b;
                                        double d16 = pow;
                                        double d17 = c1602a2.f23730a - c1602a3.f23730a;
                                        double d18 = d17 * d17;
                                        double d19 = c1602a2.f23731b - c1602a3.f23731b;
                                        double d20 = (d19 * d19) + d18;
                                        if (d15 != null) {
                                            if (d15.doubleValue() < d20) {
                                                it = it2;
                                                bVar = bVar3;
                                                pow = d16;
                                            } else {
                                                ((e) hashMap2.get(aVar2)).f18327b.remove(aVar2.f18314a);
                                            }
                                        }
                                        hashMap.put(aVar2, Double.valueOf(d20));
                                        eVar.f18327b.add(aVar2.f18314a);
                                        hashMap2.put(aVar2, eVar);
                                        it = it2;
                                        bVar = bVar3;
                                        pow = d16;
                                    }
                                    hashSet.addAll(arrayList);
                                    reentrantReadWriteLock2 = reentrantReadWriteLock3;
                                    d7 = d8;
                                    bVar = bVar;
                                    pow = pow;
                                }
                            }
                        }
                        reentrantReadWriteLock = reentrantReadWriteLock2;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                c5278v.d(Integer.valueOf(i10), hashSet2);
                set = hashSet2;
            } else {
                reentrantReadWriteLock = reentrantReadWriteLock2;
            }
            reentrantReadWriteLock.writeLock().unlock();
        }
        return set;
    }

    public final boolean e3(Collection collection) {
        boolean z5;
        b bVar = this.f18321b;
        synchronized (bVar.f18320d) {
            try {
                Iterator it = collection.iterator();
                z5 = false;
                while (it.hasNext()) {
                    a aVar = new a((C1611G) it.next());
                    if (bVar.f18319c.remove(aVar)) {
                        df.b bVar2 = bVar.f18320d;
                        bVar2.getClass();
                        C1602a c1602a = aVar.f18315b;
                        if (bVar2.f42470a.a(c1602a.f23730a, c1602a.f23731b)) {
                            bVar2.b(c1602a.f23730a, c1602a.f23731b, aVar);
                        }
                        z5 = true;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z5) {
            this.f18322c.h(-1);
        }
        return z5;
    }
}

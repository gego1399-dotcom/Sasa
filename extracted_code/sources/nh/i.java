package nh;

import android.os.HandlerThread;
import i3.RunnableC3658B;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* loaded from: classes4.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    public final String f53065a;

    /* renamed from: b, reason: collision with root package name */
    public final int f53066b;

    /* renamed from: c, reason: collision with root package name */
    public final int f53067c;

    /* renamed from: d, reason: collision with root package name */
    public final Serializable f53068d;

    /* renamed from: e, reason: collision with root package name */
    public final Serializable f53069e;

    /* renamed from: f, reason: collision with root package name */
    public final Serializable f53070f;

    /* renamed from: g, reason: collision with root package name */
    public final Serializable f53071g;

    public i(String str, String str2, String str3, String str4, String str5, int i10) {
        this.f53067c = 0;
        this.f53065a = str;
        this.f53068d = str2;
        this.f53069e = str3;
        this.f53070f = str4;
        this.f53071g = str5;
        this.f53066b = i10;
        if (str != null) {
            this.f53067c = str.length() / 2;
        }
    }

    @Override // nh.h
    public synchronized void b(f fVar) {
        ((LinkedList) this.f53068d).add(fVar);
        Iterator it = new HashSet((HashSet) this.f53069e).iterator();
        while (it.hasNext()) {
            e((g) it.next());
        }
    }

    @Override // nh.h
    public synchronized void c() {
        try {
            Iterator it = ((HashSet) this.f53069e).iterator();
            while (it.hasNext()) {
                g gVar = (g) it.next();
                synchronized (gVar) {
                    HandlerThread handlerThread = gVar.f53061c;
                    if (handlerThread != null) {
                        handlerThread.quit();
                        gVar.f53061c = null;
                        gVar.f53062d = null;
                    }
                }
            }
            Iterator it2 = ((HashSet) this.f53070f).iterator();
            while (it2.hasNext()) {
                g gVar2 = (g) it2.next();
                synchronized (gVar2) {
                    HandlerThread handlerThread2 = gVar2.f53061c;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                        gVar2.f53061c = null;
                        gVar2.f53062d = null;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized f d(g gVar) {
        f fVar;
        g gVar2;
        try {
            ListIterator listIterator = ((LinkedList) this.f53068d).listIterator();
            do {
                if (!listIterator.hasNext()) {
                    return null;
                }
                fVar = (f) listIterator.next();
                gVar2 = fVar.a() != null ? (g) ((HashMap) this.f53071g).get(fVar.a()) : null;
                if (gVar2 == null) {
                    break;
                }
            } while (gVar2 != gVar);
            listIterator.remove();
            return fVar;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void e(g gVar) {
        try {
            f d7 = d(gVar);
            if (d7 != null) {
                ((HashSet) this.f53070f).add(gVar);
                ((HashSet) this.f53069e).remove(gVar);
                if (d7.a() != null) {
                    ((HashMap) this.f53071g).put(d7.a(), gVar);
                }
                gVar.f53062d.post(new RunnableC3658B(24, gVar, d7));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // nh.h
    public synchronized void start() {
        for (int i10 = 0; i10 < this.f53066b; i10++) {
            g gVar = new g(this.f53065a + i10, this.f53067c);
            gVar.a(new RunnableC3658B(25, this, gVar));
            ((HashSet) this.f53069e).add(gVar);
        }
    }

    public i(int i10, int i11) {
        this.f53068d = new LinkedList();
        this.f53069e = new HashSet();
        this.f53070f = new HashSet();
        this.f53071g = new HashMap();
        this.f53065a = "Sqflite";
        this.f53066b = i10;
        this.f53067c = i11;
    }
}

package Jl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final e f8609a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8610b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8611c;

    /* renamed from: d, reason: collision with root package name */
    public a f8612d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f8613e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8614f;

    public c(e eVar, String name) {
        Intrinsics.d(name, "name");
        this.f8609a = eVar;
        this.f8610b = name;
        this.f8613e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = Hl.b.f6703a;
        synchronized (this.f8609a) {
            try {
                if (b()) {
                    this.f8609a.d(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b() {
        a aVar = this.f8612d;
        if (aVar != null) {
            Intrinsics.checkNotNull(aVar);
            if (aVar.f8604b) {
                this.f8614f = true;
            }
        }
        ArrayList arrayList = this.f8613e;
        boolean z5 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((a) arrayList.get(size)).f8604b) {
                a aVar2 = (a) arrayList.get(size);
                if (e.f8618i.isLoggable(Level.FINE)) {
                    Ol.d.g(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z5 = true;
            }
        }
        return z5;
    }

    public final void c(a task, long j10) {
        Intrinsics.d(task, "task");
        synchronized (this.f8609a) {
            if (!this.f8611c) {
                if (d(task, j10, false)) {
                    this.f8609a.d(this);
                }
                Unit unit = Unit.INSTANCE;
            } else if (task.f8604b) {
                if (e.f8618i.isLoggable(Level.FINE)) {
                    Ol.d.g(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (e.f8618i.isLoggable(Level.FINE)) {
                    Ol.d.g(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(a task, long j10, boolean z5) {
        Intrinsics.d(task, "task");
        c cVar = task.f8605c;
        if (cVar != this) {
            if (cVar != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            task.f8605c = this;
        }
        long nanoTime = System.nanoTime();
        long j11 = nanoTime + j10;
        ArrayList arrayList = this.f8613e;
        int indexOf = arrayList.indexOf(task);
        if (indexOf != -1) {
            if (task.f8606d <= j11) {
                if (e.f8618i.isLoggable(Level.FINE)) {
                    Ol.d.g(task, this, "already scheduled");
                    return false;
                }
            }
            arrayList.remove(indexOf);
        }
        task.f8606d = j11;
        if (e.f8618i.isLoggable(Level.FINE)) {
            Ol.d.g(task, this, z5 ? "run again after ".concat(Ol.d.u(j11 - nanoTime)) : "scheduled after ".concat(Ol.d.u(j11 - nanoTime)));
        }
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (((a) it.next()).f8606d - nanoTime > j10) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            i10 = arrayList.size();
        }
        arrayList.add(i10, task);
        return i10 == 0;
    }

    public final void e() {
        byte[] bArr = Hl.b.f6703a;
        synchronized (this.f8609a) {
            try {
                this.f8611c = true;
                if (b()) {
                    this.f8609a.d(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        return this.f8610b;
    }
}

package Af;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class d extends zf.c {

    /* renamed from: b, reason: collision with root package name */
    public boolean f819b;

    /* renamed from: c, reason: collision with root package name */
    public Object f820c;

    /* renamed from: d, reason: collision with root package name */
    public Exception f821d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f818a = new Object();

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f822e = new ArrayList();

    @Override // zf.c
    public final Exception a() {
        Exception exc;
        synchronized (this.f818a) {
            exc = this.f821d;
        }
        return exc;
    }

    @Override // zf.c
    public final Object b() {
        Object obj;
        synchronized (this.f818a) {
            try {
                if (this.f821d != null) {
                    throw new RuntimeException(this.f821d);
                }
                obj = this.f820c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // zf.c
    public final boolean c() {
        boolean z5;
        synchronized (this.f818a) {
            try {
                z5 = this.f819b && this.f821d == null;
            } finally {
            }
        }
        return z5;
    }

    public final void d(c cVar) {
        boolean z5;
        synchronized (this.f818a) {
            try {
                synchronized (this.f818a) {
                    z5 = this.f819b;
                }
                if (!z5) {
                    this.f822e.add(cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z5) {
            cVar.a(this);
        }
    }

    public final void e() {
        synchronized (this.f818a) {
            Iterator it = this.f822e.iterator();
            while (it.hasNext()) {
                try {
                    ((c) it.next()).a(this);
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f822e = null;
        }
    }
}

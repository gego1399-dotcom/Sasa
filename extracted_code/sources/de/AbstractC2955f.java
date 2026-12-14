package de;

import ie.C3759b;
import ie.C3760c;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: de.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2955f {

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC2956g f42391b;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f42390a = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public boolean f42392c = false;

    public abstract AbstractC2955f a(ie.g gVar);

    public abstract C3760c b(C3759b c3759b, ie.g gVar);

    public abstract void c(Yd.c cVar);

    public abstract void d(C3760c c3760c);

    public abstract ie.g e();

    public abstract boolean f(AbstractC2955f abstractC2955f);

    public abstract boolean g(int i10);

    public final void h() {
        InterfaceC2956g interfaceC2956g;
        int i10 = 0;
        boolean z5 = true;
        if (!this.f42390a.compareAndSet(false, true) || (interfaceC2956g = this.f42391b) == null) {
            return;
        }
        N n = (N) interfaceC2956g;
        synchronized (n.f42365a) {
            try {
                List list = (List) n.f42365a.get(this);
                int i11 = 0;
                if (list != null) {
                    while (true) {
                        if (i11 >= list.size()) {
                            i11 = 0;
                            break;
                        } else {
                            if (list.get(i11) == this) {
                                list.remove(i11);
                                i11 = 1;
                                break;
                            }
                            i11++;
                        }
                    }
                    if (list.isEmpty()) {
                        n.f42365a.remove(this);
                    }
                }
                if (i11 == 0 && this.f42392c) {
                    z5 = false;
                }
                ge.k.c(z5);
                if (!e().c()) {
                    AbstractC2955f a2 = a(ie.g.a(e().f47157a));
                    List list2 = (List) n.f42365a.get(a2);
                    if (list2 != null) {
                        while (true) {
                            if (i10 >= list2.size()) {
                                break;
                            }
                            if (list2.get(i10) == this) {
                                list2.remove(i10);
                                break;
                            }
                            i10++;
                        }
                        if (list2.isEmpty()) {
                            n.f42365a.remove(a2);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f42391b = null;
    }
}

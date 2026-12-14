package md;

import com.google.common.util.concurrent.ListenableFuture;
import i3.RunnableC3658B;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* loaded from: classes3.dex */
public final class C extends AbstractC4248y {

    /* renamed from: o, reason: collision with root package name */
    public static final T f51782o = new T(C.class);

    /* renamed from: l, reason: collision with root package name */
    public hd.C f51783l;
    public final boolean m;
    public C4224B n;

    public C(hd.C c2, boolean z5) {
        int size = c2.size();
        this.f51866h = null;
        this.f51867i = size;
        this.f51783l = c2;
        this.m = z5;
    }

    @Override // md.AbstractC4242s
    public final void c() {
        hd.C c2 = this.f51783l;
        this.f51783l = null;
        this.n = null;
        if ((this.f51856a instanceof C4228d) && (c2 != null)) {
            boolean o3 = o();
            cc.i it = c2.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(o3);
            }
        }
    }

    @Override // md.AbstractC4242s
    public final void i() {
        C4224B c4224b = this.n;
        if (c4224b != null) {
            c4224b.c();
        }
    }

    @Override // md.AbstractC4242s
    public final String j() {
        hd.C c2 = this.f51783l;
        if (c2 == null) {
            return super.j();
        }
        return "futures=" + c2;
    }

    public final void p(hd.C c2) {
        int p10 = AbstractC4248y.f51864j.p(this);
        P4.y.w("Less than 0 remaining futures", p10 >= 0);
        if (p10 == 0) {
            if (c2 != null) {
                cc.i it = c2.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        try {
                            Rj.J.y(future);
                        } catch (ExecutionException e10) {
                            q(e10.getCause());
                        } catch (Throwable th2) {
                            q(th2);
                        }
                    }
                }
            }
            this.f51866h = null;
            C4224B c4224b = this.n;
            if (c4224b != null) {
                try {
                    c4224b.f51777c.execute(c4224b);
                } catch (RejectedExecutionException e11) {
                    c4224b.f51778d.m(e11);
                }
            }
            this.f51783l = null;
        }
    }

    public final void q(Throwable th2) {
        th2.getClass();
        if (this.m && !m(th2)) {
            Set set = this.f51866h;
            if (set == null) {
                Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                newSetFromMap.getClass();
                if (!(this.f51856a instanceof C4228d)) {
                    Throwable a2 = a();
                    Objects.requireNonNull(a2);
                    while (a2 != null && newSetFromMap.add(a2)) {
                        a2 = a2.getCause();
                    }
                }
                AbstractC4248y.f51864j.n(this, newSetFromMap);
                Set set2 = this.f51866h;
                Objects.requireNonNull(set2);
                set = set2;
            }
            for (Throwable th3 = th2; th3 != null; th3 = th3.getCause()) {
                if (set.add(th3)) {
                }
            }
            f51782o.a().log(Level.SEVERE, th2 instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th2);
            return;
        }
        boolean z5 = th2 instanceof Error;
        if (z5) {
            f51782o.a().log(Level.SEVERE, z5 ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th2);
        }
    }

    public final void r() {
        Objects.requireNonNull(this.f51783l);
        if (this.f51783l.isEmpty()) {
            C4224B c4224b = this.n;
            if (c4224b != null) {
                try {
                    c4224b.f51777c.execute(c4224b);
                    return;
                } catch (RejectedExecutionException e10) {
                    c4224b.f51778d.m(e10);
                    return;
                }
            }
            return;
        }
        boolean z5 = this.m;
        D d7 = D.f51784a;
        if (!z5) {
            RunnableC3658B runnableC3658B = new RunnableC3658B(21, this, (Object) null);
            cc.i it = this.f51783l.iterator();
            while (it.hasNext()) {
                ListenableFuture listenableFuture = (ListenableFuture) it.next();
                if (listenableFuture.isDone()) {
                    p(null);
                } else {
                    listenableFuture.z(runnableC3658B, d7);
                }
            }
            return;
        }
        cc.i it2 = this.f51783l.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            ListenableFuture listenableFuture2 = (ListenableFuture) it2.next();
            int i11 = i10 + 1;
            if (listenableFuture2.isDone()) {
                s(listenableFuture2);
            } else {
                listenableFuture2.z(new RunnableC3658B(this, i10, listenableFuture2), d7);
            }
            i10 = i11;
        }
    }

    public final void s(ListenableFuture listenableFuture) {
        try {
            if (listenableFuture.isCancelled()) {
                this.f51783l = null;
                cancel(false);
            } else {
                try {
                    Rj.J.y(listenableFuture);
                } catch (ExecutionException e10) {
                    q(e10.getCause());
                } catch (Throwable th2) {
                    q(th2);
                }
            }
        } finally {
            p(null);
        }
    }
}

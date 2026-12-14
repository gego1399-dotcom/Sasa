package nc;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzr;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: nc.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC4379e1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f52607a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zzr f52608b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4394j1 f52609c;

    public RunnableC4379e1(C4394j1 c4394j1, AtomicReference atomicReference, zzr zzrVar) {
        this.f52607a = atomicReference;
        this.f52608b = zzrVar;
        Objects.requireNonNull(c4394j1);
        this.f52609c = c4394j1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C4394j1 c4394j1;
        C4390i0 c4390i0;
        Z z5;
        AtomicReference atomicReference2 = this.f52607a;
        synchronized (atomicReference2) {
            try {
                try {
                    c4394j1 = this.f52609c;
                    c4390i0 = (C4390i0) c4394j1.f50144b;
                    z5 = c4390i0.f52672f;
                    C4390i0.k(z5);
                } catch (RemoteException e10) {
                    S s6 = ((C4390i0) this.f52609c.f50144b).f52673g;
                    C4390i0.m(s6);
                    s6.f52428g.c(e10, "Failed to get app instance id");
                    atomicReference = this.f52607a;
                }
                if (z5.I().i(EnumC4414s0.ANALYTICS_STORAGE)) {
                    InterfaceC4355C interfaceC4355C = c4394j1.f52698e;
                    if (interfaceC4355C != null) {
                        zzr zzrVar = this.f52608b;
                        Preconditions.checkNotNull(zzrVar);
                        atomicReference2.set(interfaceC4355C.R(zzrVar));
                        String str = (String) atomicReference2.get();
                        if (str != null) {
                            O0 o02 = ((C4390i0) c4394j1.f50144b).n;
                            C4390i0.l(o02);
                            o02.f52404h.set(str);
                            Z z6 = c4390i0.f52672f;
                            C4390i0.k(z6);
                            z6.f52540h.d(str);
                        }
                        c4394j1.O();
                        atomicReference = this.f52607a;
                        atomicReference.notify();
                        return;
                    }
                    S s10 = c4390i0.f52673g;
                    C4390i0.m(s10);
                    s10.f52428g.b("Failed to get app instance id");
                } else {
                    S s11 = c4390i0.f52673g;
                    C4390i0.m(s11);
                    s11.f52433l.b("Analytics storage consent denied; will not get app instance id");
                    O0 o03 = ((C4390i0) c4394j1.f50144b).n;
                    C4390i0.l(o03);
                    o03.f52404h.set(null);
                    Z z10 = c4390i0.f52672f;
                    C4390i0.k(z10);
                    z10.f52540h.d(null);
                    atomicReference2.set(null);
                }
                atomicReference2.notify();
            } catch (Throwable th2) {
                this.f52607a.notify();
                throw th2;
            }
        }
    }
}

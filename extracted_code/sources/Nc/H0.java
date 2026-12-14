package nc;

import R1.RunnableC0756f0;
import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzoo;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class H0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52340a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f52341b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0 f52342c;

    public /* synthetic */ H0(O0 o02, AtomicReference atomicReference, int i10) {
        this.f52340a = i10;
        this.f52341b = atomicReference;
        this.f52342c = o02;
    }

    private final void a() {
        AtomicReference atomicReference = this.f52341b;
        synchronized (atomicReference) {
            try {
                try {
                    C4390i0 c4390i0 = (C4390i0) this.f52342c.f50144b;
                    atomicReference.set(Double.valueOf(c4390i0.f52671e.L(c4390i0.r().H(), AbstractC4427z.f52955e0)));
                } finally {
                    this.f52341b.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52340a) {
            case 0:
                AtomicReference atomicReference = this.f52341b;
                synchronized (atomicReference) {
                    try {
                        try {
                            C4390i0 c4390i0 = (C4390i0) this.f52342c.f50144b;
                            atomicReference.set(Boolean.valueOf(c4390i0.f52671e.M(c4390i0.r().H(), AbstractC4427z.f52945a0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.f52341b;
                synchronized (atomicReference2) {
                    try {
                        try {
                            C4390i0 c4390i02 = (C4390i0) this.f52342c.f50144b;
                            atomicReference2.set(c4390i02.f52671e.I(c4390i02.r().H(), AbstractC4427z.b0));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 2:
                AtomicReference atomicReference3 = this.f52341b;
                synchronized (atomicReference3) {
                    try {
                        try {
                            C4390i0 c4390i03 = (C4390i0) this.f52342c.f50144b;
                            atomicReference3.set(Long.valueOf(c4390i03.f52671e.J(c4390i03.r().H(), AbstractC4427z.c0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                AtomicReference atomicReference4 = this.f52341b;
                synchronized (atomicReference4) {
                    try {
                        try {
                            C4390i0 c4390i04 = (C4390i0) this.f52342c.f50144b;
                            atomicReference4.set(Integer.valueOf(c4390i04.f52671e.K(c4390i04.r().H(), AbstractC4427z.f52952d0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 4:
                a();
                return;
            case 5:
                O0 o02 = this.f52342c;
                Z z5 = ((C4390i0) o02.f50144b).f52672f;
                C4390i0.k(z5);
                Bundle s6 = z5.f52545o.s();
                C4394j1 p10 = ((C4390i0) o02.f50144b).p();
                AtomicReference atomicReference5 = this.f52341b;
                p10.B();
                p10.C();
                p10.P(new RunnableC0756f0(p10, atomicReference5, p10.R(false), s6, 13));
                return;
            default:
                C4394j1 p11 = ((C4390i0) this.f52342c.f50144b).p();
                zzoo f6 = zzoo.f(U0.SGTM_CLIENT);
                AtomicReference atomicReference6 = this.f52341b;
                p11.B();
                p11.C();
                p11.P(new RunnableC0756f0(p11, atomicReference6, p11.R(false), f6, 14));
                return;
        }
    }
}

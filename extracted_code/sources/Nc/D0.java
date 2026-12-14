package nc;

import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzr;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class D0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52260a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f52261b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0 f52262c;

    public D0(O0 o02, long j10, int i10) {
        this.f52260a = i10;
        switch (i10) {
            case 1:
                this.f52261b = j10;
                this.f52262c = o02;
                break;
            default:
                this.f52261b = j10;
                Objects.requireNonNull(o02);
                this.f52262c = o02;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52260a) {
            case 0:
                C4390i0 c4390i0 = (C4390i0) this.f52262c.f50144b;
                Z z5 = c4390i0.f52672f;
                C4390i0.k(z5);
                I2.w0 w0Var = z5.f52544l;
                long j10 = this.f52261b;
                w0Var.h(j10);
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.n.c(Long.valueOf(j10), "Session timeout duration set");
                break;
            default:
                O0 o02 = this.f52262c;
                o02.B();
                o02.C();
                C4390i0 c4390i02 = (C4390i0) o02.f50144b;
                S s10 = c4390i02.f52673g;
                C4390i0.m(s10);
                s10.n.b("Resetting analytics data (FE)");
                q1 q1Var = c4390i02.f52675i;
                C4390i0.l(q1Var);
                q1Var.B();
                E3.d dVar = q1Var.f52794g;
                ((E0) dVar.f3794c).c();
                long elapsedRealtime = ((C4390i0) ((q1) dVar.f3795d).f50144b).f52678l.elapsedRealtime();
                dVar.f3792a = elapsedRealtime;
                dVar.f3793b = elapsedRealtime;
                c4390i02.r().G();
                boolean z6 = !c4390i02.f();
                Z z10 = c4390i02.f52672f;
                C4390i0.k(z10);
                z10.f52539g.h(this.f52261b);
                C4390i0 c4390i03 = (C4390i0) z10.f50144b;
                Z z11 = c4390i03.f52672f;
                C4390i0.k(z11);
                if (!TextUtils.isEmpty(z11.f52552w.c())) {
                    z10.f52552w.d(null);
                }
                z10.f52547q.h(0L);
                z10.f52548r.h(0L);
                if (!c4390i03.f52671e.P()) {
                    z10.J(z6);
                }
                z10.f52553x.d(null);
                z10.f52554y.h(0L);
                z10.f52555z.t(null);
                C4394j1 p10 = c4390i02.p();
                p10.B();
                p10.C();
                zzr R5 = p10.R(false);
                p10.N();
                ((C4390i0) p10.f50144b).o().F();
                p10.P(new RunnableC4376d1(p10, R5, 0));
                C4390i0.l(q1Var);
                q1Var.f52793f.p();
                o02.f52413s = z6;
                c4390i02.p().F(new AtomicReference());
                break;
        }
    }
}

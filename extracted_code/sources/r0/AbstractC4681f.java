package r0;

import com.google.firebase.messaging.C2637g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import mi.K0;

/* renamed from: r0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4681f {

    /* renamed from: a, reason: collision with root package name */
    public l f54443a;

    /* renamed from: b, reason: collision with root package name */
    public long f54444b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f54445c;

    /* renamed from: d, reason: collision with root package name */
    public int f54446d;

    public AbstractC4681f(long j10, l lVar) {
        int i10;
        int numberOfTrailingZeros;
        this.f54443a = lVar;
        this.f54444b = j10;
        K0 k02 = n.f54458a;
        if (j10 != 0) {
            l d7 = d();
            long j11 = d7.f54456c;
            long[] jArr = d7.f54457d;
            if (jArr != null) {
                j10 = jArr[0];
            } else {
                long j12 = d7.f54455b;
                if (j12 != 0) {
                    numberOfTrailingZeros = Long.numberOfTrailingZeros(j12);
                } else {
                    long j13 = d7.f54454a;
                    if (j13 != 0) {
                        j11 += 64;
                        numberOfTrailingZeros = Long.numberOfTrailingZeros(j13);
                    }
                }
                j10 = numberOfTrailingZeros + j11;
            }
            synchronized (n.f54460c) {
                i10 = n.f54463f.a(j10);
            }
        } else {
            i10 = -1;
        }
        this.f54446d = i10;
    }

    public static void q(AbstractC4681f abstractC4681f) {
        n.f54459b.q(abstractC4681f);
    }

    public final void a() {
        synchronized (n.f54460c) {
            b();
            p();
            Unit unit = Unit.INSTANCE;
        }
    }

    public void b() {
        n.f54461d = n.f54461d.n(g());
    }

    public void c() {
        this.f54445c = true;
        synchronized (n.f54460c) {
            o();
            Unit unit = Unit.INSTANCE;
        }
    }

    public l d() {
        return this.f54443a;
    }

    public abstract Function1 e();

    public abstract boolean f();

    public long g() {
        return this.f54444b;
    }

    public int h() {
        return 0;
    }

    public abstract Function1 i();

    public final AbstractC4681f j() {
        C2637g c2637g = n.f54459b;
        AbstractC4681f abstractC4681f = (AbstractC4681f) c2637g.get();
        c2637g.q(this);
        return abstractC4681f;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(v vVar);

    public final void o() {
        int i10 = this.f54446d;
        if (i10 >= 0) {
            n.u(i10);
            this.f54446d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(l lVar) {
        this.f54443a = lVar;
    }

    public void s(long j10) {
        this.f54444b = j10;
    }

    public void t(int i10) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract AbstractC4681f u(Function1 function1);
}

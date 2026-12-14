package xk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class f extends AbstractC0115l implements y {

    /* renamed from: b, reason: collision with root package name */
    public int f57724b;

    /* renamed from: c, reason: collision with root package name */
    public List f57725c;

    /* renamed from: d, reason: collision with root package name */
    public List f57726d;

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        j d7 = d();
        d7.isInitialized();
        return d7;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // Ak.AbstractC0115l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ak.AbstractC0115l b(Ak.C0109f r3, Ak.C0113j r4) {
        /*
            r2 = this;
            r0 = 0
            uk.a r1 = xk.j.f57752h     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            xk.j r1 = new xk.j     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.e(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            xk.j r4 = (xk.j) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.e(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: xk.f.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        e((j) abstractC0120q);
        return this;
    }

    public final Object clone() {
        f fVar = new f();
        List list = Collections.EMPTY_LIST;
        fVar.f57725c = list;
        fVar.f57726d = list;
        fVar.e(d());
        return fVar;
    }

    public final j d() {
        j jVar = new j(this);
        if ((this.f57724b & 1) == 1) {
            this.f57725c = Collections.unmodifiableList(this.f57725c);
            this.f57724b &= -2;
        }
        jVar.f57754b = this.f57725c;
        if ((this.f57724b & 2) == 2) {
            this.f57726d = Collections.unmodifiableList(this.f57726d);
            this.f57724b &= -3;
        }
        jVar.f57755c = this.f57726d;
        return jVar;
    }

    public final void e(j jVar) {
        if (jVar == j.f57751g) {
            return;
        }
        if (!jVar.f57754b.isEmpty()) {
            if (this.f57725c.isEmpty()) {
                this.f57725c = jVar.f57754b;
                this.f57724b &= -2;
            } else {
                if ((this.f57724b & 1) != 1) {
                    this.f57725c = new ArrayList(this.f57725c);
                    this.f57724b |= 1;
                }
                this.f57725c.addAll(jVar.f57754b);
            }
        }
        if (!jVar.f57755c.isEmpty()) {
            if (this.f57726d.isEmpty()) {
                this.f57726d = jVar.f57755c;
                this.f57724b &= -3;
            } else {
                if ((this.f57724b & 2) != 2) {
                    this.f57726d = new ArrayList(this.f57726d);
                    this.f57724b |= 2;
                }
                this.f57726d.addAll(jVar.f57755c);
            }
        }
        this.f931a = this.f931a.n(jVar.f57753a);
    }
}

package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class U extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f56120d;

    /* renamed from: e, reason: collision with root package name */
    public int f56121e;

    /* renamed from: f, reason: collision with root package name */
    public int f56122f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f56123g;

    /* renamed from: h, reason: collision with root package name */
    public V f56124h;

    /* renamed from: i, reason: collision with root package name */
    public List f56125i;

    /* renamed from: j, reason: collision with root package name */
    public List f56126j;

    public static U f() {
        U u = new U();
        u.f56124h = V.INV;
        List list = Collections.EMPTY_LIST;
        u.f56125i = list;
        u.f56126j = list;
        return u;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        W e10 = e();
        if (e10.isInitialized()) {
            return e10;
        }
        throw new Ak.K();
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
            uk.a r1 = uk.W.n     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.W r1 = new uk.W     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.W r4 = (uk.W) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.U.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        g((W) abstractC0120q);
        return this;
    }

    public final Object clone() {
        U f6 = f();
        f6.g(e());
        return f6;
    }

    public final W e() {
        W w6 = new W(this);
        int i10 = this.f56120d;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        w6.f56134d = this.f56121e;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        w6.f56135e = this.f56122f;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        w6.f56136f = this.f56123g;
        if ((i10 & 8) == 8) {
            i11 |= 8;
        }
        w6.f56137g = this.f56124h;
        if ((i10 & 16) == 16) {
            this.f56125i = Collections.unmodifiableList(this.f56125i);
            this.f56120d &= -17;
        }
        w6.f56138h = this.f56125i;
        if ((this.f56120d & 32) == 32) {
            this.f56126j = Collections.unmodifiableList(this.f56126j);
            this.f56120d &= -33;
        }
        w6.f56139i = this.f56126j;
        w6.f56133c = i11;
        return w6;
    }

    public final void g(W w6) {
        if (w6 == W.m) {
            return;
        }
        int i10 = w6.f56133c;
        if ((i10 & 1) == 1) {
            int i11 = w6.f56134d;
            this.f56120d = 1 | this.f56120d;
            this.f56121e = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = w6.f56135e;
            this.f56120d = 2 | this.f56120d;
            this.f56122f = i12;
        }
        if ((i10 & 4) == 4) {
            boolean z5 = w6.f56136f;
            this.f56120d = 4 | this.f56120d;
            this.f56123g = z5;
        }
        if ((i10 & 8) == 8) {
            V v10 = w6.f56137g;
            v10.getClass();
            this.f56120d = 8 | this.f56120d;
            this.f56124h = v10;
        }
        if (!w6.f56138h.isEmpty()) {
            if (this.f56125i.isEmpty()) {
                this.f56125i = w6.f56138h;
                this.f56120d &= -17;
            } else {
                if ((this.f56120d & 16) != 16) {
                    this.f56125i = new ArrayList(this.f56125i);
                    this.f56120d |= 16;
                }
                this.f56125i.addAll(w6.f56138h);
            }
        }
        if (!w6.f56139i.isEmpty()) {
            if (this.f56126j.isEmpty()) {
                this.f56126j = w6.f56139i;
                this.f56120d &= -33;
            } else {
                if ((this.f56120d & 32) != 32) {
                    this.f56126j = new ArrayList(this.f56126j);
                    this.f56120d |= 32;
                }
                this.f56126j.addAll(w6.f56139i);
            }
        }
        d(w6);
        this.f931a = this.f931a.n(w6.f56132b);
    }
}

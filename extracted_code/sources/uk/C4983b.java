package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4983b extends AbstractC0115l implements Ak.y {

    /* renamed from: b, reason: collision with root package name */
    public int f56177b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC4984c f56178c;

    /* renamed from: d, reason: collision with root package name */
    public long f56179d;

    /* renamed from: e, reason: collision with root package name */
    public float f56180e;

    /* renamed from: f, reason: collision with root package name */
    public double f56181f;

    /* renamed from: g, reason: collision with root package name */
    public int f56182g;

    /* renamed from: h, reason: collision with root package name */
    public int f56183h;

    /* renamed from: i, reason: collision with root package name */
    public int f56184i;

    /* renamed from: j, reason: collision with root package name */
    public C4988g f56185j;

    /* renamed from: k, reason: collision with root package name */
    public List f56186k;

    /* renamed from: l, reason: collision with root package name */
    public int f56187l;
    public int m;

    public static C4983b e() {
        C4983b c4983b = new C4983b();
        c4983b.f56178c = EnumC4984c.BYTE;
        c4983b.f56185j = C4988g.f56258g;
        c4983b.f56186k = Collections.EMPTY_LIST;
        return c4983b;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        C4985d d7 = d();
        if (d7.isInitialized()) {
            return d7;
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
            uk.a r1 = uk.C4985d.f56212q     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.d r1 = new uk.d     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.d r4 = (uk.C4985d) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.f(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.C4983b.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        f((C4985d) abstractC0120q);
        return this;
    }

    public final Object clone() {
        C4983b e10 = e();
        e10.f(d());
        return e10;
    }

    public final C4985d d() {
        C4985d c4985d = new C4985d(this);
        int i10 = this.f56177b;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        c4985d.f56215c = this.f56178c;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        c4985d.f56216d = this.f56179d;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        c4985d.f56217e = this.f56180e;
        if ((i10 & 8) == 8) {
            i11 |= 8;
        }
        c4985d.f56218f = this.f56181f;
        if ((i10 & 16) == 16) {
            i11 |= 16;
        }
        c4985d.f56219g = this.f56182g;
        if ((i10 & 32) == 32) {
            i11 |= 32;
        }
        c4985d.f56220h = this.f56183h;
        if ((i10 & 64) == 64) {
            i11 |= 64;
        }
        c4985d.f56221i = this.f56184i;
        if ((i10 & 128) == 128) {
            i11 |= 128;
        }
        c4985d.f56222j = this.f56185j;
        if ((i10 & 256) == 256) {
            this.f56186k = Collections.unmodifiableList(this.f56186k);
            this.f56177b &= -257;
        }
        c4985d.f56223k = this.f56186k;
        if ((i10 & 512) == 512) {
            i11 |= 256;
        }
        c4985d.f56224l = this.f56187l;
        if ((i10 & 1024) == 1024) {
            i11 |= 512;
        }
        c4985d.m = this.m;
        c4985d.f56214b = i11;
        return c4985d;
    }

    public final void f(C4985d c4985d) {
        C4988g c4988g;
        if (c4985d == C4985d.f56211p) {
            return;
        }
        if ((c4985d.f56214b & 1) == 1) {
            EnumC4984c enumC4984c = c4985d.f56215c;
            enumC4984c.getClass();
            this.f56177b = 1 | this.f56177b;
            this.f56178c = enumC4984c;
        }
        int i10 = c4985d.f56214b;
        if ((i10 & 2) == 2) {
            long j10 = c4985d.f56216d;
            this.f56177b |= 2;
            this.f56179d = j10;
        }
        if ((i10 & 4) == 4) {
            float f6 = c4985d.f56217e;
            this.f56177b = 4 | this.f56177b;
            this.f56180e = f6;
        }
        if ((i10 & 8) == 8) {
            double d7 = c4985d.f56218f;
            this.f56177b |= 8;
            this.f56181f = d7;
        }
        if ((i10 & 16) == 16) {
            int i11 = c4985d.f56219g;
            this.f56177b = 16 | this.f56177b;
            this.f56182g = i11;
        }
        if ((i10 & 32) == 32) {
            int i12 = c4985d.f56220h;
            this.f56177b = 32 | this.f56177b;
            this.f56183h = i12;
        }
        if ((i10 & 64) == 64) {
            int i13 = c4985d.f56221i;
            this.f56177b = 64 | this.f56177b;
            this.f56184i = i13;
        }
        if ((i10 & 128) == 128) {
            C4988g c4988g2 = c4985d.f56222j;
            if ((this.f56177b & 128) != 128 || (c4988g = this.f56185j) == C4988g.f56258g) {
                this.f56185j = c4988g2;
            } else {
                C4987f c4987f = new C4987f(0);
                c4987f.f56254d = Collections.EMPTY_LIST;
                c4987f.i(c4988g);
                c4987f.i(c4988g2);
                this.f56185j = c4987f.e();
            }
            this.f56177b |= 128;
        }
        if (!c4985d.f56223k.isEmpty()) {
            if (this.f56186k.isEmpty()) {
                this.f56186k = c4985d.f56223k;
                this.f56177b &= -257;
            } else {
                if ((this.f56177b & 256) != 256) {
                    this.f56186k = new ArrayList(this.f56186k);
                    this.f56177b |= 256;
                }
                this.f56186k.addAll(c4985d.f56223k);
            }
        }
        int i14 = c4985d.f56214b;
        if ((i14 & 256) == 256) {
            int i15 = c4985d.f56224l;
            this.f56177b |= 512;
            this.f56187l = i15;
        }
        if ((i14 & 512) == 512) {
            int i16 = c4985d.m;
            this.f56177b |= 1024;
            this.m = i16;
        }
        this.f931a = this.f931a.n(c4985d.f56213a);
    }
}

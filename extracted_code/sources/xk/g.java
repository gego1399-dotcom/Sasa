package xk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class g extends AbstractC0115l implements y {

    /* renamed from: b, reason: collision with root package name */
    public int f57727b;

    /* renamed from: c, reason: collision with root package name */
    public int f57728c;

    /* renamed from: d, reason: collision with root package name */
    public int f57729d;

    /* renamed from: e, reason: collision with root package name */
    public Object f57730e;

    /* renamed from: f, reason: collision with root package name */
    public h f57731f;

    /* renamed from: g, reason: collision with root package name */
    public List f57732g;

    /* renamed from: h, reason: collision with root package name */
    public List f57733h;

    public static g e() {
        g gVar = new g();
        gVar.f57728c = 1;
        gVar.f57730e = "";
        gVar.f57731f = h.NONE;
        List list = Collections.EMPTY_LIST;
        gVar.f57732g = list;
        gVar.f57733h = list;
        return gVar;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        i d7 = d();
        d7.isInitialized();
        return d7;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // Ak.AbstractC0115l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ak.AbstractC0115l b(Ak.C0109f r2, Ak.C0113j r3) {
        /*
            r1 = this;
            r3 = 0
            uk.a r0 = xk.i.n     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            xk.i r0 = new xk.i     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.f(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            Ak.b r0 = r2.f944a     // Catch: java.lang.Throwable -> Lf
            xk.i r0 = (xk.i) r0     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            r3 = r0
        L19:
            if (r3 == 0) goto L1e
            r1.f(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xk.g.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        f((i) abstractC0120q);
        return this;
    }

    public final Object clone() {
        g e10 = e();
        e10.f(d());
        return e10;
    }

    public final i d() {
        i iVar = new i(this);
        int i10 = this.f57727b;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        iVar.f57741c = this.f57728c;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        iVar.f57742d = this.f57729d;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        iVar.f57743e = this.f57730e;
        if ((i10 & 8) == 8) {
            i11 |= 8;
        }
        iVar.f57744f = this.f57731f;
        if ((i10 & 16) == 16) {
            this.f57732g = Collections.unmodifiableList(this.f57732g);
            this.f57727b &= -17;
        }
        iVar.f57745g = this.f57732g;
        if ((this.f57727b & 32) == 32) {
            this.f57733h = Collections.unmodifiableList(this.f57733h);
            this.f57727b &= -33;
        }
        iVar.f57747i = this.f57733h;
        iVar.f57740b = i11;
        return iVar;
    }

    public final void f(i iVar) {
        if (iVar == i.m) {
            return;
        }
        int i10 = iVar.f57740b;
        if ((i10 & 1) == 1) {
            int i11 = iVar.f57741c;
            this.f57727b = 1 | this.f57727b;
            this.f57728c = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = iVar.f57742d;
            this.f57727b = 2 | this.f57727b;
            this.f57729d = i12;
        }
        if ((i10 & 4) == 4) {
            this.f57727b |= 4;
            this.f57730e = iVar.f57743e;
        }
        if ((i10 & 8) == 8) {
            h hVar = iVar.f57744f;
            hVar.getClass();
            this.f57727b = 8 | this.f57727b;
            this.f57731f = hVar;
        }
        if (!iVar.f57745g.isEmpty()) {
            if (this.f57732g.isEmpty()) {
                this.f57732g = iVar.f57745g;
                this.f57727b &= -17;
            } else {
                if ((this.f57727b & 16) != 16) {
                    this.f57732g = new ArrayList(this.f57732g);
                    this.f57727b |= 16;
                }
                this.f57732g.addAll(iVar.f57745g);
            }
        }
        if (!iVar.f57747i.isEmpty()) {
            if (this.f57733h.isEmpty()) {
                this.f57733h = iVar.f57747i;
                this.f57727b &= -33;
            } else {
                if ((this.f57727b & 32) != 32) {
                    this.f57733h = new ArrayList(this.f57733h);
                    this.f57727b |= 32;
                }
                this.f57733h.addAll(iVar.f57747i);
            }
        }
        this.f931a = this.f931a.n(iVar.f57739a);
    }
}

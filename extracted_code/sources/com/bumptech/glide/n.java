package com.bumptech.glide;

import Ak.J;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import y.C5263f;

/* loaded from: classes3.dex */
public final class n extends U6.a {

    /* renamed from: A, reason: collision with root package name */
    public boolean f25545A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f25546B;

    /* renamed from: q, reason: collision with root package name */
    public final Context f25547q;

    /* renamed from: r, reason: collision with root package name */
    public final p f25548r;

    /* renamed from: s, reason: collision with root package name */
    public final Class f25549s;

    /* renamed from: t, reason: collision with root package name */
    public final e f25550t;
    public a u;

    /* renamed from: v, reason: collision with root package name */
    public Object f25551v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayList f25552w;

    /* renamed from: x, reason: collision with root package name */
    public n f25553x;

    /* renamed from: y, reason: collision with root package name */
    public n f25554y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f25555z = true;

    static {
    }

    public n(b bVar, p pVar, Class cls, Context context) {
        U6.f fVar;
        this.f25548r = pVar;
        this.f25549s = cls;
        this.f25547q = context;
        C5263f c5263f = pVar.f25559a.f25480c.f25497f;
        a aVar = (a) c5263f.get(cls);
        if (aVar == null) {
            Iterator it = ((J) c5263f.entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    aVar = (a) entry.getValue();
                }
            }
        }
        this.u = aVar == null ? e.f25491k : aVar;
        this.f25550t = bVar.f25480c;
        Iterator it2 = pVar.f25567i.iterator();
        while (it2.hasNext()) {
            r((U6.e) it2.next());
        }
        synchronized (pVar) {
            fVar = pVar.f25568j;
        }
        a(fVar);
    }

    @Override // U6.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return super.equals(nVar) && Objects.equals(this.f25549s, nVar.f25549s) && this.u.equals(nVar.u) && Objects.equals(this.f25551v, nVar.f25551v) && Objects.equals(this.f25552w, nVar.f25552w) && Objects.equals(this.f25553x, nVar.f25553x) && Objects.equals(this.f25554y, nVar.f25554y) && this.f25555z == nVar.f25555z && this.f25545A == nVar.f25545A;
    }

    @Override // U6.a
    public final int hashCode() {
        return Y6.m.g(this.f25545A ? 1 : 0, Y6.m.g(this.f25555z ? 1 : 0, Y6.m.h(Y6.m.h(Y6.m.h(Y6.m.h(Y6.m.h(Y6.m.h(Y6.m.h(super.hashCode(), this.f25549s), this.u), this.f25551v), this.f25552w), this.f25553x), this.f25554y), null)));
    }

    public final n r(U6.e eVar) {
        if (this.m) {
            return clone().r(eVar);
        }
        if (eVar != null) {
            if (this.f25552w == null) {
                this.f25552w = new ArrayList();
            }
            this.f25552w.add(eVar);
        }
        k();
        return this;
    }

    @Override // U6.a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final n a(U6.a aVar) {
        Y6.g.b(aVar);
        return (n) super.a(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final U6.c t(Object obj, V6.c cVar, U6.e eVar, U6.d dVar, a aVar, f fVar, int i10, int i11, U6.a aVar2, Executor executor) {
        U6.d dVar2;
        U6.d dVar3;
        U6.a aVar3;
        U6.g gVar;
        f fVar2;
        if (this.f25554y != null) {
            dVar3 = new U6.b(obj, dVar);
            dVar2 = dVar3;
        } else {
            dVar2 = null;
            dVar3 = dVar;
        }
        n nVar = this.f25553x;
        if (nVar == null) {
            Context context = this.f25547q;
            e eVar2 = this.f25550t;
            aVar3 = aVar2;
            gVar = new U6.g(context, eVar2, obj, this.f25551v, this.f25549s, aVar3, i10, i11, fVar, cVar, eVar, this.f25552w, dVar3, eVar2.f25498g, aVar.f25475a, executor);
        } else {
            if (this.f25546B) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            a aVar4 = nVar.f25555z ? aVar : nVar.u;
            if (U6.a.f(nVar.f16108a, 8)) {
                fVar2 = this.f25553x.f16110c;
            } else {
                int ordinal = fVar.ordinal();
                if (ordinal == 0 || ordinal == 1) {
                    fVar2 = f.f25502a;
                } else if (ordinal == 2) {
                    fVar2 = f.f25503b;
                } else {
                    if (ordinal != 3) {
                        throw new IllegalArgumentException("unknown priority: " + this.f16110c);
                    }
                    fVar2 = f.f25504c;
                }
            }
            f fVar3 = fVar2;
            n nVar2 = this.f25553x;
            int i12 = nVar2.f16113f;
            int i13 = nVar2.f16112e;
            if (Y6.m.k(i10, i11)) {
                n nVar3 = this.f25553x;
                if (!Y6.m.k(nVar3.f16113f, nVar3.f16112e)) {
                    i12 = aVar2.f16113f;
                    i13 = aVar2.f16112e;
                }
            }
            int i14 = i13;
            int i15 = i12;
            U6.h hVar = new U6.h(obj, dVar3);
            Context context2 = this.f25547q;
            e eVar3 = this.f25550t;
            U6.h hVar2 = hVar;
            U6.g gVar2 = new U6.g(context2, eVar3, obj, this.f25551v, this.f25549s, aVar2, i10, i11, fVar, cVar, eVar, this.f25552w, hVar2, eVar3.f25498g, aVar.f25475a, executor);
            this.f25546B = true;
            n nVar4 = this.f25553x;
            U6.c t9 = nVar4.t(obj, cVar, eVar, hVar2, aVar4, fVar3, i15, i14, nVar4, executor);
            this.f25546B = false;
            hVar2.f16160c = gVar2;
            hVar2.f16161d = t9;
            aVar3 = aVar2;
            gVar = hVar2;
        }
        if (dVar2 == null) {
            return gVar;
        }
        n nVar5 = this.f25554y;
        int i16 = nVar5.f16113f;
        int i17 = nVar5.f16112e;
        if (Y6.m.k(i10, i11)) {
            n nVar6 = this.f25554y;
            if (!Y6.m.k(nVar6.f16113f, nVar6.f16112e)) {
                i16 = aVar3.f16113f;
                i17 = aVar3.f16112e;
            }
        }
        int i18 = i17;
        n nVar7 = this.f25554y;
        U6.b bVar = dVar2;
        U6.c t10 = nVar7.t(obj, cVar, eVar, bVar, nVar7.u, nVar7.f16110c, i16, i18, nVar7, executor);
        bVar.f16124c = gVar;
        bVar.f16125d = t10;
        return bVar;
    }

    @Override // U6.a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public final n clone() {
        n nVar = (n) super.clone();
        nVar.u = nVar.u.clone();
        if (nVar.f25552w != null) {
            nVar.f25552w = new ArrayList(nVar.f25552w);
        }
        n nVar2 = nVar.f25553x;
        if (nVar2 != null) {
            nVar.f25553x = nVar2.clone();
        }
        n nVar3 = nVar.f25554y;
        if (nVar3 != null) {
            nVar.f25554y = nVar3.clone();
        }
        return nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final V6.a v(android.widget.ImageView r5) {
        /*
            r4 = this;
            Y6.m.a()
            r0 = 2048(0x800, float:2.87E-42)
            int r1 = r4.f16108a
            boolean r0 = U6.a.f(r1, r0)
            if (r0 != 0) goto L6a
            android.widget.ImageView$ScaleType r0 = r5.getScaleType()
            if (r0 == 0) goto L6a
            int[] r0 = com.bumptech.glide.m.f25543a
            android.widget.ImageView$ScaleType r1 = r5.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            switch(r0) {
                case 1: goto L5a;
                case 2: goto L48;
                case 3: goto L36;
                case 4: goto L36;
                case 5: goto L36;
                case 6: goto L24;
                default: goto L23;
            }
        L23:
            goto L6a
        L24:
            com.bumptech.glide.n r0 = r4.clone()
            L6.m r2 = L6.m.f9757c
            L6.h r3 = new L6.h
            r3.<init>()
            U6.a r0 = r0.h(r2, r3)
            r0.f16120o = r1
            goto L6b
        L36:
            com.bumptech.glide.n r0 = r4.clone()
            L6.m r2 = L6.m.f9756b
            L6.t r3 = new L6.t
            r3.<init>()
            U6.a r0 = r0.h(r2, r3)
            r0.f16120o = r1
            goto L6b
        L48:
            com.bumptech.glide.n r0 = r4.clone()
            L6.m r2 = L6.m.f9757c
            L6.h r3 = new L6.h
            r3.<init>()
            U6.a r0 = r0.h(r2, r3)
            r0.f16120o = r1
            goto L6b
        L5a:
            com.bumptech.glide.n r0 = r4.clone()
            L6.m r1 = L6.m.f9758d
            L6.g r2 = new L6.g
            r2.<init>()
            U6.a r0 = r0.h(r1, r2)
            goto L6b
        L6a:
            r0 = r4
        L6b:
            com.bumptech.glide.e r1 = r4.f25550t
            V2.f r1 = r1.f25494c
            r1.getClass()
            java.lang.Class<android.graphics.Bitmap> r1 = android.graphics.Bitmap.class
            java.lang.Class r2 = r4.f25549s
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L83
            V6.a r1 = new V6.a
            r2 = 0
            r1.<init>(r5, r2)
            goto L91
        L83:
            java.lang.Class<android.graphics.drawable.Drawable> r1 = android.graphics.drawable.Drawable.class
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L98
            V6.a r1 = new V6.a
            r2 = 1
            r1.<init>(r5, r2)
        L91:
            r5 = 0
            Af.a r2 = Y6.g.f18674a
            r4.w(r1, r5, r0, r2)
            return r1
        L98:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unhandled class: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = ", try .as*(Class).transcode(ResourceTranscoder)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.n.v(android.widget.ImageView):V6.a");
    }

    public final void w(V6.c cVar, U6.e eVar, U6.a aVar, Executor executor) {
        Y6.g.b(cVar);
        if (!this.f25545A) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        U6.c t9 = t(new Object(), cVar, eVar, null, this.u, aVar.f16110c, aVar.f16113f, aVar.f16112e, aVar, executor);
        U6.c request = cVar.getRequest();
        if (t9.g(request) && (aVar.f16111d || !request.b())) {
            Y6.g.c(request, "Argument must not be null");
            if (request.isRunning()) {
                return;
            }
            request.j();
            return;
        }
        this.f25548r.i(cVar);
        cVar.a(t9);
        p pVar = this.f25548r;
        synchronized (pVar) {
            pVar.f25564f.f13783a.add(cVar);
            R6.p pVar2 = pVar.f25562d;
            ((Set) pVar2.f13781c).add(t9);
            if (pVar2.f13780b) {
                t9.clear();
                Log.isLoggable("RequestTracker", 2);
                ((HashSet) pVar2.f13782d).add(t9);
            } else {
                t9.j();
            }
        }
    }

    public final n x(String str) {
        return y(str);
    }

    public final n y(Object obj) {
        if (this.m) {
            return clone().y(obj);
        }
        this.f25551v = obj;
        this.f25545A = true;
        k();
        return this;
    }

    public final U6.e z() {
        U6.e eVar = new U6.e();
        w(eVar, eVar, this, Y6.g.f18675b);
        return eVar;
    }
}

package Ig;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Q extends r {
    public final /* synthetic */ int n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final Object f8002o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f8003p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f8004q;

    /* renamed from: r, reason: collision with root package name */
    public final Object f8005r;

    /* renamed from: s, reason: collision with root package name */
    public final Object f8006s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f8007t;

    public Q(M m) {
        this.f8002o = m;
        this.f8003p = m.a(List.class);
        this.f8004q = m.a(Map.class);
        this.f8005r = m.a(String.class);
        this.f8006s = m.a(Double.class);
        this.f8007t = m.a(Boolean.class);
    }

    public int a(y yVar) {
        String str = (String) this.f8002o;
        yVar.D();
        while (yVar.hasNext()) {
            if (yVar.h((w) this.f8006s) != -1) {
                int i10 = yVar.i((w) this.f8007t);
                if (i10 != -1) {
                    return i10;
                }
                throw new C0533t("Expected one of " + ((List) this.f8003p) + " for key '" + str + "' but found '" + yVar.W0() + "'. Register a subtype for this label.");
            }
            yVar.j();
            yVar.N();
        }
        throw new C0533t("Missing label for ".concat(str));
    }

    @Override // Ig.r
    public final Object fromJson(y yVar) {
        switch (this.n) {
            case 0:
                int ordinal = yVar.d().ordinal();
                if (ordinal == 0) {
                    return ((r) this.f8003p).fromJson(yVar);
                }
                if (ordinal == 2) {
                    return ((r) this.f8004q).fromJson(yVar);
                }
                if (ordinal == 5) {
                    return ((r) this.f8005r).fromJson(yVar);
                }
                if (ordinal == 6) {
                    return ((r) this.f8006s).fromJson(yVar);
                }
                if (ordinal == 7) {
                    return ((r) this.f8007t).fromJson(yVar);
                }
                if (ordinal == 8) {
                    yVar.c();
                    return null;
                }
                throw new IllegalStateException("Expected a value but was " + yVar.d() + " at path " + yVar.a());
            default:
                y e10 = yVar.e();
                e10.f8075f = false;
                try {
                    int a2 = a(e10);
                    e10.close();
                    if (a2 != -1) {
                        return ((r) ((ArrayList) this.f8005r).get(a2)).fromJson(yVar);
                    }
                    throw null;
                } catch (Throwable th2) {
                    e10.close();
                    throw th2;
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b0, code lost:
    
        if (r2.isAssignableFrom(r0) != false) goto L29;
     */
    @Override // Ig.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void toJson(Ig.E r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.n
            switch(r0) {
                case 0: goto L8d;
                default: goto L5;
            }
        L5:
            java.lang.Class r0 = r6.getClass()
            java.lang.Object r1 = r4.f8004q
            java.util.List r1 = (java.util.List) r1
            int r0 = r1.indexOf(r0)
            r2 = -1
            if (r0 == r2) goto L60
            java.lang.Object r1 = r4.f8005r
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r1 = r1.get(r0)
            Ig.r r1 = (Ig.r) r1
            r5.b()
            if (r1 == 0) goto L38
            java.lang.Object r2 = r4.f8002o
            java.lang.String r2 = (java.lang.String) r2
            Ig.E r2 = r5.g(r2)
            java.lang.Object r3 = r4.f8003p
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.p(r0)
        L38:
            int r0 = r5.i()
            r2 = 5
            if (r0 == r2) goto L51
            r2 = 3
            if (r0 == r2) goto L51
            r2 = 2
            if (r0 == r2) goto L51
            r2 = 1
            if (r0 != r2) goto L49
            goto L51
        L49:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Nesting problem."
            r5.<init>(r6)
            throw r5
        L51:
            int r0 = r5.f7959i
            int r2 = r5.f7951a
            r5.f7959i = r2
            r1.toJson(r5, r6)
            r5.f7959i = r0
            r5.e()
            return
        L60:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected one of "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = " but found "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", a "
            r0.append(r1)
            java.lang.Class r6 = r6.getClass()
            r0.append(r6)
            java.lang.String r6 = ". Register this subtype."
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
        L8d:
            java.lang.Class r0 = r6.getClass()
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r0 != r1) goto L9c
            r5.b()
            r5.e()
            goto Lbd
        L9c:
            java.lang.Object r1 = r4.f8002o
            Ig.M r1 = (Ig.M) r1
            java.lang.Class<java.util.Map> r2 = java.util.Map.class
            boolean r3 = r2.isAssignableFrom(r0)
            if (r3 == 0) goto Laa
        La8:
            r0 = r2
            goto Lb3
        Laa:
            java.lang.Class<java.util.Collection> r2 = java.util.Collection.class
            boolean r3 = r2.isAssignableFrom(r0)
            if (r3 == 0) goto Lb3
            goto La8
        Lb3:
            java.util.Set r2 = Kg.f.f9236a
            r3 = 0
            Ig.r r0 = r1.b(r0, r2, r3)
            r0.toJson(r5, r6)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ig.Q.toJson(Ig.E, java.lang.Object):void");
    }

    public final String toString() {
        switch (this.n) {
            case 0:
                return "JsonAdapter(Object)";
            default:
                return A.B.q(new StringBuilder("PolymorphicJsonAdapter("), (String) this.f8002o, ")");
        }
    }

    public Q(String str, List list, List list2, ArrayList arrayList) {
        this.f8002o = str;
        this.f8003p = list;
        this.f8004q = list2;
        this.f8005r = arrayList;
        this.f8006s = w.a(str);
        this.f8007t = w.a((String[]) list.toArray(new String[0]));
    }
}

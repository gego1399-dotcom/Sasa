package y1;

import g0.AbstractC3328c;
import java.util.HashSet;
import java.util.Iterator;
import mi.AbstractC4307q;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public final d f58053b;

    /* renamed from: c, reason: collision with root package name */
    public final int f58054c;

    /* renamed from: d, reason: collision with root package name */
    public c f58055d;

    /* renamed from: g, reason: collision with root package name */
    public x1.h f58058g;

    /* renamed from: a, reason: collision with root package name */
    public HashSet f58052a = null;

    /* renamed from: e, reason: collision with root package name */
    public int f58056e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f58057f = -1;

    public c(d dVar, int i10) {
        this.f58053b = dVar;
        this.f58054c = i10;
    }

    public final void a(c cVar, int i10) {
        b(cVar, i10, -1, false);
    }

    public final boolean b(c cVar, int i10, int i11, boolean z5) {
        if (cVar == null) {
            h();
            return true;
        }
        if (!z5 && !g(cVar)) {
            return false;
        }
        this.f58055d = cVar;
        if (cVar.f58052a == null) {
            cVar.f58052a = new HashSet();
        }
        this.f58055d.f58052a.add(this);
        if (i10 > 0) {
            this.f58056e = i10;
        } else {
            this.f58056e = 0;
        }
        this.f58057f = i11;
        return true;
    }

    public final int c() {
        c cVar;
        if (this.f58053b.f58080V == 8) {
            return 0;
        }
        int i10 = this.f58057f;
        return (i10 <= -1 || (cVar = this.f58055d) == null || cVar.f58053b.f58080V != 8) ? this.f58056e : i10;
    }

    public final c d() {
        int i10 = this.f58054c;
        int d7 = AbstractC3328c.d(i10);
        d dVar = this.f58053b;
        switch (d7) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return dVar.f58108z;
            case 2:
                return dVar.f58059A;
            case 3:
                return dVar.f58106x;
            case 4:
                return dVar.f58107y;
            default:
                throw new AssertionError(AbstractC4307q.n(i10));
        }
    }

    public final boolean e() {
        HashSet hashSet = this.f58052a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).d().f()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.f58055d != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(y1.c r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L5
            goto L60
        L5:
            y1.d r1 = r9.f58053b
            int r9 = r9.f58054c
            r2 = 6
            int r3 = r8.f58054c
            r4 = 1
            if (r9 != r3) goto L1c
            if (r3 != r2) goto L5e
            boolean r9 = r1.f58105w
            if (r9 == 0) goto L60
            y1.d r9 = r8.f58053b
            boolean r9 = r9.f58105w
            if (r9 != 0) goto L5e
            goto L60
        L1c:
            int r5 = g0.AbstractC3328c.d(r3)
            r6 = 8
            r7 = 9
            switch(r5) {
                case 0: goto L60;
                case 1: goto L4c;
                case 2: goto L38;
                case 3: goto L4c;
                case 4: goto L38;
                case 5: goto L60;
                case 6: goto L31;
                case 7: goto L60;
                case 8: goto L60;
                default: goto L27;
            }
        L27:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r0 = mi.AbstractC4307q.n(r3)
            r9.<init>(r0)
            throw r9
        L31:
            if (r9 == r2) goto L60
            if (r9 == r6) goto L60
            if (r9 == r7) goto L60
            goto L5e
        L38:
            r2 = 3
            if (r9 == r2) goto L41
            r2 = 5
            if (r9 != r2) goto L3f
            goto L41
        L3f:
            r2 = r0
            goto L42
        L41:
            r2 = r4
        L42:
            boolean r1 = r1 instanceof y1.h
            if (r1 == 0) goto L4b
            if (r2 != 0) goto L5e
            if (r9 != r7) goto L60
            goto L5e
        L4b:
            return r2
        L4c:
            r2 = 2
            if (r9 == r2) goto L55
            r2 = 4
            if (r9 != r2) goto L53
            goto L55
        L53:
            r2 = r0
            goto L56
        L55:
            r2 = r4
        L56:
            boolean r1 = r1 instanceof y1.h
            if (r1 == 0) goto L5f
            if (r2 != 0) goto L5e
            if (r9 != r6) goto L60
        L5e:
            return r4
        L5f:
            return r2
        L60:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.c.g(y1.c):boolean");
    }

    public final void h() {
        HashSet hashSet;
        c cVar = this.f58055d;
        if (cVar != null && (hashSet = cVar.f58052a) != null) {
            hashSet.remove(this);
        }
        this.f58055d = null;
        this.f58056e = 0;
        this.f58057f = -1;
    }

    public final void i() {
        x1.h hVar = this.f58058g;
        if (hVar == null) {
            this.f58058g = new x1.h(1);
        } else {
            hVar.c();
        }
    }

    public final String toString() {
        return this.f58053b.f58081W + ":" + AbstractC4307q.n(this.f58054c);
    }
}

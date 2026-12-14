package Ak;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: Ak.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0117n extends AbstractC0120q {

    /* renamed from: a, reason: collision with root package name */
    public final C0114k f934a;

    public AbstractC0117n() {
        this.f934a = new C0114k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x003a, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g() {
        /*
            r4 = this;
            Ak.k r0 = r4.f934a
            Ak.D r0 = r0.f929a
            r1 = 0
            r2 = r1
        L6:
            java.util.List r3 = r0.f859b
            int r3 = r3.size()
            if (r2 >= r3) goto L20
            java.util.List r3 = r0.f859b
            java.lang.Object r3 = r3.get(r2)
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            boolean r3 = Ak.C0114k.e(r3)
            if (r3 != 0) goto L1d
            goto L3a
        L1d:
            int r2 = r2 + 1
            goto L6
        L20:
            java.lang.Iterable r0 = r0.c()
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            boolean r2 = Ak.C0114k.e(r2)
            if (r2 != 0) goto L28
        L3a:
            return r1
        L3b:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Ak.AbstractC0117n.g():boolean");
    }

    public final int h() {
        D d7 = this.f934a.f929a;
        int i10 = 0;
        for (int i11 = 0; i11 < d7.f859b.size(); i11++) {
            Map.Entry entry = (Map.Entry) d7.f859b.get(i11);
            i10 += C0114k.d((C0118o) entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : d7.c()) {
            i10 += C0114k.d((C0118o) entry2.getKey(), entry2.getValue());
        }
        return i10;
    }

    public final Object i(C0119p c0119p) {
        m(c0119p);
        C0118o c0118o = c0119p.f941d;
        Object obj = this.f934a.f929a.get(c0118o);
        if (obj == null) {
            return c0119p.f939b;
        }
        if (!c0118o.f937c) {
            return c0119p.a(obj);
        }
        if (c0118o.f936b.f888a != U.f897i) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(c0119p.a(it.next()));
        }
        return arrayList;
    }

    public final boolean j(C0119p c0119p) {
        m(c0119p);
        C0118o c0118o = c0119p.f941d;
        C0114k c0114k = this.f934a;
        c0114k.getClass();
        if (c0118o.f937c) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return c0114k.f929a.get(c0118o) != null;
    }

    public final void k() {
        this.f934a.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l(Ak.C0109f r10, Ak.C0111h r11, Ak.C0113j r12, int r13) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ak.AbstractC0117n.l(Ak.f, Ak.h, Ak.j, int):boolean");
    }

    public final void m(C0119p c0119p) {
        if (c0119p.f938a != getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    public AbstractC0117n(AbstractC0116m abstractC0116m) {
        abstractC0116m.f932b.f();
        abstractC0116m.f933c = false;
        this.f934a = abstractC0116m.f932b;
    }
}

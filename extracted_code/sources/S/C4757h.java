package s;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: s.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4757h implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public C4753d f54712a;

    /* renamed from: b, reason: collision with root package name */
    public C4753d f54713b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakHashMap f54714c = new WeakHashMap();

    /* renamed from: d, reason: collision with root package name */
    public int f54715d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((s.AbstractC4755f) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof s.C4757h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            s.h r7 = (s.C4757h) r7
            int r1 = r6.f54715d
            int r3 = r7.f54715d
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            s.f r3 = (s.AbstractC4755f) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            s.f r4 = (s.AbstractC4755f) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            s.f r7 = (s.AbstractC4755f) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            return r0
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C4757h.equals(java.lang.Object):boolean");
    }

    public C4753d f(Object obj) {
        C4753d c4753d = this.f54712a;
        while (c4753d != null && !c4753d.f54703a.equals(obj)) {
            c4753d = c4753d.f54705c;
        }
        return c4753d;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i10 = 0;
        while (true) {
            AbstractC4755f abstractC4755f = (AbstractC4755f) it;
            if (!abstractC4755f.hasNext()) {
                return i10;
            }
            i10 += ((Map.Entry) abstractC4755f.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C4751b c4751b = new C4751b(this.f54712a, this.f54713b);
        this.f54714c.put(c4751b, Boolean.FALSE);
        return c4751b;
    }

    public Object n(Object obj, Object obj2) {
        C4753d f6 = f(obj);
        if (f6 != null) {
            return f6.f54704b;
        }
        C4753d c4753d = new C4753d(obj, obj2);
        this.f54715d++;
        C4753d c4753d2 = this.f54713b;
        if (c4753d2 == null) {
            this.f54712a = c4753d;
            this.f54713b = c4753d;
            return null;
        }
        c4753d2.f54705c = c4753d;
        c4753d.f54706d = c4753d2;
        this.f54713b = c4753d;
        return null;
    }

    public Object r(Object obj) {
        C4753d f6 = f(obj);
        if (f6 == null) {
            return null;
        }
        this.f54715d--;
        WeakHashMap weakHashMap = this.f54714c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC4756g) it.next()).a(f6);
            }
        }
        C4753d c4753d = f6.f54706d;
        if (c4753d != null) {
            c4753d.f54705c = f6.f54705c;
        } else {
            this.f54712a = f6.f54705c;
        }
        C4753d c4753d2 = f6.f54705c;
        if (c4753d2 != null) {
            c4753d2.f54706d = c4753d;
        } else {
            this.f54713b = c4753d;
        }
        f6.f54705c = null;
        f6.f54706d = null;
        return f6.f54704b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            AbstractC4755f abstractC4755f = (AbstractC4755f) it;
            if (!abstractC4755f.hasNext()) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(((Map.Entry) abstractC4755f.next()).toString());
            if (abstractC4755f.hasNext()) {
                sb2.append(", ");
            }
        }
    }
}

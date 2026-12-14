package Ig;

import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7990a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f7991b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public boolean f7992c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ M f7993d;

    public L(M m) {
        this.f7993d = m;
    }

    public final IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        if (!this.f7992c) {
            this.f7992c = true;
            ArrayDeque arrayDeque = this.f7991b;
            if (arrayDeque.size() != 1 || ((K) arrayDeque.getFirst()).f7987o != null) {
                StringBuilder sb2 = new StringBuilder(illegalArgumentException.getMessage());
                Iterator descendingIterator = arrayDeque.descendingIterator();
                while (descendingIterator.hasNext()) {
                    K k10 = (K) descendingIterator.next();
                    sb2.append("\nfor ");
                    Type type = k10.n;
                    String str = k10.f7987o;
                    sb2.append(type);
                    if (str != null) {
                        sb2.append(' ');
                        sb2.append(str);
                    }
                }
                return new IllegalArgumentException(sb2.toString(), illegalArgumentException);
            }
        }
        return illegalArgumentException;
    }

    public final void b(boolean z5) {
        this.f7991b.removeLast();
        if (this.f7991b.isEmpty()) {
            this.f7993d.f7996b.remove();
            if (z5) {
                synchronized (this.f7993d.f7997c) {
                    try {
                        int size = this.f7990a.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            K k10 = (K) this.f7990a.get(i10);
                            r rVar = (r) this.f7993d.f7997c.put(k10.f7988p, k10.f7989q);
                            if (rVar != null) {
                                k10.f7989q = rVar;
                                this.f7993d.f7997c.put(k10.f7988p, rVar);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }
}

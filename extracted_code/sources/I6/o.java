package I6;

import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayDeque f7549b;

    /* renamed from: a, reason: collision with root package name */
    public Object f7550a;

    static {
        char[] cArr = Y6.m.f18683a;
        f7549b = new ArrayDeque(0);
    }

    public static o a(Object obj) {
        o oVar;
        ArrayDeque arrayDeque = f7549b;
        synchronized (arrayDeque) {
            oVar = (o) arrayDeque.poll();
        }
        if (oVar == null) {
            oVar = new o();
        }
        oVar.f7550a = obj;
        return oVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof o) && this.f7550a.equals(((o) obj).f7550a);
    }

    public final int hashCode() {
        return this.f7550a.hashCode();
    }
}

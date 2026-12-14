package I6;

import B.W0;
import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public final class n extends W0 {
    @Override // B.W0
    public final void e(Object obj, Object obj2) {
        o oVar = (o) obj;
        oVar.getClass();
        ArrayDeque arrayDeque = o.f7549b;
        synchronized (arrayDeque) {
            arrayDeque.offer(oVar);
        }
    }
}

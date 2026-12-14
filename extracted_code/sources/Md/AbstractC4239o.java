package md;

import sun.misc.Unsafe;

/* renamed from: md.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC4239o {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC4242s abstractC4242s, long j10, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC4242s, j10, obj, obj2)) {
            if (unsafe.getObject(abstractC4242s, j10) != obj) {
                return false;
            }
        }
        return true;
    }
}

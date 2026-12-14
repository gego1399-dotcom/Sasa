package md;

import sun.misc.Unsafe;

/* renamed from: md.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC4238n {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC4242s abstractC4242s, long j10, C4231g c4231g, C4231g c4231g2) {
        while (!unsafe.compareAndSwapObject(abstractC4242s, j10, c4231g, c4231g2)) {
            if (unsafe.getObject(abstractC4242s, j10) != c4231g) {
                return false;
            }
        }
        return true;
    }
}

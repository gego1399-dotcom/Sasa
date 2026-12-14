package md;

import sun.misc.Unsafe;

/* renamed from: md.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC4237m {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC4242s abstractC4242s, long j10, r rVar, r rVar2) {
        while (!unsafe.compareAndSwapObject(abstractC4242s, j10, rVar, rVar2)) {
            if (unsafe.getObject(abstractC4242s, j10) != rVar) {
                return false;
            }
        }
        return true;
    }
}

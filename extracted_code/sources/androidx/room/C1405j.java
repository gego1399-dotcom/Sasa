package androidx.room;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1405j extends kotlin.jvm.internal.i implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Set p02 = (Set) obj;
        Intrinsics.d(p02, "p0");
        C1406k c1406k = (C1406k) this.receiver;
        ReentrantLock reentrantLock = c1406k.f22475e;
        reentrantLock.lock();
        try {
            List G02 = CollectionsKt.G0(c1406k.f22474d.values());
            reentrantLock.unlock();
            Iterator it = G02.iterator();
            while (it.hasNext()) {
                ((C1416v) it.next()).a(p02);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}

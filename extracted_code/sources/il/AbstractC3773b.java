package il;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* renamed from: il.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3773b {

    /* renamed from: a, reason: collision with root package name */
    public static final Od.w f47213a = new Od.w("CLOSED", 3);

    public static final Object a(s sVar, long j10, Function2 function2) {
        while (true) {
            if (sVar.f47253c >= j10 && !sVar.d()) {
                return sVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f47214a;
            Object obj = atomicReferenceFieldUpdater.get(sVar);
            Od.w wVar = f47213a;
            if (obj == wVar) {
                return wVar;
            }
            s sVar2 = (s) ((c) obj);
            if (sVar2 == null) {
                sVar2 = (s) function2.invoke(Long.valueOf(sVar.f47253c + 1), sVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(sVar, null, sVar2)) {
                    if (atomicReferenceFieldUpdater.get(sVar) != null) {
                        break;
                    }
                }
                if (sVar.d()) {
                    sVar.e();
                }
            }
            sVar = sVar2;
        }
    }
}

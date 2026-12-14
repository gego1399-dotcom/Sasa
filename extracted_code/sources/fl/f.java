package fl;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* loaded from: classes.dex */
public final /* synthetic */ class f extends kotlin.jvm.internal.i implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public static final f f44799a = new f(3, i.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        i iVar = (i) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = i.f44806d;
        iVar.getClass();
        if (obj3 == k.f44830l) {
            obj3 = new n(iVar.m());
        }
        return new p(obj3);
    }
}

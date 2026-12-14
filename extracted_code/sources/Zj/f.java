package Zj;

import ak.InterfaceC1206y;
import dk.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class f extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final f f19349c = new f(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1206y module = (InterfaceC1206y) obj;
        Intrinsics.d(module, "module");
        List list = (List) io.sentry.config.a.M(((w) module.Q1(g.f19352f)).f42913e, w.f42910h[0]);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof Nk.d) {
                arrayList.add(obj2);
            }
        }
        return (Nk.d) CollectionsKt.J(arrayList);
    }
}

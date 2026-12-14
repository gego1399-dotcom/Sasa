package Qk;

import bk.InterfaceC1530b;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class F extends e0 implements Tk.d, Tk.e {
    @Override // Qk.e0
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public abstract F B(boolean z5);

    @Override // Qk.e0
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public abstract F E(M m);

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", Bk.o.f2115c.x((InterfaceC1530b) it.next(), null), "] "};
            for (int i10 = 0; i10 < 3; i10++) {
                sb2.append(strArr[i10]);
            }
        }
        sb2.append(x());
        if (!t().isEmpty()) {
            CollectionsKt.S(t(), sb2, ", ", "<", ">", null, 112);
        }
        if (y()) {
            sb2.append("?");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}

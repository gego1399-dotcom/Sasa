package Uj;

import ak.AbstractC1196o;
import ak.C1195n;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class D extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public static final D f16248c = new D(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Integer b7 = AbstractC1196o.b((C1195n) obj, (C1195n) obj2);
        return Integer.valueOf(b7 == null ? 0 : b7.intValue());
    }
}

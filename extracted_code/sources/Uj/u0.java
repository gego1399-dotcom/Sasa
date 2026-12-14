package Uj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class u0 extends v0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lambda f16385b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f16386c = null;

    /* JADX WARN: Multi-variable type inference failed */
    public u0(Function0 function0) {
        this.f16385b = (Lambda) function0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final Object invoke() {
        Object obj = v0.f16390a;
        Object obj2 = this.f16386c;
        if (obj2 != null) {
            if (obj2 == obj) {
                return null;
            }
            return obj2;
        }
        Object invoke = this.f16385b.invoke();
        if (invoke != null) {
            obj = invoke;
        }
        this.f16386c = obj;
        return invoke;
    }
}

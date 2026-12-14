package gk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class p extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final p f45511c = new p(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String simpleName = ((Class) obj).getSimpleName();
        if (!C5435f.f(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return C5435f.e(simpleName);
        }
        return null;
    }
}

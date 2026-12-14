package nk;

import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class k extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final k f53252c = new k(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        gk.z it = (gk.z) obj;
        Intrinsics.d(it, "it");
        return Boolean.valueOf(!Modifier.isStatic(it.b().getModifiers()));
    }
}

package Uj;

import ak.InterfaceC1184c;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public abstract class v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final io.sentry.hints.j f16390a = new io.sentry.hints.j(6);

    public static t0 a(InterfaceC1184c interfaceC1184c, Function0 function0) {
        if (function0 != null) {
            return new t0(interfaceC1184c, function0);
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }
}

package Uj;

import java.lang.reflect.Constructor;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Uj.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0951h extends Cm.l {

    /* renamed from: c, reason: collision with root package name */
    public final Constructor f16320c;

    public C0951h(Constructor constructor) {
        Intrinsics.d(constructor, "constructor");
        this.f16320c = constructor;
    }

    @Override // Cm.l
    public final String k() {
        Class<?>[] parameterTypes = this.f16320c.getParameterTypes();
        Intrinsics.c(parameterTypes, "constructor.parameterTypes");
        return ArraysKt.S(parameterTypes, "", "<init>(", ")V", C0949f.f16310e, 24);
    }
}

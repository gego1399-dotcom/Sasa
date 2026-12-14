package Dj;

import P4.y;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Class f3570a;

    public c(Enum[] entries) {
        Intrinsics.d(entries, "entries");
        Class<?> componentType = entries.getClass().getComponentType();
        Intrinsics.checkNotNull(componentType);
        this.f3570a = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.f3570a.getEnumConstants();
        Intrinsics.c(enumConstants, "getEnumConstants(...)");
        return y.P((Enum[]) enumConstants);
    }
}

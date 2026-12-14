package Uj;

import gk.AbstractC3410e;
import java.lang.reflect.Field;
import jk.AbstractC3959A;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Uj.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0955l extends Hf.c {

    /* renamed from: c, reason: collision with root package name */
    public final Field f16336c;

    public C0955l(Field field) {
        Intrinsics.d(field, "field");
        this.f16336c = field;
    }

    public final Field Y() {
        return this.f16336c;
    }

    @Override // Hf.c
    public final String o() {
        StringBuilder sb2 = new StringBuilder();
        Field field = this.f16336c;
        String name = field.getName();
        Intrinsics.c(name, "field.name");
        sb2.append(AbstractC3959A.a(name));
        sb2.append("()");
        Class<?> type = field.getType();
        Intrinsics.c(type, "field.type");
        sb2.append(AbstractC3410e.b(type));
        return sb2.toString();
    }
}

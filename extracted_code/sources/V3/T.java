package V3;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class T extends V {

    /* renamed from: r, reason: collision with root package name */
    public final Class f16622r;

    public T(Class cls) {
        super(0, cls);
        if (cls.isEnum()) {
            this.f16622r = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
    }

    @Override // V3.V, V3.W
    public final String b() {
        return this.f16622r.getName();
    }

    @Override // V3.V
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Enum d(String str) {
        Object obj;
        Class cls = this.f16622r;
        Object[] enumConstants = cls.getEnumConstants();
        Intrinsics.c(enumConstants, "type.enumConstants");
        int length = enumConstants.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i10];
            if (kotlin.text.p.e1(((Enum) obj).name(), str, true)) {
                break;
            }
            i10++;
        }
        Enum r42 = (Enum) obj;
        if (r42 != null) {
            return r42;
        }
        StringBuilder v10 = Rh.C.v("Enum value ", str, " not found for type ");
        v10.append(cls.getName());
        v10.append('.');
        throw new IllegalArgumentException(v10.toString());
    }
}

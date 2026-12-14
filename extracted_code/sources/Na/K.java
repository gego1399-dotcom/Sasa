package Na;

import java.util.Arrays;
import java.util.EnumSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public enum K {
    /* JADX INFO: Fake field, exist only in values array */
    None(0),
    Enabled(1),
    RequireConfirm(2);


    /* renamed from: b, reason: collision with root package name */
    public static final EnumSet f10613b;

    /* renamed from: a, reason: collision with root package name */
    public final long f10617a;

    static {
        EnumSet allOf = EnumSet.allOf(K.class);
        Intrinsics.c(allOf, "allOf(SmartLoginOption::class.java)");
        f10613b = allOf;
    }

    K(long j10) {
        this.f10617a = j10;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static K[] valuesCustom() {
        return (K[]) Arrays.copyOf(values(), 3);
    }
}

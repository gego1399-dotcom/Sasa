package Da;

import java.util.Arrays;

/* loaded from: classes3.dex */
public enum e {
    ID(1),
    TEXT(2),
    TAG(4),
    DESCRIPTION(8),
    HINT(16);


    /* renamed from: a, reason: collision with root package name */
    public final int f3477a;

    e(int i10) {
        this.f3477a = i10;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static e[] valuesCustom() {
        return (e[]) Arrays.copyOf(values(), 5);
    }

    public final int a() {
        return this.f3477a;
    }
}

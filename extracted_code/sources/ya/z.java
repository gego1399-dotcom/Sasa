package ya;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f58474a;

    /* renamed from: b, reason: collision with root package name */
    public static final z f58475b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ z[] f58476c;

    static {
        z zVar = new z("GET", 0);
        f58474a = zVar;
        z zVar2 = new z("POST", 1);
        f58475b = zVar2;
        f58476c = new z[]{zVar, zVar2, new z("DELETE", 2)};
    }

    public static z valueOf(String value) {
        Intrinsics.d(value, "value");
        return (z) Enum.valueOf(z.class, value);
    }

    public static z[] values() {
        return (z[]) Arrays.copyOf(f58476c, 3);
    }
}

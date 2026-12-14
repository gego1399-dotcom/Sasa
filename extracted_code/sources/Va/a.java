package Va;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f16921a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f16922b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f16923c;

    static {
        a aVar = new a("S256", 0);
        f16921a = aVar;
        a aVar2 = new a("PLAIN", 1);
        f16922b = aVar2;
        f16923c = new a[]{aVar, aVar2};
    }

    public static a valueOf(String value) {
        Intrinsics.d(value, "value");
        return (a) Enum.valueOf(a.class, value);
    }

    public static a[] values() {
        return (a[]) Arrays.copyOf(f16923c, 2);
    }
}

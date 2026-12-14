package Ba;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1811a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f1812b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f1813c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f1814d;

    static {
        a aVar = new a("MOBILE_APP_INSTALL", 0);
        f1811a = aVar;
        a aVar2 = new a("CUSTOM", 1);
        f1812b = aVar2;
        a aVar3 = new a("OTHER", 2);
        f1813c = aVar3;
        f1814d = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String value) {
        Intrinsics.d(value, "value");
        return (a) Enum.valueOf(a.class, value);
    }

    public static a[] values() {
        return (a[]) Arrays.copyOf(f1814d, 3);
    }
}

package Pa;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f12421a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f12422b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f12423c;

    /* renamed from: d, reason: collision with root package name */
    public static final a f12424d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f12425e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f12426f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f12427g;

    static {
        a aVar = new a("Unknown", 0);
        f12421a = aVar;
        a aVar2 = new a("Analysis", 1);
        f12422b = aVar2;
        a aVar3 = new a("AnrReport", 2);
        f12423c = aVar3;
        a aVar4 = new a("CrashReport", 3);
        f12424d = aVar4;
        a aVar5 = new a("CrashShield", 4);
        f12425e = aVar5;
        a aVar6 = new a("ThreadCheck", 5);
        f12426f = aVar6;
        f12427g = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
    }

    public static a valueOf(String value) {
        Intrinsics.d(value, "value");
        return (a) Enum.valueOf(a.class, value);
    }

    public static a[] values() {
        return (a[]) Arrays.copyOf(f12427g, 6);
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        return ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? ordinal != 5 ? "Unknown" : "ThreadCheck" : "CrashShield" : "CrashReport" : "AnrReport" : "Analysis";
    }
}

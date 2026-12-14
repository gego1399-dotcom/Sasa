package Ba;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f1839a;

    /* renamed from: b, reason: collision with root package name */
    public static final g f1840b;

    /* renamed from: c, reason: collision with root package name */
    public static final g f1841c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g[] f1842d;

    static {
        g gVar = new g("ARRAY", 0);
        f1839a = gVar;
        g gVar2 = new g("BOOL", 1);
        f1840b = gVar2;
        g gVar3 = new g("INT", 2);
        f1841c = gVar3;
        f1842d = new g[]{gVar, gVar2, gVar3};
    }

    public static g valueOf(String value) {
        Intrinsics.d(value, "value");
        return (g) Enum.valueOf(g.class, value);
    }

    public static g[] values() {
        return (g[]) Arrays.copyOf(f1842d, 3);
    }
}

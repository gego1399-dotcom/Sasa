package Ba;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f1887a;

    /* renamed from: b, reason: collision with root package name */
    public static final n f1888b;

    /* renamed from: c, reason: collision with root package name */
    public static final n f1889c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ n[] f1890d;

    static {
        n nVar = new n("USER_DATA", 0);
        f1887a = nVar;
        n nVar2 = new n("APP_DATA", 1);
        f1888b = nVar2;
        n nVar3 = new n("CUSTOM_DATA", 2);
        f1889c = nVar3;
        f1890d = new n[]{nVar, nVar2, nVar3, new n("CUSTOM_EVENTS", 3)};
    }

    public static n valueOf(String value) {
        Intrinsics.d(value, "value");
        return (n) Enum.valueOf(n.class, value);
    }

    public static n[] values() {
        return (n[]) Arrays.copyOf(f1890d, 4);
    }
}

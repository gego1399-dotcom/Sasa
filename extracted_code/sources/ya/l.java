package ya;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f58425a;

    /* renamed from: b, reason: collision with root package name */
    public static final l f58426b;

    /* renamed from: c, reason: collision with root package name */
    public static final l f58427c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l[] f58428d;

    static {
        l lVar = new l("LOGIN_RECOVERABLE", 0);
        f58425a = lVar;
        l lVar2 = new l("OTHER", 1);
        f58426b = lVar2;
        l lVar3 = new l("TRANSIENT", 2);
        f58427c = lVar3;
        f58428d = new l[]{lVar, lVar2, lVar3};
    }

    public static l valueOf(String value) {
        Intrinsics.d(value, "value");
        return (l) Enum.valueOf(l.class, value);
    }

    public static l[] values() {
        return (l[]) Arrays.copyOf(f58428d, 3);
    }
}

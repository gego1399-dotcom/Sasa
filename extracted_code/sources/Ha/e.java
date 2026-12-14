package Ha;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f6301a;

    /* renamed from: b, reason: collision with root package name */
    public static final e f6302b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ e[] f6303c;

    static {
        e eVar = new e("MOBILE_INSTALL_EVENT", 0);
        f6301a = eVar;
        e eVar2 = new e("CUSTOM_APP_EVENTS", 1);
        f6302b = eVar2;
        f6303c = new e[]{eVar, eVar2};
    }

    public static e valueOf(String value) {
        Intrinsics.d(value, "value");
        return (e) Enum.valueOf(e.class, value);
    }

    public static e[] values() {
        return (e[]) Arrays.copyOf(f6303c, 2);
    }
}

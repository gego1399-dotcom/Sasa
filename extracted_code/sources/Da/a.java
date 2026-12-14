package Da;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a[] f3461a = {new a("CLICK", 0), new a("SELECTED", 1), new a("TEXT_CHANGED", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    a EF5;

    public static a valueOf(String value) {
        Intrinsics.d(value, "value");
        return (a) Enum.valueOf(a.class, value);
    }

    public static a[] values() {
        return (a[]) Arrays.copyOf(f3461a, 3);
    }
}

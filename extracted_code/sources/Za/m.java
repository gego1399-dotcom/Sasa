package za;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f59124a;

    /* renamed from: b, reason: collision with root package name */
    public static final m f59125b;

    /* renamed from: c, reason: collision with root package name */
    public static final m f59126c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ m[] f59127d;

    static {
        m mVar = new m("SUCCESS", 0);
        f59124a = mVar;
        m mVar2 = new m("SERVER_ERROR", 1);
        f59125b = mVar2;
        m mVar3 = new m("NO_CONNECTIVITY", 2);
        f59126c = mVar3;
        f59127d = new m[]{mVar, mVar2, mVar3, new m("UNKNOWN_ERROR", 3)};
    }

    public static m valueOf(String value) {
        Intrinsics.d(value, "value");
        return (m) Enum.valueOf(m.class, value);
    }

    public static m[] values() {
        return (m[]) Arrays.copyOf(f59127d, 4);
    }
}

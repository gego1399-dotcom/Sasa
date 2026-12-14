package bm;

import Dj.b;
import P4.y;
import a4.C1123a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bm.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1544a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1123a f23245a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC1544a[] f23246b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b f23247c;

    static {
        EnumC1544a[] enumC1544aArr = {new EnumC1544a("ZERO", 0), new EnumC1544a("ONE", 1), new EnumC1544a("TWO", 2), new EnumC1544a("FEW", 3), new EnumC1544a("MANY", 4), new EnumC1544a("OTHER", 5)};
        f23246b = enumC1544aArr;
        f23247c = y.P(enumC1544aArr);
        f23245a = new C1123a(12);
    }

    public static EnumC1544a valueOf(String str) {
        return (EnumC1544a) Enum.valueOf(EnumC1544a.class, str);
    }

    public static EnumC1544a[] values() {
        return (EnumC1544a[]) f23246b.clone();
    }
}

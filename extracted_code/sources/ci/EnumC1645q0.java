package ci;

import a4.C1123a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ci.q0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1645q0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C1123a f24010b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1645q0[] f24011c;

    /* renamed from: a, reason: collision with root package name */
    public final int f24012a;

    static {
        EnumC1645q0[] enumC1645q0Arr = {new EnumC1645q0("MITERED", 0, 0), new EnumC1645q0("BEVEL", 1, 1), new EnumC1645q0("ROUND", 2, 2)};
        f24011c = enumC1645q0Arr;
        P4.y.P(enumC1645q0Arr);
        f24010b = new C1123a(27);
    }

    public EnumC1645q0(String str, int i10, int i11) {
        this.f24012a = i11;
    }

    public static EnumC1645q0 valueOf(String str) {
        return (EnumC1645q0) Enum.valueOf(EnumC1645q0.class, str);
    }

    public static EnumC1645q0[] values() {
        return (EnumC1645q0[]) f24011c.clone();
    }

    public final int a() {
        return this.f24012a;
    }
}

package ci;

import a4.C1123a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ci.t0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1650t0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C1123a f24027b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1650t0 f24028c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1650t0[] f24029d;

    /* renamed from: a, reason: collision with root package name */
    public final int f24030a;

    static {
        EnumC1650t0 enumC1650t0 = new EnumC1650t0("AUTO", 0, 0);
        EnumC1650t0 enumC1650t02 = new EnumC1650t0("NONE", 1, 1);
        f24028c = enumC1650t02;
        EnumC1650t0[] enumC1650t0Arr = {enumC1650t0, enumC1650t02};
        f24029d = enumC1650t0Arr;
        P4.y.P(enumC1650t0Arr);
        f24027b = new C1123a(28);
    }

    public EnumC1650t0(String str, int i10, int i11) {
        this.f24030a = i11;
    }

    public static EnumC1650t0 valueOf(String str) {
        return (EnumC1650t0) Enum.valueOf(EnumC1650t0.class, str);
    }

    public static EnumC1650t0[] values() {
        return (EnumC1650t0[]) f24029d.clone();
    }

    public final int a() {
        return this.f24030a;
    }
}

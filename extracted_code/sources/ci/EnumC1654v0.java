package ci;

import a4.C1123a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ci.v0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1654v0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C1123a f24051b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1654v0[] f24052c;

    /* renamed from: a, reason: collision with root package name */
    public final int f24053a;

    static {
        EnumC1654v0[] enumC1654v0Arr = {new EnumC1654v0("NONE", 0, 0), new EnumC1654v0("NORMAL", 1, 1), new EnumC1654v0("SATELLITE", 2, 2), new EnumC1654v0("TERRAIN", 3, 3), new EnumC1654v0("HYBRID", 4, 4)};
        f24052c = enumC1654v0Arr;
        P4.y.P(enumC1654v0Arr);
        f24051b = new C1123a(29);
    }

    public EnumC1654v0(String str, int i10, int i11) {
        this.f24053a = i11;
    }

    public static EnumC1654v0 valueOf(String str) {
        return (EnumC1654v0) Enum.valueOf(EnumC1654v0.class, str);
    }

    public static EnumC1654v0[] values() {
        return (EnumC1654v0[]) f24052c.clone();
    }

    public final int a() {
        return this.f24053a;
    }
}

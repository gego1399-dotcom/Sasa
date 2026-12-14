package ci;

import a4.C1123a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ci.f0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1623f0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C1123a f23903b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1623f0[] f23904c;

    /* renamed from: a, reason: collision with root package name */
    public final int f23905a;

    static {
        EnumC1623f0[] enumC1623f0Arr = {new EnumC1623f0("BUTT_CAP", 0, 0), new EnumC1623f0("ROUND_CAP", 1, 1), new EnumC1623f0("SQUARE_CAP", 2, 2), new EnumC1623f0("CUSTOM_CAP", 3, 3)};
        f23904c = enumC1623f0Arr;
        P4.y.P(enumC1623f0Arr);
        f23903b = new C1123a(26);
    }

    public EnumC1623f0(String str, int i10, int i11) {
        this.f23905a = i11;
    }

    public static EnumC1623f0 valueOf(String str) {
        return (EnumC1623f0) Enum.valueOf(EnumC1623f0.class, str);
    }

    public static EnumC1623f0[] values() {
        return (EnumC1623f0[]) f23904c.clone();
    }

    public final int a() {
        return this.f23905a;
    }
}

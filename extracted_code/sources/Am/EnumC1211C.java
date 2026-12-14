package am;

import a4.C1123a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: am.C, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1211C implements k {

    /* renamed from: a, reason: collision with root package name */
    public static final C1123a f20111a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1211C f20112b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1211C f20113c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1211C[] f20114d;

    static {
        EnumC1211C enumC1211C = new EnumC1211C("LIGHT", 0);
        f20112b = enumC1211C;
        EnumC1211C enumC1211C2 = new EnumC1211C("DARK", 1);
        f20113c = enumC1211C2;
        EnumC1211C[] enumC1211CArr = {enumC1211C, enumC1211C2};
        f20114d = enumC1211CArr;
        P4.y.P(enumC1211CArr);
        f20111a = new C1123a(3);
    }

    public static EnumC1211C valueOf(String str) {
        return (EnumC1211C) Enum.valueOf(EnumC1211C.class, str);
    }

    public static EnumC1211C[] values() {
        return (EnumC1211C[]) f20114d.clone();
    }
}

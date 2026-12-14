package com.google.android.recaptcha.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes3.dex */
public final class N {

    /* renamed from: b, reason: collision with root package name */
    public static final N f31858b;

    /* renamed from: c, reason: collision with root package name */
    public static final N f31859c;

    /* renamed from: d, reason: collision with root package name */
    public static final N[] f31860d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ N[] f31861e;

    /* renamed from: a, reason: collision with root package name */
    public final int f31862a;

    /* JADX INFO: Fake field, exist only in values array */
    N EF0;

    static {
        EnumC2410e0 enumC2410e0 = EnumC2410e0.f32274e;
        N n = new N("DOUBLE", 0, 0, 1, enumC2410e0);
        EnumC2410e0 enumC2410e02 = EnumC2410e0.f32273d;
        N n3 = new N("FLOAT", 1, 1, 1, enumC2410e02);
        EnumC2410e0 enumC2410e03 = EnumC2410e0.f32272c;
        N n10 = new N("INT64", 2, 2, 1, enumC2410e03);
        N n11 = new N("UINT64", 3, 3, 1, enumC2410e03);
        EnumC2410e0 enumC2410e04 = EnumC2410e0.f32271b;
        N n12 = new N("INT32", 4, 4, 1, enumC2410e04);
        N n13 = new N("FIXED64", 5, 5, 1, enumC2410e03);
        N n14 = new N("FIXED32", 6, 6, 1, enumC2410e04);
        EnumC2410e0 enumC2410e05 = EnumC2410e0.f32275f;
        N n15 = new N("BOOL", 7, 7, 1, enumC2410e05);
        EnumC2410e0 enumC2410e06 = EnumC2410e0.f32276g;
        N n16 = new N("STRING", 8, 8, 1, enumC2410e06);
        EnumC2410e0 enumC2410e07 = EnumC2410e0.f32279j;
        N n17 = new N("MESSAGE", 9, 9, 1, enumC2410e07);
        EnumC2410e0 enumC2410e08 = EnumC2410e0.f32277h;
        N n18 = new N("BYTES", 10, 10, 1, enumC2410e08);
        N n19 = new N("UINT32", 11, 11, 1, enumC2410e04);
        EnumC2410e0 enumC2410e09 = EnumC2410e0.f32278i;
        N n20 = new N("ENUM", 12, 12, 1, enumC2410e09);
        N n21 = new N("SFIXED32", 13, 13, 1, enumC2410e04);
        N n22 = new N("SFIXED64", 14, 14, 1, enumC2410e03);
        N n23 = new N("SINT32", 15, 15, 1, enumC2410e04);
        N n24 = new N("SINT64", 16, 16, 1, enumC2410e03);
        N n25 = new N("GROUP", 17, 17, 1, enumC2410e07);
        N n26 = new N("DOUBLE_LIST", 18, 18, 2, enumC2410e0);
        N n27 = new N("FLOAT_LIST", 19, 19, 2, enumC2410e02);
        N n28 = new N("INT64_LIST", 20, 20, 2, enumC2410e03);
        N n29 = new N("UINT64_LIST", 21, 21, 2, enumC2410e03);
        N n30 = new N("INT32_LIST", 22, 22, 2, enumC2410e04);
        N n31 = new N("FIXED64_LIST", 23, 23, 2, enumC2410e03);
        N n32 = new N("FIXED32_LIST", 24, 24, 2, enumC2410e04);
        N n33 = new N("BOOL_LIST", 25, 25, 2, enumC2410e05);
        N n34 = new N("STRING_LIST", 26, 26, 2, enumC2410e06);
        N n35 = new N("MESSAGE_LIST", 27, 27, 2, enumC2410e07);
        N n36 = new N("BYTES_LIST", 28, 28, 2, enumC2410e08);
        N n37 = new N("UINT32_LIST", 29, 29, 2, enumC2410e04);
        N n38 = new N("ENUM_LIST", 30, 30, 2, enumC2410e09);
        N n39 = new N("SFIXED32_LIST", 31, 31, 2, enumC2410e04);
        N n40 = new N("SFIXED64_LIST", 32, 32, 2, enumC2410e03);
        N n41 = new N("SINT32_LIST", 33, 33, 2, enumC2410e04);
        N n42 = new N("SINT64_LIST", 34, 34, 2, enumC2410e03);
        N n43 = new N("DOUBLE_LIST_PACKED", 35, 35, 3, enumC2410e0);
        f31858b = n43;
        N n44 = new N("FLOAT_LIST_PACKED", 36, 36, 3, enumC2410e02);
        N n45 = new N("INT64_LIST_PACKED", 37, 37, 3, enumC2410e03);
        N n46 = new N("UINT64_LIST_PACKED", 38, 38, 3, enumC2410e03);
        N n47 = new N("INT32_LIST_PACKED", 39, 39, 3, enumC2410e04);
        N n48 = new N("FIXED64_LIST_PACKED", 40, 40, 3, enumC2410e03);
        N n49 = new N("FIXED32_LIST_PACKED", 41, 41, 3, enumC2410e04);
        N n50 = new N("BOOL_LIST_PACKED", 42, 42, 3, enumC2410e05);
        N n51 = new N("UINT32_LIST_PACKED", 43, 43, 3, enumC2410e04);
        N n52 = new N("ENUM_LIST_PACKED", 44, 44, 3, enumC2410e09);
        N n53 = new N("SFIXED32_LIST_PACKED", 45, 45, 3, enumC2410e04);
        N n54 = new N("SFIXED64_LIST_PACKED", 46, 46, 3, enumC2410e03);
        N n55 = new N("SINT32_LIST_PACKED", 47, 47, 3, enumC2410e04);
        N n56 = new N("SINT64_LIST_PACKED", 48, 48, 3, enumC2410e03);
        f31859c = n56;
        f31861e = new N[]{n, n3, n10, n11, n12, n13, n14, n15, n16, n17, n18, n19, n20, n21, n22, n23, n24, n25, n26, n27, n28, n29, n30, n31, n32, n33, n34, n35, n36, n37, n38, n39, n40, n41, n42, n43, n44, n45, n46, n47, n48, n49, n50, n51, n52, n53, n54, n55, n56, new N("GROUP_LIST", 49, 49, 2, enumC2410e07), new N("MAP", 50, 50, 4, EnumC2410e0.f32270a)};
        N[] values = values();
        f31860d = new N[values.length];
        for (N n57 : values) {
            f31860d[n57.f31862a] = n57;
        }
    }

    public N(String str, int i10, int i11, int i12, EnumC2410e0 enumC2410e0) {
        this.f31862a = i11;
        int i13 = i12 - 1;
        if (i13 == 1) {
            enumC2410e0.getClass();
        } else if (i13 == 3) {
            enumC2410e0.getClass();
        }
        if (i12 == 1) {
            EnumC2410e0 enumC2410e02 = EnumC2410e0.f32270a;
            enumC2410e0.ordinal();
        }
    }

    public static N[] values() {
        return (N[]) f31861e.clone();
    }
}

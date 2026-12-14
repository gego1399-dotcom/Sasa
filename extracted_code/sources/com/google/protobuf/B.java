package com.google.protobuf;

import g0.AbstractC3328c;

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
public final class B {

    /* renamed from: b, reason: collision with root package name */
    public static final B f33358b;

    /* renamed from: c, reason: collision with root package name */
    public static final B f33359c;

    /* renamed from: d, reason: collision with root package name */
    public static final B[] f33360d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ B[] f33361e;

    /* renamed from: a, reason: collision with root package name */
    public final int f33362a;

    /* JADX INFO: Fake field, exist only in values array */
    B EF0;

    static {
        X x10 = X.f33430e;
        B b7 = new B("DOUBLE", 0, 0, 1, x10);
        X x11 = X.f33429d;
        B b8 = new B("FLOAT", 1, 1, 1, x11);
        X x12 = X.f33428c;
        B b10 = new B("INT64", 2, 2, 1, x12);
        B b11 = new B("UINT64", 3, 3, 1, x12);
        X x13 = X.f33427b;
        B b12 = new B("INT32", 4, 4, 1, x13);
        B b13 = new B("FIXED64", 5, 5, 1, x12);
        B b14 = new B("FIXED32", 6, 6, 1, x13);
        X x14 = X.f33431f;
        B b15 = new B("BOOL", 7, 7, 1, x14);
        X x15 = X.f33432g;
        B b16 = new B("STRING", 8, 8, 1, x15);
        X x16 = X.f33435j;
        B b17 = new B("MESSAGE", 9, 9, 1, x16);
        X x17 = X.f33433h;
        B b18 = new B("BYTES", 10, 10, 1, x17);
        B b19 = new B("UINT32", 11, 11, 1, x13);
        X x18 = X.f33434i;
        B b20 = new B("ENUM", 12, 12, 1, x18);
        B b21 = new B("SFIXED32", 13, 13, 1, x13);
        B b22 = new B("SFIXED64", 14, 14, 1, x12);
        B b23 = new B("SINT32", 15, 15, 1, x13);
        B b24 = new B("SINT64", 16, 16, 1, x12);
        B b25 = new B("GROUP", 17, 17, 1, x16);
        B b26 = new B("DOUBLE_LIST", 18, 18, 2, x10);
        B b27 = new B("FLOAT_LIST", 19, 19, 2, x11);
        B b28 = new B("INT64_LIST", 20, 20, 2, x12);
        B b29 = new B("UINT64_LIST", 21, 21, 2, x12);
        B b30 = new B("INT32_LIST", 22, 22, 2, x13);
        B b31 = new B("FIXED64_LIST", 23, 23, 2, x12);
        B b32 = new B("FIXED32_LIST", 24, 24, 2, x13);
        B b33 = new B("BOOL_LIST", 25, 25, 2, x14);
        B b34 = new B("STRING_LIST", 26, 26, 2, x15);
        B b35 = new B("MESSAGE_LIST", 27, 27, 2, x16);
        B b36 = new B("BYTES_LIST", 28, 28, 2, x17);
        B b37 = new B("UINT32_LIST", 29, 29, 2, x13);
        B b38 = new B("ENUM_LIST", 30, 30, 2, x18);
        B b39 = new B("SFIXED32_LIST", 31, 31, 2, x13);
        B b40 = new B("SFIXED64_LIST", 32, 32, 2, x12);
        B b41 = new B("SINT32_LIST", 33, 33, 2, x13);
        B b42 = new B("SINT64_LIST", 34, 34, 2, x12);
        B b43 = new B("DOUBLE_LIST_PACKED", 35, 35, 3, x10);
        f33358b = b43;
        B b44 = new B("FLOAT_LIST_PACKED", 36, 36, 3, x11);
        B b45 = new B("INT64_LIST_PACKED", 37, 37, 3, x12);
        B b46 = new B("UINT64_LIST_PACKED", 38, 38, 3, x12);
        B b47 = new B("INT32_LIST_PACKED", 39, 39, 3, x13);
        B b48 = new B("FIXED64_LIST_PACKED", 40, 40, 3, x12);
        B b49 = new B("FIXED32_LIST_PACKED", 41, 41, 3, x13);
        B b50 = new B("BOOL_LIST_PACKED", 42, 42, 3, x14);
        B b51 = new B("UINT32_LIST_PACKED", 43, 43, 3, x13);
        B b52 = new B("ENUM_LIST_PACKED", 44, 44, 3, x18);
        B b53 = new B("SFIXED32_LIST_PACKED", 45, 45, 3, x13);
        B b54 = new B("SFIXED64_LIST_PACKED", 46, 46, 3, x12);
        B b55 = new B("SINT32_LIST_PACKED", 47, 47, 3, x13);
        B b56 = new B("SINT64_LIST_PACKED", 48, 48, 3, x12);
        f33359c = b56;
        f33361e = new B[]{b7, b8, b10, b11, b12, b13, b14, b15, b16, b17, b18, b19, b20, b21, b22, b23, b24, b25, b26, b27, b28, b29, b30, b31, b32, b33, b34, b35, b36, b37, b38, b39, b40, b41, b42, b43, b44, b45, b46, b47, b48, b49, b50, b51, b52, b53, b54, b55, b56, new B("GROUP_LIST", 49, 49, 2, x16), new B("MAP", 50, 50, 4, X.f33426a)};
        B[] values = values();
        f33360d = new B[values.length];
        for (B b57 : values) {
            f33360d[b57.f33362a] = b57;
        }
    }

    public B(String str, int i10, int i11, int i12, X x10) {
        this.f33362a = i11;
        int d7 = AbstractC3328c.d(i12);
        if (d7 == 1) {
            x10.getClass();
        } else if (d7 == 3) {
            x10.getClass();
        }
        if (i12 == 1) {
            x10.ordinal();
        }
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f33361e.clone();
    }

    public final int a() {
        return this.f33362a;
    }
}

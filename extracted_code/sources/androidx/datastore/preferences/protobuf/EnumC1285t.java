package androidx.datastore.preferences.protobuf;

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
/* renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1285t {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1285t f21324b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1285t f21325c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1285t[] f21326d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC1285t[] f21327e;

    /* renamed from: a, reason: collision with root package name */
    public final int f21328a;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1285t EF0;

    static {
        D d7 = D.f21207e;
        EnumC1285t enumC1285t = new EnumC1285t("DOUBLE", 0, 0, 1, d7);
        D d8 = D.f21206d;
        EnumC1285t enumC1285t2 = new EnumC1285t("FLOAT", 1, 1, 1, d8);
        D d10 = D.f21205c;
        EnumC1285t enumC1285t3 = new EnumC1285t("INT64", 2, 2, 1, d10);
        EnumC1285t enumC1285t4 = new EnumC1285t("UINT64", 3, 3, 1, d10);
        D d11 = D.f21204b;
        EnumC1285t enumC1285t5 = new EnumC1285t("INT32", 4, 4, 1, d11);
        EnumC1285t enumC1285t6 = new EnumC1285t("FIXED64", 5, 5, 1, d10);
        EnumC1285t enumC1285t7 = new EnumC1285t("FIXED32", 6, 6, 1, d11);
        D d12 = D.f21208f;
        EnumC1285t enumC1285t8 = new EnumC1285t("BOOL", 7, 7, 1, d12);
        D d13 = D.f21209g;
        EnumC1285t enumC1285t9 = new EnumC1285t("STRING", 8, 8, 1, d13);
        D d14 = D.f21212j;
        EnumC1285t enumC1285t10 = new EnumC1285t("MESSAGE", 9, 9, 1, d14);
        D d15 = D.f21210h;
        EnumC1285t enumC1285t11 = new EnumC1285t("BYTES", 10, 10, 1, d15);
        EnumC1285t enumC1285t12 = new EnumC1285t("UINT32", 11, 11, 1, d11);
        D d16 = D.f21211i;
        EnumC1285t enumC1285t13 = new EnumC1285t("ENUM", 12, 12, 1, d16);
        EnumC1285t enumC1285t14 = new EnumC1285t("SFIXED32", 13, 13, 1, d11);
        EnumC1285t enumC1285t15 = new EnumC1285t("SFIXED64", 14, 14, 1, d10);
        EnumC1285t enumC1285t16 = new EnumC1285t("SINT32", 15, 15, 1, d11);
        EnumC1285t enumC1285t17 = new EnumC1285t("SINT64", 16, 16, 1, d10);
        EnumC1285t enumC1285t18 = new EnumC1285t("GROUP", 17, 17, 1, d14);
        EnumC1285t enumC1285t19 = new EnumC1285t("DOUBLE_LIST", 18, 18, 2, d7);
        EnumC1285t enumC1285t20 = new EnumC1285t("FLOAT_LIST", 19, 19, 2, d8);
        EnumC1285t enumC1285t21 = new EnumC1285t("INT64_LIST", 20, 20, 2, d10);
        EnumC1285t enumC1285t22 = new EnumC1285t("UINT64_LIST", 21, 21, 2, d10);
        EnumC1285t enumC1285t23 = new EnumC1285t("INT32_LIST", 22, 22, 2, d11);
        EnumC1285t enumC1285t24 = new EnumC1285t("FIXED64_LIST", 23, 23, 2, d10);
        EnumC1285t enumC1285t25 = new EnumC1285t("FIXED32_LIST", 24, 24, 2, d11);
        EnumC1285t enumC1285t26 = new EnumC1285t("BOOL_LIST", 25, 25, 2, d12);
        EnumC1285t enumC1285t27 = new EnumC1285t("STRING_LIST", 26, 26, 2, d13);
        EnumC1285t enumC1285t28 = new EnumC1285t("MESSAGE_LIST", 27, 27, 2, d14);
        EnumC1285t enumC1285t29 = new EnumC1285t("BYTES_LIST", 28, 28, 2, d15);
        EnumC1285t enumC1285t30 = new EnumC1285t("UINT32_LIST", 29, 29, 2, d11);
        EnumC1285t enumC1285t31 = new EnumC1285t("ENUM_LIST", 30, 30, 2, d16);
        EnumC1285t enumC1285t32 = new EnumC1285t("SFIXED32_LIST", 31, 31, 2, d11);
        EnumC1285t enumC1285t33 = new EnumC1285t("SFIXED64_LIST", 32, 32, 2, d10);
        EnumC1285t enumC1285t34 = new EnumC1285t("SINT32_LIST", 33, 33, 2, d11);
        EnumC1285t enumC1285t35 = new EnumC1285t("SINT64_LIST", 34, 34, 2, d10);
        EnumC1285t enumC1285t36 = new EnumC1285t("DOUBLE_LIST_PACKED", 35, 35, 3, d7);
        f21324b = enumC1285t36;
        EnumC1285t enumC1285t37 = new EnumC1285t("FLOAT_LIST_PACKED", 36, 36, 3, d8);
        EnumC1285t enumC1285t38 = new EnumC1285t("INT64_LIST_PACKED", 37, 37, 3, d10);
        EnumC1285t enumC1285t39 = new EnumC1285t("UINT64_LIST_PACKED", 38, 38, 3, d10);
        EnumC1285t enumC1285t40 = new EnumC1285t("INT32_LIST_PACKED", 39, 39, 3, d11);
        EnumC1285t enumC1285t41 = new EnumC1285t("FIXED64_LIST_PACKED", 40, 40, 3, d10);
        EnumC1285t enumC1285t42 = new EnumC1285t("FIXED32_LIST_PACKED", 41, 41, 3, d11);
        EnumC1285t enumC1285t43 = new EnumC1285t("BOOL_LIST_PACKED", 42, 42, 3, d12);
        EnumC1285t enumC1285t44 = new EnumC1285t("UINT32_LIST_PACKED", 43, 43, 3, d11);
        EnumC1285t enumC1285t45 = new EnumC1285t("ENUM_LIST_PACKED", 44, 44, 3, d16);
        EnumC1285t enumC1285t46 = new EnumC1285t("SFIXED32_LIST_PACKED", 45, 45, 3, d11);
        EnumC1285t enumC1285t47 = new EnumC1285t("SFIXED64_LIST_PACKED", 46, 46, 3, d10);
        EnumC1285t enumC1285t48 = new EnumC1285t("SINT32_LIST_PACKED", 47, 47, 3, d11);
        EnumC1285t enumC1285t49 = new EnumC1285t("SINT64_LIST_PACKED", 48, 48, 3, d10);
        f21325c = enumC1285t49;
        f21327e = new EnumC1285t[]{enumC1285t, enumC1285t2, enumC1285t3, enumC1285t4, enumC1285t5, enumC1285t6, enumC1285t7, enumC1285t8, enumC1285t9, enumC1285t10, enumC1285t11, enumC1285t12, enumC1285t13, enumC1285t14, enumC1285t15, enumC1285t16, enumC1285t17, enumC1285t18, enumC1285t19, enumC1285t20, enumC1285t21, enumC1285t22, enumC1285t23, enumC1285t24, enumC1285t25, enumC1285t26, enumC1285t27, enumC1285t28, enumC1285t29, enumC1285t30, enumC1285t31, enumC1285t32, enumC1285t33, enumC1285t34, enumC1285t35, enumC1285t36, enumC1285t37, enumC1285t38, enumC1285t39, enumC1285t40, enumC1285t41, enumC1285t42, enumC1285t43, enumC1285t44, enumC1285t45, enumC1285t46, enumC1285t47, enumC1285t48, enumC1285t49, new EnumC1285t("GROUP_LIST", 49, 49, 2, d14), new EnumC1285t("MAP", 50, 50, 4, D.f21203a)};
        EnumC1285t[] values = values();
        f21326d = new EnumC1285t[values.length];
        for (EnumC1285t enumC1285t50 : values) {
            f21326d[enumC1285t50.f21328a] = enumC1285t50;
        }
    }

    public EnumC1285t(String str, int i10, int i11, int i12, D d7) {
        this.f21328a = i11;
        int d8 = AbstractC3328c.d(i12);
        if (d8 == 1) {
            d7.getClass();
        } else if (d8 == 3) {
            d7.getClass();
        }
        if (i12 == 1) {
            d7.ordinal();
        }
    }

    public static EnumC1285t valueOf(String str) {
        return (EnumC1285t) Enum.valueOf(EnumC1285t.class, str);
    }

    public static EnumC1285t[] values() {
        return (EnumC1285t[]) f21327e.clone();
    }
}

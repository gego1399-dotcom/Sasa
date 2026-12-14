package com.google.android.gms.internal.measurement;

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
/* renamed from: com.google.android.gms.internal.measurement.h1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC2186h1 {

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC2186h1 f30227c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC2186h1 f30228d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC2186h1 f30229e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC2186h1[] f30230f;

    /* renamed from: a, reason: collision with root package name */
    public final EnumC2196i1 f30231a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30232b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2186h1 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2186h1 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2186h1 EF0;

    static {
        EnumC2186h1 enumC2186h1 = new EnumC2186h1("DOUBLE", 0, EnumC2196i1.f30242d, 1);
        EnumC2186h1 enumC2186h12 = new EnumC2186h1("FLOAT", 1, EnumC2196i1.f30241c, 5);
        EnumC2196i1 enumC2196i1 = EnumC2196i1.f30240b;
        EnumC2186h1 enumC2186h13 = new EnumC2186h1("INT64", 2, enumC2196i1, 0);
        EnumC2186h1 enumC2186h14 = new EnumC2186h1("UINT64", 3, enumC2196i1, 0);
        EnumC2196i1 enumC2196i12 = EnumC2196i1.f30239a;
        EnumC2186h1 enumC2186h15 = new EnumC2186h1("INT32", 4, enumC2196i12, 0);
        EnumC2186h1 enumC2186h16 = new EnumC2186h1("FIXED64", 5, enumC2196i1, 1);
        EnumC2186h1 enumC2186h17 = new EnumC2186h1("FIXED32", 6, enumC2196i12, 5);
        EnumC2186h1 enumC2186h18 = new EnumC2186h1("BOOL", 7, EnumC2196i1.f30243e, 0);
        EnumC2186h1 enumC2186h19 = new EnumC2186h1("STRING", 8, EnumC2196i1.f30244f, 2);
        f30227c = enumC2186h19;
        EnumC2196i1 enumC2196i13 = EnumC2196i1.f30247i;
        EnumC2186h1 enumC2186h110 = new EnumC2186h1("GROUP", 9, enumC2196i13, 3);
        f30228d = enumC2186h110;
        EnumC2186h1 enumC2186h111 = new EnumC2186h1("MESSAGE", 10, enumC2196i13, 2);
        f30229e = enumC2186h111;
        f30230f = new EnumC2186h1[]{enumC2186h1, enumC2186h12, enumC2186h13, enumC2186h14, enumC2186h15, enumC2186h16, enumC2186h17, enumC2186h18, enumC2186h19, enumC2186h110, enumC2186h111, new EnumC2186h1("BYTES", 11, EnumC2196i1.f30245g, 2), new EnumC2186h1("UINT32", 12, enumC2196i12, 0), new EnumC2186h1("ENUM", 13, EnumC2196i1.f30246h, 0), new EnumC2186h1("SFIXED32", 14, enumC2196i12, 5), new EnumC2186h1("SFIXED64", 15, enumC2196i1, 1), new EnumC2186h1("SINT32", 16, enumC2196i12, 0), new EnumC2186h1("SINT64", 17, enumC2196i1, 0)};
    }

    public EnumC2186h1(String str, int i10, EnumC2196i1 enumC2196i1, int i11) {
        this.f30231a = enumC2196i1;
        this.f30232b = i11;
    }

    public static EnumC2186h1[] values() {
        return (EnumC2186h1[]) f30230f.clone();
    }

    public final EnumC2196i1 a() {
        return this.f30231a;
    }

    public final int b() {
        return this.f30232b;
    }
}

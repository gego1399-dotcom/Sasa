package ib;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ib.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3718H {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f47018a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC3718H[] f47019b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3718H EF1;

    static {
        EnumC3718H enumC3718H = new EnumC3718H("UNKNOWN_MOBILE_SUBTYPE", 0);
        EnumC3718H enumC3718H2 = new EnumC3718H("GPRS", 1);
        EnumC3718H enumC3718H3 = new EnumC3718H("EDGE", 2);
        EnumC3718H enumC3718H4 = new EnumC3718H("UMTS", 3);
        EnumC3718H enumC3718H5 = new EnumC3718H("CDMA", 4);
        EnumC3718H enumC3718H6 = new EnumC3718H("EVDO_0", 5);
        EnumC3718H enumC3718H7 = new EnumC3718H("EVDO_A", 6);
        EnumC3718H enumC3718H8 = new EnumC3718H("RTT", 7);
        EnumC3718H enumC3718H9 = new EnumC3718H("HSDPA", 8);
        EnumC3718H enumC3718H10 = new EnumC3718H("HSUPA", 9);
        EnumC3718H enumC3718H11 = new EnumC3718H("HSPA", 10);
        EnumC3718H enumC3718H12 = new EnumC3718H("IDEN", 11);
        EnumC3718H enumC3718H13 = new EnumC3718H("EVDO_B", 12);
        EnumC3718H enumC3718H14 = new EnumC3718H("LTE", 13);
        EnumC3718H enumC3718H15 = new EnumC3718H("EHRPD", 14);
        EnumC3718H enumC3718H16 = new EnumC3718H("HSPAP", 15);
        EnumC3718H enumC3718H17 = new EnumC3718H("GSM", 16);
        EnumC3718H enumC3718H18 = new EnumC3718H("TD_SCDMA", 17);
        EnumC3718H enumC3718H19 = new EnumC3718H("IWLAN", 18);
        EnumC3718H enumC3718H20 = new EnumC3718H("LTE_CA", 19);
        f47019b = new EnumC3718H[]{enumC3718H, enumC3718H2, enumC3718H3, enumC3718H4, enumC3718H5, enumC3718H6, enumC3718H7, enumC3718H8, enumC3718H9, enumC3718H10, enumC3718H11, enumC3718H12, enumC3718H13, enumC3718H14, enumC3718H15, enumC3718H16, enumC3718H17, enumC3718H18, enumC3718H19, enumC3718H20, new EnumC3718H("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        f47018a = sparseArray;
        sparseArray.put(0, enumC3718H);
        sparseArray.put(1, enumC3718H2);
        sparseArray.put(2, enumC3718H3);
        sparseArray.put(3, enumC3718H4);
        sparseArray.put(4, enumC3718H5);
        sparseArray.put(5, enumC3718H6);
        sparseArray.put(6, enumC3718H7);
        sparseArray.put(7, enumC3718H8);
        sparseArray.put(8, enumC3718H9);
        sparseArray.put(9, enumC3718H10);
        sparseArray.put(10, enumC3718H11);
        sparseArray.put(11, enumC3718H12);
        sparseArray.put(12, enumC3718H13);
        sparseArray.put(13, enumC3718H14);
        sparseArray.put(14, enumC3718H15);
        sparseArray.put(15, enumC3718H16);
        sparseArray.put(16, enumC3718H17);
        sparseArray.put(17, enumC3718H18);
        sparseArray.put(18, enumC3718H19);
        sparseArray.put(19, enumC3718H20);
    }

    public static EnumC3718H valueOf(String str) {
        return (EnumC3718H) Enum.valueOf(EnumC3718H.class, str);
    }

    public static EnumC3718H[] values() {
        return (EnumC3718H[]) f47019b.clone();
    }
}

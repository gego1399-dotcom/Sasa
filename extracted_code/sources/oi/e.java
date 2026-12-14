package Oi;

import L6.E;
import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final E f11464a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ e[] f11465b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Dj.b f11466c;

    static {
        e[] eVarArr = {new e("JANUARY", 0), new e("FEBRUARY", 1), new e("MARCH", 2), new e("APRIL", 3), new e("MAY", 4), new e("JUNE", 5), new e("JULY", 6), new e("AUGUST", 7), new e("SEPTEMBER", 8), new e("OCTOBER", 9), new e("NOVEMBER", 10), new e("DECEMBER", 11)};
        f11465b = eVarArr;
        f11466c = y.P(eVarArr);
        f11464a = new E(9);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f11465b.clone();
    }
}

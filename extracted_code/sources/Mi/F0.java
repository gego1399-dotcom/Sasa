package mi;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class F0 {

    /* renamed from: b, reason: collision with root package name */
    public static final ie.i f51925b;

    /* renamed from: c, reason: collision with root package name */
    public static final F0 f51926c;

    /* renamed from: d, reason: collision with root package name */
    public static final F0 f51927d;

    /* renamed from: e, reason: collision with root package name */
    public static final F0 f51928e;

    /* renamed from: f, reason: collision with root package name */
    public static final F0 f51929f;

    /* renamed from: g, reason: collision with root package name */
    public static final F0 f51930g;

    /* renamed from: h, reason: collision with root package name */
    public static final F0 f51931h;

    /* renamed from: i, reason: collision with root package name */
    public static final F0 f51932i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ F0[] f51933j;

    /* renamed from: a, reason: collision with root package name */
    public final int f51934a;

    static {
        F0 f02 = new F0("DATE_INVALID", 0, 0);
        f51926c = f02;
        F0 f03 = new F0("EXPIRED", 1, 1);
        f51927d = f03;
        F0 f04 = new F0("ID_MISMATCH", 2, 2);
        f51928e = f04;
        F0 f05 = new F0("INVALID", 3, 3);
        f51929f = f05;
        F0 f06 = new F0("NOT_YET_VALID", 4, 4);
        f51930g = f06;
        F0 f07 = new F0("UNTRUSTED", 5, 5);
        f51931h = f07;
        F0 f08 = new F0(GrsBaseInfo.CountryCodeSource.UNKNOWN, 6, 6);
        f51932i = f08;
        F0[] f0Arr = {f02, f03, f04, f05, f06, f07, f08};
        f51933j = f0Arr;
        P4.y.P(f0Arr);
        f51925b = new ie.i(26);
    }

    public F0(String str, int i10, int i11) {
        this.f51934a = i11;
    }

    public static F0 valueOf(String str) {
        return (F0) Enum.valueOf(F0.class, str);
    }

    public static F0[] values() {
        return (F0[]) f51933j.clone();
    }

    public final int a() {
        return this.f51934a;
    }
}

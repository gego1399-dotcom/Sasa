package ug;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class C {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55513b;

    /* renamed from: c, reason: collision with root package name */
    public static final C f55514c;

    /* renamed from: d, reason: collision with root package name */
    public static final C f55515d;

    /* renamed from: e, reason: collision with root package name */
    public static final C f55516e;

    /* renamed from: f, reason: collision with root package name */
    public static final C f55517f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ C[] f55518g;

    /* renamed from: a, reason: collision with root package name */
    public final int f55519a;

    static {
        C c2 = new C(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        C c4 = new C("READY", 1, 1);
        f55514c = c4;
        C c10 = new C("BLUETOOTH_OFF", 2, 2);
        f55515d = c10;
        C c11 = new C("UNAUTHORIZED", 3, 3);
        f55516e = c11;
        C c12 = new C("UNSUPPORTED", 4, 4);
        f55517f = c12;
        C[] cArr = {c2, c4, c10, c11, c12};
        f55518g = cArr;
        P4.y.P(cArr);
        f55513b = new tj.c(14);
    }

    public C(String str, int i10, int i11) {
        this.f55519a = i11;
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) f55518g.clone();
    }

    public final int a() {
        return this.f55519a;
    }
}

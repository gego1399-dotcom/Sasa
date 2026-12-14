package ug;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4936h {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55660b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4936h f55661c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4936h f55662d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4936h f55663e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC4936h f55664f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC4936h[] f55665g;

    /* renamed from: a, reason: collision with root package name */
    public final int f55666a;

    static {
        EnumC4936h enumC4936h = new EnumC4936h(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        f55661c = enumC4936h;
        EnumC4936h enumC4936h2 = new EnumC4936h("RESETTING", 1, 1);
        f55662d = enumC4936h2;
        EnumC4936h enumC4936h3 = new EnumC4936h("UNSUPPORTED", 2, 2);
        EnumC4936h enumC4936h4 = new EnumC4936h("UNAUTHORIZED", 3, 3);
        EnumC4936h enumC4936h5 = new EnumC4936h("POWERED_OFF", 4, 4);
        f55663e = enumC4936h5;
        EnumC4936h enumC4936h6 = new EnumC4936h("POWERED_ON", 5, 5);
        f55664f = enumC4936h6;
        EnumC4936h[] enumC4936hArr = {enumC4936h, enumC4936h2, enumC4936h3, enumC4936h4, enumC4936h5, enumC4936h6};
        f55665g = enumC4936hArr;
        P4.y.P(enumC4936hArr);
        f55660b = new tj.c(6);
    }

    public EnumC4936h(String str, int i10, int i11) {
        this.f55666a = i11;
    }

    public static EnumC4936h valueOf(String str) {
        return (EnumC4936h) Enum.valueOf(EnumC4936h.class, str);
    }

    public static EnumC4936h[] values() {
        return (EnumC4936h[]) f55665g.clone();
    }

    public final int a() {
        return this.f55666a;
    }
}

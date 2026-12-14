package u9;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u9.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC4916c {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4916c f55433b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4916c f55434c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4916c f55435d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC4916c[] f55436e;

    /* renamed from: a, reason: collision with root package name */
    public final String f55437a;

    static {
        EnumC4916c enumC4916c = new EnumC4916c("PAGE_LOAD", 0, "page_load_error");
        f55433b = enumC4916c;
        EnumC4916c enumC4916c2 = new EnumC4916c("HTTP", 1, "http_error");
        f55434c = enumC4916c2;
        EnumC4916c enumC4916c3 = new EnumC4916c("SSL", 2, "ssl_error");
        f55435d = enumC4916c3;
        EnumC4916c[] enumC4916cArr = {enumC4916c, enumC4916c2, enumC4916c3};
        f55436e = enumC4916cArr;
        y.P(enumC4916cArr);
    }

    public EnumC4916c(String str, int i10, String str2) {
        this.f55437a = str2;
    }

    public static EnumC4916c valueOf(String str) {
        return (EnumC4916c) Enum.valueOf(EnumC4916c.class, str);
    }

    public static EnumC4916c[] values() {
        return (EnumC4916c[]) f55436e.clone();
    }
}

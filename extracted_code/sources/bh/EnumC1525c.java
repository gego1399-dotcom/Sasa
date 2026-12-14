package bh;

import P4.y;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bh.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1525c {

    /* renamed from: b, reason: collision with root package name */
    public static final io.sentry.hints.j f23129b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1525c f23130c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1525c f23131d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1525c f23132e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1525c f23133f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC1525c[] f23134g;

    /* renamed from: a, reason: collision with root package name */
    public final int f23135a;

    static {
        EnumC1525c enumC1525c = new EnumC1525c("HIGH", 0, 0);
        f23130c = enumC1525c;
        EnumC1525c enumC1525c2 = new EnumC1525c("MIDDLE", 1, 1);
        f23131d = enumC1525c2;
        EnumC1525c enumC1525c3 = new EnumC1525c("LOW", 2, 2);
        f23132e = enumC1525c3;
        EnumC1525c enumC1525c4 = new EnumC1525c("IOSSIMULATOR", 3, 3);
        EnumC1525c enumC1525c5 = new EnumC1525c(GrsBaseInfo.CountryCodeSource.UNKNOWN, 4, 4);
        f23133f = enumC1525c5;
        EnumC1525c[] enumC1525cArr = {enumC1525c, enumC1525c2, enumC1525c3, enumC1525c4, enumC1525c5};
        f23134g = enumC1525cArr;
        y.P(enumC1525cArr);
        f23129b = new io.sentry.hints.j(10);
    }

    public EnumC1525c(String str, int i10, int i11) {
        this.f23135a = i11;
    }

    public static EnumC1525c valueOf(String str) {
        return (EnumC1525c) Enum.valueOf(EnumC1525c.class, str);
    }

    public static EnumC1525c[] values() {
        return (EnumC1525c[]) f23134g.clone();
    }
}

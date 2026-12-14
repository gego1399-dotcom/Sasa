package t4;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: t4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4852c {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC4852c f55102a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4852c f55103b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4852c f55104c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4852c f55105d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4852c f55106e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC4852c[] f55107f;

    static {
        EnumC4852c enumC4852c = new EnumC4852c("END", 0);
        f55102a = enumC4852c;
        EnumC4852c enumC4852c2 = new EnumC4852c("ROLLBACK", 1);
        f55103b = enumC4852c2;
        EnumC4852c enumC4852c3 = new EnumC4852c("BEGIN_EXCLUSIVE", 2);
        f55104c = enumC4852c3;
        EnumC4852c enumC4852c4 = new EnumC4852c("BEGIN_IMMEDIATE", 3);
        f55105d = enumC4852c4;
        EnumC4852c enumC4852c5 = new EnumC4852c("BEGIN_DEFERRED", 4);
        f55106e = enumC4852c5;
        EnumC4852c[] enumC4852cArr = {enumC4852c, enumC4852c2, enumC4852c3, enumC4852c4, enumC4852c5};
        f55107f = enumC4852cArr;
        y.P(enumC4852cArr);
    }

    public static EnumC4852c valueOf(String str) {
        return (EnumC4852c) Enum.valueOf(EnumC4852c.class, str);
    }

    public static EnumC4852c[] values() {
        return (EnumC4852c[]) f55107f.clone();
    }
}

package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4930c {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55626b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4930c[] f55627c;

    /* renamed from: a, reason: collision with root package name */
    public final int f55628a;

    static {
        EnumC4930c[] enumC4930cArr = {new EnumC4930c("ALL_MATCHES", 0, 0), new EnumC4930c("FIRST_MATCH", 1, 1), new EnumC4930c("MATCH_LOST", 2, 2), new EnumC4930c("ALL_MATCHES_AUTO_BATCH", 3, 3)};
        f55627c = enumC4930cArr;
        P4.y.P(enumC4930cArr);
        f55626b = new tj.c(2);
    }

    public EnumC4930c(String str, int i10, int i11) {
        this.f55628a = i11;
    }

    public static EnumC4930c valueOf(String str) {
        return (EnumC4930c) Enum.valueOf(EnumC4930c.class, str);
    }

    public static EnumC4930c[] values() {
        return (EnumC4930c[]) f55627c.clone();
    }

    public final int a() {
        return this.f55628a;
    }
}

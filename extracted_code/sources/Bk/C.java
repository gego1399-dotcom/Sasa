package Bk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public static final C f2081a;

    /* renamed from: b, reason: collision with root package name */
    public static final C f2082b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C[] f2083c;

    static {
        C c2 = new C("RENDER_OVERRIDE", 0);
        f2081a = c2;
        C c4 = new C("RENDER_OPEN", 1);
        f2082b = c4;
        f2083c = new C[]{c2, c4, new C("RENDER_OPEN_OVERRIDE", 2)};
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) f2083c.clone();
    }
}

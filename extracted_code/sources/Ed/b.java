package Ed;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f4233a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f4234b;

    /* renamed from: c, reason: collision with root package name */
    public static final b f4235c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f4236d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b[] f4237e;

    static {
        b bVar = new b("AD_STORAGE", 0);
        f4233a = bVar;
        b bVar2 = new b("ANALYTICS_STORAGE", 1);
        f4234b = bVar2;
        b bVar3 = new b("AD_USER_DATA", 2);
        f4235c = bVar3;
        b bVar4 = new b("AD_PERSONALIZATION", 3);
        f4236d = bVar4;
        f4237e = new b[]{bVar, bVar2, bVar3, bVar4};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f4237e.clone();
    }
}

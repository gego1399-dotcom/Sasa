package Kf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f9202a;

    /* renamed from: b, reason: collision with root package name */
    public static final g f9203b;

    /* renamed from: c, reason: collision with root package name */
    public static final g f9204c;

    /* renamed from: d, reason: collision with root package name */
    public static final g f9205d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ g[] f9206e;

    static {
        g gVar = new g("VIDEO_CONTROLS", 0);
        f9202a = gVar;
        g gVar2 = new g("CLOSE_AD", 1);
        f9203b = gVar2;
        g gVar3 = new g("NOT_VISIBLE", 2);
        f9204c = gVar3;
        g gVar4 = new g("OTHER", 3);
        f9205d = gVar4;
        f9206e = new g[]{gVar, gVar2, gVar3, gVar4};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f9206e.clone();
    }
}

package nf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f53034a;

    /* renamed from: b, reason: collision with root package name */
    public static final g f53035b;

    /* renamed from: c, reason: collision with root package name */
    public static final g f53036c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g[] f53037d;

    static {
        g gVar = new g("FORCE_NONE", 0);
        f53034a = gVar;
        g gVar2 = new g("FORCE_SQUARE", 1);
        f53035b = gVar2;
        g gVar3 = new g("FORCE_RECTANGLE", 2);
        f53036c = gVar3;
        f53037d = new g[]{gVar, gVar2, gVar3};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f53037d.clone();
    }
}

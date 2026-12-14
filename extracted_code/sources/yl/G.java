package yl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class G {

    /* renamed from: c, reason: collision with root package name */
    public static final G f58587c;

    /* renamed from: d, reason: collision with root package name */
    public static final G f58588d;

    /* renamed from: e, reason: collision with root package name */
    public static final G f58589e;

    /* renamed from: f, reason: collision with root package name */
    public static final G f58590f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ G[] f58591g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ Dj.b f58592h;

    /* renamed from: a, reason: collision with root package name */
    public final char f58593a;

    /* renamed from: b, reason: collision with root package name */
    public final char f58594b;

    static {
        G g8 = new G("OBJ", 0, '{', '}');
        f58587c = g8;
        G g9 = new G("LIST", 1, '[', ']');
        f58588d = g9;
        G g10 = new G("MAP", 2, '{', '}');
        f58589e = g10;
        G g11 = new G("POLY_OBJ", 3, '[', ']');
        f58590f = g11;
        G[] gArr = {g8, g9, g10, g11};
        f58591g = gArr;
        f58592h = P4.y.P(gArr);
    }

    public G(String str, int i10, char c2, char c4) {
        this.f58593a = c2;
        this.f58594b = c4;
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f58591g.clone();
    }
}

package O4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f11162a;

    /* renamed from: b, reason: collision with root package name */
    public static final z f11163b;

    /* renamed from: c, reason: collision with root package name */
    public static final z f11164c;

    /* renamed from: d, reason: collision with root package name */
    public static final z f11165d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f11166e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f11167f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f11168g;

    static {
        z zVar = new z("NOT_REQUIRED", 0);
        f11162a = zVar;
        z zVar2 = new z("CONNECTED", 1);
        f11163b = zVar2;
        z zVar3 = new z("UNMETERED", 2);
        f11164c = zVar3;
        z zVar4 = new z("NOT_ROAMING", 3);
        f11165d = zVar4;
        z zVar5 = new z("METERED", 4);
        f11166e = zVar5;
        z zVar6 = new z("TEMPORARILY_UNMETERED", 5);
        f11167f = zVar6;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4, zVar5, zVar6};
        f11168g = zVarArr;
        P4.y.P(zVarArr);
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f11168g.clone();
    }
}

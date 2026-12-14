package Jm;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f8642a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ g[] f8643b;

    static {
        g gVar = new g("MEDIA_PLAYER", 0);
        f8642a = gVar;
        g[] gVarArr = {gVar, new g("LOW_LATENCY", 1)};
        f8643b = gVarArr;
        y.P(gVarArr);
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f8643b.clone();
    }
}

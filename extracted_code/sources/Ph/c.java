package ph;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f53989b;

    /* renamed from: c, reason: collision with root package name */
    public static final c f53990c;

    /* renamed from: d, reason: collision with root package name */
    public static final c f53991d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f53992e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f53993f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f53994g;

    /* renamed from: a, reason: collision with root package name */
    public final int f53995a;

    static {
        c cVar = new c("MIN", 0, 32000);
        f53989b = cVar;
        c cVar2 = new c("LOW", 1, 64000);
        f53990c = cVar2;
        c cVar3 = new c("MEDIUM", 2, 96000);
        f53991d = cVar3;
        c cVar4 = new c("HIGH", 3, 128000);
        f53992e = cVar4;
        c cVar5 = new c("MAX", 4, 192000);
        f53993f = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        f53994g = cVarArr;
        y.P(cVarArr);
    }

    public c(String str, int i10, int i11) {
        this.f53995a = i11;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f53994g.clone();
    }
}

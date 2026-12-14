package W9;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f17841a;

    /* renamed from: b, reason: collision with root package name */
    public static final n f17842b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ n[] f17843c;

    static {
        n nVar = new n("Rectangle", 0);
        f17841a = nVar;
        n nVar2 = new n("Circle", 1);
        n nVar3 = new n("RoundCorner", 2);
        f17842b = nVar3;
        n[] nVarArr = {nVar, nVar2, nVar3, new n("CutCorner", 3), new n("None", 4)};
        f17843c = nVarArr;
        y.P(nVarArr);
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f17843c.clone();
    }
}

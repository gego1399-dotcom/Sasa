package Rj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f14580a;

    /* renamed from: b, reason: collision with root package name */
    public static final n f14581b;

    /* renamed from: c, reason: collision with root package name */
    public static final n f14582c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ n[] f14583d;

    static {
        n nVar = new n("INSTANCE", 0);
        f14580a = nVar;
        n nVar2 = new n("CONTEXT", 1);
        n nVar3 = new n("EXTENSION_RECEIVER", 2);
        f14581b = nVar3;
        n nVar4 = new n("VALUE", 3);
        f14582c = nVar4;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4};
        f14583d = nVarArr;
        P4.y.P(nVarArr);
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f14583d.clone();
    }
}

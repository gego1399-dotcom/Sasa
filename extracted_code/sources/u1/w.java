package u1;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f55376a;

    /* renamed from: b, reason: collision with root package name */
    public static final w f55377b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ w[] f55378c;

    static {
        w wVar = new w("Inherit", 0);
        f55376a = wVar;
        w wVar2 = new w("SecureOn", 1);
        f55377b = wVar2;
        w[] wVarArr = {wVar, wVar2, new w("SecureOff", 2)};
        f55378c = wVarArr;
        y.P(wVarArr);
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f55378c.clone();
    }
}

package G9;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f5692a;

    /* renamed from: b, reason: collision with root package name */
    public static final d f5693b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ d[] f5694c;

    static {
        d dVar = new d("CHALLENGE", 0);
        f5692a = dVar;
        d dVar2 = new d("OTP", 1);
        f5693b = dVar2;
        d[] dVarArr = {dVar, dVar2};
        f5694c = dVarArr;
        y.P(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f5694c.clone();
    }
}

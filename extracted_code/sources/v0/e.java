package v0;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f56572a;

    /* renamed from: b, reason: collision with root package name */
    public static final e f56573b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ e[] f56574c;

    static {
        e eVar = new e("VIEW_APPEAR", 0);
        f56572a = eVar;
        e eVar2 = new e("VIEW_DISAPPEAR", 1);
        f56573b = eVar2;
        e[] eVarArr = {eVar, eVar2};
        f56574c = eVarArr;
        y.P(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f56574c.clone();
    }
}

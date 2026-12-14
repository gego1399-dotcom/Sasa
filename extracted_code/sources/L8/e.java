package l8;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ e[] f51346b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Dj.b f51347c;

    /* renamed from: a, reason: collision with root package name */
    public final String f51348a;

    static {
        e[] eVarArr = {new e("ActionRequired", 0, "Action Required"), new e("Approved", 1, "Approved"), new e("Declined", 2, "Declined")};
        f51346b = eVarArr;
        f51347c = y.P(eVarArr);
    }

    public e(String str, int i10, String str2) {
        this.f51348a = str2;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f51346b.clone();
    }
}

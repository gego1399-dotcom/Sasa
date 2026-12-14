package ll;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f51560a;

    /* renamed from: b, reason: collision with root package name */
    public static final i f51561b;

    /* renamed from: c, reason: collision with root package name */
    public static final i f51562c;

    /* renamed from: d, reason: collision with root package name */
    public static final i f51563d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ i[] f51564e;

    static {
        i iVar = new i("SUCCESSFUL", 0);
        f51560a = iVar;
        i iVar2 = new i("REREGISTER", 1);
        f51561b = iVar2;
        i iVar3 = new i("CANCELLED", 2);
        f51562c = iVar3;
        i iVar4 = new i("ALREADY_SELECTED", 3);
        f51563d = iVar4;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4};
        f51564e = iVarArr;
        y.P(iVarArr);
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f51564e.clone();
    }
}

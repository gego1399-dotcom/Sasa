package W7;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f17693a;

    /* renamed from: b, reason: collision with root package name */
    public static final l f17694b;

    /* renamed from: c, reason: collision with root package name */
    public static final l f17695c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l[] f17696d;

    static {
        l lVar = new l("CHECKING", 0);
        f17693a = lVar;
        l lVar2 = new l("KNOWN", 1);
        f17694b = lVar2;
        l lVar3 = new l(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
        f17695c = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f17696d = lVarArr;
        P4.y.P(lVarArr);
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f17696d.clone();
    }
}

package dh;

import P4.y;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f42630a;

    /* renamed from: b, reason: collision with root package name */
    public static final g f42631b;

    /* renamed from: c, reason: collision with root package name */
    public static final g f42632c;

    /* renamed from: d, reason: collision with root package name */
    public static final g f42633d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ g[] f42634e;

    static {
        g gVar = new g("LOW", 0);
        f42630a = gVar;
        g gVar2 = new g("MID", 1);
        f42631b = gVar2;
        g gVar3 = new g("HIGH", 2);
        f42632c = gVar3;
        g gVar4 = new g(GrsBaseInfo.CountryCodeSource.UNKNOWN, 3);
        f42633d = gVar4;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4};
        f42634e = gVarArr;
        y.P(gVarArr);
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f42634e.clone();
    }
}

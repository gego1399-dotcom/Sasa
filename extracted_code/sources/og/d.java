package Og;

import P4.y;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f11445a;

    /* renamed from: b, reason: collision with root package name */
    public static final d f11446b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f11447c;

    /* renamed from: d, reason: collision with root package name */
    public static final d f11448d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f11449e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f11450f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f11451g;

    static {
        d dVar = new d("INITIALIZED", 0);
        f11445a = dVar;
        d dVar2 = new d("INITIATED", 1);
        f11446b = dVar2;
        d dVar3 = new d("SUCCESS", 2);
        f11447c = dVar3;
        d dVar4 = new d("FAILED", 3);
        f11448d = dVar4;
        d dVar5 = new d("CANCELLED", 4);
        f11449e = dVar5;
        d dVar6 = new d(GrsBaseInfo.CountryCodeSource.UNKNOWN, 5);
        f11450f = dVar6;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
        f11451g = dVarArr;
        y.P(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f11451g.clone();
    }
}

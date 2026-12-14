package ji;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class p {

    /* renamed from: b, reason: collision with root package name */
    public static final ie.i f50126b;

    /* renamed from: c, reason: collision with root package name */
    public static final p f50127c;

    /* renamed from: d, reason: collision with root package name */
    public static final p f50128d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f50129e;

    /* renamed from: f, reason: collision with root package name */
    public static final p f50130f;

    /* renamed from: g, reason: collision with root package name */
    public static final p f50131g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p[] f50132h;

    /* renamed from: a, reason: collision with root package name */
    public final int f50133a;

    static {
        p pVar = new p("IDLE", 0, 0);
        f50127c = pVar;
        p pVar2 = new p("BUFFERING", 1, 1);
        f50128d = pVar2;
        p pVar3 = new p("READY", 2, 2);
        f50129e = pVar3;
        p pVar4 = new p("ENDED", 3, 3);
        f50130f = pVar4;
        p pVar5 = new p(GrsBaseInfo.CountryCodeSource.UNKNOWN, 4, 4);
        f50131g = pVar5;
        p[] pVarArr = {pVar, pVar2, pVar3, pVar4, pVar5};
        f50132h = pVarArr;
        P4.y.P(pVarArr);
        f50126b = new ie.i(8);
    }

    public p(String str, int i10, int i11) {
        this.f50133a = i11;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f50132h.clone();
    }

    public final int a() {
        return this.f50133a;
    }
}

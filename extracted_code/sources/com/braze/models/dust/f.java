package com.braze.models.dust;

import P4.y;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f24825a;

    /* renamed from: b, reason: collision with root package name */
    public static final f f24826b;

    /* renamed from: c, reason: collision with root package name */
    public static final f f24827c;

    /* renamed from: d, reason: collision with root package name */
    public static final f f24828d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f24829e;

    static {
        f fVar = new f(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, "");
        f24825a = fVar;
        f fVar2 = new f("CONTENT_CARD_REFRESH", 1, "ccr");
        f24826b = fVar2;
        f fVar3 = new f("TIME_TO_LIVE", 2, RemoteMessageConst.TTL);
        f24827c = fVar3;
        f fVar4 = new f("DISCONNECT_AND_RETRY", 3, "ddr");
        f24828d = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f24829e = fVarArr;
        y.P(fVarArr);
    }

    public f(String str, int i10, String str2) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f24829e.clone();
    }
}

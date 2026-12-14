package com.checkout.risk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class z {

    /* renamed from: b, reason: collision with root package name */
    public static final z f26641b;

    /* renamed from: c, reason: collision with root package name */
    public static final z f26642c;

    /* renamed from: d, reason: collision with root package name */
    public static final z f26643d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f26644e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f26645f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f26646g;

    /* renamed from: a, reason: collision with root package name */
    public final String f26647a;

    static {
        z zVar = new z("PUBLISH_DISABLED", 0, "riskDataPublishDisabled");
        f26641b = zVar;
        z zVar2 = new z("PUBLISHED", 1, "riskDataPublished");
        f26642c = zVar2;
        z zVar3 = new z("PUBLISH_FAILURE", 2, "riskDataPublishFailure");
        f26643d = zVar3;
        z zVar4 = new z("COLLECTED", 3, "riskDataCollected");
        f26644e = zVar4;
        z zVar5 = new z("LOAD_FAILURE", 4, "riskLoadFailure");
        f26645f = zVar5;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4, zVar5};
        f26646g = zVarArr;
        P4.y.P(zVarArr);
    }

    public z(String str, int i10, String str2) {
        this.f26647a = str2;
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f26646g.clone();
    }
}

package com.braze.configuration;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static final d f24361b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f24362c;

    /* renamed from: d, reason: collision with root package name */
    public static final d f24363d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f24364e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f24365f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f24366g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d[] f24367h;

    /* renamed from: a, reason: collision with root package name */
    public final String f24368a;

    static {
        d dVar = new d("INTEGER", 0, "integer");
        f24361b = dVar;
        d dVar2 = new d("COLOR", 1, "color");
        f24362c = dVar2;
        d dVar3 = new d("BOOLEAN", 2, "bool");
        f24363d = dVar3;
        d dVar4 = new d("STRING", 3, "string");
        f24364e = dVar4;
        d dVar5 = new d("DRAWABLE_IDENTIFIER", 4, "drawable");
        f24365f = dVar5;
        d dVar6 = new d("STRING_ARRAY", 5, "array");
        f24366g = dVar6;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
        f24367h = dVarArr;
        y.P(dVarArr);
    }

    public d(String str, int i10, String str2) {
        this.f24368a = str2;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f24367h.clone();
    }
}

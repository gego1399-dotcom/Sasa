package com.braze.enums;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f24448a;

    /* renamed from: b, reason: collision with root package name */
    public static final e f24449b;

    /* renamed from: c, reason: collision with root package name */
    public static final e f24450c;

    /* renamed from: d, reason: collision with root package name */
    public static final e f24451d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f24452e;

    static {
        e eVar = new e("NONE", 0);
        f24448a = eVar;
        e eVar2 = new e("BAD", 1);
        f24449b = eVar2;
        e eVar3 = new e("GOOD", 2);
        f24450c = eVar3;
        e eVar4 = new e("GREAT", 3);
        f24451d = eVar4;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4};
        f24452e = eVarArr;
        y.P(eVarArr);
    }

    public e(String str, int i10) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f24452e.clone();
    }
}

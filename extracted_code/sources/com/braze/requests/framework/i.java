package com.braze.requests.framework;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f25051a;

    /* renamed from: b, reason: collision with root package name */
    public static final i f25052b;

    /* renamed from: c, reason: collision with root package name */
    public static final i f25053c;

    /* renamed from: d, reason: collision with root package name */
    public static final i f25054d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f25055e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i[] f25056f;

    static {
        i iVar = new i("PENDING_START", 0);
        f25051a = iVar;
        i iVar2 = new i("PENDING_RETRY", 1);
        f25052b = iVar2;
        i iVar3 = new i("IN_FLIGHT", 2);
        f25053c = iVar3;
        i iVar4 = new i("BATCHED", 3);
        f25054d = iVar4;
        i iVar5 = new i("COMPLETE", 4);
        f25055e = iVar5;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5};
        f25056f = iVarArr;
        y.P(iVarArr);
    }

    public i(String str, int i10) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f25056f.clone();
    }

    public final boolean a() {
        return this == f25051a || this == f25052b;
    }
}

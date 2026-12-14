package com.braze.triggers.enums;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f25407a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f25408b;

    /* renamed from: c, reason: collision with root package name */
    public static final b f25409c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f25410d;

    static {
        b bVar = new b("ZIP", 0);
        f25407a = bVar;
        b bVar2 = new b("IMAGE", 1);
        f25408b = bVar2;
        b bVar3 = new b("FILE", 2);
        f25409c = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f25410d = bVarArr;
        y.P(bVarArr);
    }

    public b(String str, int i10) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f25410d.clone();
    }
}

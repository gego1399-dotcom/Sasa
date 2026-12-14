package com.braze.events.internal.dispatchmanager;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f24504a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f24505b;

    /* renamed from: c, reason: collision with root package name */
    public static final b f24506c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f24507d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b[] f24508e;

    static {
        b bVar = new b("ADD_PENDING_BRAZE_EVENT", 0);
        f24504a = bVar;
        b bVar2 = new b("ADD_BRAZE_EVENTS", 1);
        f24505b = bVar2;
        b bVar3 = new b("FLUSH_PENDING_BRAZE_EVENTS", 2);
        f24506c = bVar3;
        b bVar4 = new b("ADD_REQUEST", 3);
        f24507d = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f24508e = bVarArr;
        y.P(bVarArr);
    }

    public b(String str, int i10) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f24508e.clone();
    }
}

package com.bumptech.glide;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f25502a;

    /* renamed from: b, reason: collision with root package name */
    public static final f f25503b;

    /* renamed from: c, reason: collision with root package name */
    public static final f f25504c;

    /* renamed from: d, reason: collision with root package name */
    public static final f f25505d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f25506e;

    static {
        f fVar = new f("IMMEDIATE", 0);
        f25502a = fVar;
        f fVar2 = new f("HIGH", 1);
        f25503b = fVar2;
        f fVar3 = new f("NORMAL", 2);
        f25504c = fVar3;
        f fVar4 = new f("LOW", 3);
        f25505d = fVar4;
        f25506e = new f[]{fVar, fVar2, fVar3, fVar4};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f25506e.clone();
    }
}

package ib;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ib.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC3711A {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC3711A f47016a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC3711A[] f47017b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3711A EF0;

    static {
        EnumC3711A enumC3711A = new EnumC3711A("NOT_SET", 0);
        EnumC3711A enumC3711A2 = new EnumC3711A("EVENT_OVERRIDE", 1);
        f47016a = enumC3711A2;
        f47017b = new EnumC3711A[]{enumC3711A, enumC3711A2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC3711A);
        sparseArray.put(5, enumC3711A2);
    }

    public static EnumC3711A valueOf(String str) {
        return (EnumC3711A) Enum.valueOf(EnumC3711A.class, str);
    }

    public static EnumC3711A[] values() {
        return (EnumC3711A[]) f47017b.clone();
    }
}

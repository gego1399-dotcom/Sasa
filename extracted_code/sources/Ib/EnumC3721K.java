package ib;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ib.K, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC3721K {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC3721K f47024a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC3721K[] f47025b;

    static {
        EnumC3721K enumC3721K = new EnumC3721K("DEFAULT", 0);
        f47024a = enumC3721K;
        EnumC3721K enumC3721K2 = new EnumC3721K("UNMETERED_ONLY", 1);
        EnumC3721K enumC3721K3 = new EnumC3721K("UNMETERED_OR_DAILY", 2);
        EnumC3721K enumC3721K4 = new EnumC3721K("FAST_IF_RADIO_AWAKE", 3);
        EnumC3721K enumC3721K5 = new EnumC3721K("NEVER", 4);
        EnumC3721K enumC3721K6 = new EnumC3721K("UNRECOGNIZED", 5);
        f47025b = new EnumC3721K[]{enumC3721K, enumC3721K2, enumC3721K3, enumC3721K4, enumC3721K5, enumC3721K6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC3721K);
        sparseArray.put(1, enumC3721K2);
        sparseArray.put(2, enumC3721K3);
        sparseArray.put(3, enumC3721K4);
        sparseArray.put(4, enumC3721K5);
        sparseArray.put(-1, enumC3721K6);
    }

    public static EnumC3721K valueOf(String str) {
        return (EnumC3721K) Enum.valueOf(EnumC3721K.class, str);
    }

    public static EnumC3721K[] values() {
        return (EnumC3721K[]) f47025b.clone();
    }
}

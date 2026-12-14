package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public enum K implements InterfaceC2265p0 {
    UNKNOWN(0),
    SHARED_PREFS(1),
    CONTENT_PROVIDER(2),
    FILE(6),
    TIKTOK(4),
    DEVICE_CONFIG(5),
    PROCESS_STABLE_CONTENT_PROVIDER(3);


    /* renamed from: a, reason: collision with root package name */
    public final int f29775a;

    K(int i10) {
        this.f29775a = i10;
    }

    public static K a(int i10) {
        switch (i10) {
            case 0:
                return UNKNOWN;
            case 1:
                return SHARED_PREFS;
            case 2:
                return CONTENT_PROVIDER;
            case 3:
                return PROCESS_STABLE_CONTENT_PROVIDER;
            case 4:
                return TIKTOK;
            case 5:
                return DEVICE_CONFIG;
            case 6:
                return FILE;
            default:
                return null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2265p0
    public final int b() {
        return this.f29775a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f29775a);
    }
}

package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.b7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2132b7 {

    /* renamed from: a, reason: collision with root package name */
    public final int f30155a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30156b;

    public C2132b7(int i10) {
        this.f30155a = 2;
        this.f30156b = i10;
    }

    public int a() {
        int i10 = this.f30156b;
        if (i10 == 2) {
            return 10;
        }
        if (i10 == 5) {
            return 11;
        }
        if (i10 == 29) {
            return 12;
        }
        if (i10 == 42) {
            return 16;
        }
        if (i10 != 22) {
            return i10 != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public /* synthetic */ C2132b7(int i10, int i11) {
        this.f30155a = i10;
        this.f30156b = i11;
    }
}

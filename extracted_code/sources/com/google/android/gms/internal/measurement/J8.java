package com.google.android.gms.internal.measurement;

import java.io.File;

/* loaded from: classes.dex */
public final class J8 extends K8 {

    /* renamed from: b, reason: collision with root package name */
    public int f29766b;

    @Override // com.google.android.gms.internal.measurement.K8
    public final String a() {
        return "com/google/android/libraries/phenotype/client/Phlogger".replace('/', '.');
    }

    @Override // com.google.android.gms.internal.measurement.K8
    public final String b() {
        return "logInternal";
    }

    @Override // com.google.android.gms.internal.measurement.K8
    public final int c() {
        return 44;
    }

    @Override // com.google.android.gms.internal.measurement.K8
    public final String d() {
        return "Phlogger.java".substring("Phlogger.java".lastIndexOf(File.separatorChar) + 1);
    }

    @Override // com.google.android.gms.internal.measurement.K8
    public final String e() {
        return "Phlogger.java";
    }

    public final boolean equals(Object obj) {
        return obj instanceof J8;
    }

    public final int hashCode() {
        int i10 = this.f29766b;
        if (i10 != 0) {
            return i10;
        }
        this.f29766b = -1391114360;
        return -1391114360;
    }
}

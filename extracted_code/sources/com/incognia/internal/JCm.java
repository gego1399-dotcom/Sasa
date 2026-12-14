package com.incognia.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class JCm {

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f35728b;

    public JCm(byte[] bArr) {
        this.f35728b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (Intrinsics.areEqual(JCm.class, obj != null ? obj.getClass() : null)) {
            return Arrays.equals(this.f35728b, ((JCm) obj).f35728b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f35728b);
    }
}

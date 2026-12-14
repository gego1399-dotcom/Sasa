package ib;

import java.util.Arrays;

/* renamed from: ib.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3737p extends AbstractC3713C {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f47091a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f47092b;

    public C3737p(byte[] bArr, byte[] bArr2) {
        this.f47091a = bArr;
        this.f47092b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3713C) {
            AbstractC3713C abstractC3713C = (AbstractC3713C) obj;
            boolean z5 = abstractC3713C instanceof C3737p;
            C3737p c3737p = (C3737p) abstractC3713C;
            if (Arrays.equals(this.f47091a, z5 ? c3737p.f47091a : c3737p.f47091a)) {
                C3737p c3737p2 = (C3737p) abstractC3713C;
                if (Arrays.equals(this.f47092b, z5 ? c3737p2.f47092b : c3737p2.f47092b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f47091a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f47092b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f47091a) + ", encryptedBlob=" + Arrays.toString(this.f47092b) + "}";
    }
}

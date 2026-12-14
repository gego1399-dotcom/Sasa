package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2613h extends AbstractC2615j {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f32933d;

    public C2613h(byte[] bArr) {
        this.f32942a = 0;
        bArr.getClass();
        this.f32933d = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2615j) || size() != ((AbstractC2615j) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C2613h)) {
            return obj.equals(this);
        }
        C2613h c2613h = (C2613h) obj;
        int i10 = this.f32942a;
        int i11 = c2613h.f32942a;
        if (i10 != 0 && i11 != 0 && i10 != i11) {
            return false;
        }
        int size = size();
        if (size > c2613h.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c2613h.size()) {
            StringBuilder l10 = j0.f.l(size, "Ran off end of other: 0, ", ", ");
            l10.append(c2613h.size());
            throw new IllegalArgumentException(l10.toString());
        }
        byte[] bArr = c2613h.f32933d;
        int x10 = x() + size;
        int x11 = x();
        int x12 = c2613h.x();
        while (x11 < x10) {
            if (this.f32933d[x11] != bArr[x12]) {
                return false;
            }
            x11++;
            x12++;
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2615j
    public byte f(int i10) {
        return this.f32933d[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2615j
    public void s(int i10, byte[] bArr) {
        System.arraycopy(this.f32933d, 0, bArr, 0, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2615j
    public int size() {
        return this.f32933d.length;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2615j
    public byte t(int i10) {
        return this.f32933d[i10];
    }

    public int x() {
        return 0;
    }
}

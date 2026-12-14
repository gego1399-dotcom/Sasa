package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* renamed from: com.google.crypto.tink.shaded.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2611f extends C2613h {

    /* renamed from: e, reason: collision with root package name */
    public final int f32927e;

    /* renamed from: f, reason: collision with root package name */
    public final int f32928f;

    public C2611f(int i10, int i11, byte[] bArr) {
        super(bArr);
        AbstractC2615j.n(i10, i10 + i11, bArr.length);
        this.f32927e = i10;
        this.f32928f = i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2613h, com.google.crypto.tink.shaded.protobuf.AbstractC2615j
    public final byte f(int i10) {
        int i11 = this.f32928f;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f32933d[this.f32927e + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(j0.f.f(i10, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(j0.f.g(i10, "Index > length: ", i11, ", "));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2613h, com.google.crypto.tink.shaded.protobuf.AbstractC2615j
    public final void s(int i10, byte[] bArr) {
        System.arraycopy(this.f32933d, this.f32927e, bArr, 0, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2613h, com.google.crypto.tink.shaded.protobuf.AbstractC2615j
    public final int size() {
        return this.f32928f;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2613h, com.google.crypto.tink.shaded.protobuf.AbstractC2615j
    public final byte t(int i10) {
        return this.f32933d[this.f32927e + i10];
    }

    public Object writeReplace() {
        return new C2613h(w());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2613h
    public final int x() {
        return this.f32927e;
    }
}

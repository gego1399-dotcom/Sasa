package com.google.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* renamed from: com.google.protobuf.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2655g extends C2659i {

    /* renamed from: e, reason: collision with root package name */
    public final int f33454e;

    /* renamed from: f, reason: collision with root package name */
    public final int f33455f;

    public C2655g(int i10, int i11, byte[] bArr) {
        super(bArr);
        AbstractC2663k.n(i10, i10 + i11, bArr.length);
        this.f33454e = i10;
        this.f33455f = i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.C2659i
    public final int E() {
        return this.f33454e;
    }

    @Override // com.google.protobuf.C2659i, com.google.protobuf.AbstractC2663k
    public final byte f(int i10) {
        int i11 = this.f33455f;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f33460d[this.f33454e + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(j0.f.f(i10, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(j0.f.g(i10, "Index > length: ", i11, ", "));
    }

    @Override // com.google.protobuf.C2659i, com.google.protobuf.AbstractC2663k
    public final int size() {
        return this.f33455f;
    }

    @Override // com.google.protobuf.C2659i, com.google.protobuf.AbstractC2663k
    public final byte t(int i10) {
        return this.f33460d[this.f33454e + i10];
    }

    public Object writeReplace() {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = V.f33407b;
        } else {
            byte[] bArr2 = new byte[size];
            System.arraycopy(this.f33460d, this.f33454e, bArr2, 0, size);
            bArr = bArr2;
        }
        return new C2659i(bArr);
    }
}

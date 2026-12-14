package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* renamed from: androidx.datastore.preferences.protobuf.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1271e extends C1273g {

    /* renamed from: e, reason: collision with root package name */
    public final int f21268e;

    /* renamed from: f, reason: collision with root package name */
    public final int f21269f;

    public C1271e(int i10, int i11, byte[] bArr) {
        super(bArr);
        C1273g.n(i10, i10 + i11, bArr.length);
        this.f21268e = i10;
        this.f21269f = i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // androidx.datastore.preferences.protobuf.C1273g
    public final byte f(int i10) {
        int i11 = this.f21269f;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f21273b[this.f21268e + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(j0.f.f(i10, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(j0.f.g(i10, "Index > length: ", i11, ", "));
    }

    @Override // androidx.datastore.preferences.protobuf.C1273g
    public final void s(int i10, byte[] bArr) {
        System.arraycopy(this.f21273b, this.f21268e, bArr, 0, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.C1273g
    public final int size() {
        return this.f21269f;
    }

    @Override // androidx.datastore.preferences.protobuf.C1273g
    public final int t() {
        return this.f21268e;
    }

    @Override // androidx.datastore.preferences.protobuf.C1273g
    public final byte w(int i10) {
        return this.f21273b[this.f21268e + i10];
    }

    public Object writeReplace() {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = B.f21201b;
        } else {
            byte[] bArr2 = new byte[size];
            s(size, bArr2);
            bArr = bArr2;
        }
        return new C1273g(bArr);
    }
}

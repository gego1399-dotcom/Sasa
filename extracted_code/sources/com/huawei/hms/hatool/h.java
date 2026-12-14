package com.huawei.hms.hatool;

/* loaded from: classes4.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f34250a;

    /* renamed from: b, reason: collision with root package name */
    private int f34251b = 0;

    public h(int i10) {
        this.f34250a = null;
        this.f34250a = new byte[i10];
    }

    public void a(byte[] bArr, int i10) {
        if (i10 <= 0) {
            return;
        }
        byte[] bArr2 = this.f34250a;
        int length = bArr2.length;
        int i11 = this.f34251b;
        if (length - i11 >= i10) {
            System.arraycopy(bArr, 0, bArr2, i11, i10);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i10) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i11);
            System.arraycopy(bArr, 0, bArr3, this.f34251b, i10);
            this.f34250a = bArr3;
        }
        this.f34251b += i10;
    }

    public int b() {
        return this.f34251b;
    }

    public byte[] a() {
        int i10 = this.f34251b;
        if (i10 <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f34250a, 0, bArr, 0, i10);
        return bArr;
    }
}

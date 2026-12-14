package com.oppwa.mobile.connect.core.nfc.model.apdu;

import java.util.Arrays;

/* loaded from: classes4.dex */
public class ResponseApdu {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f39460a;

    /* renamed from: b, reason: collision with root package name */
    private byte f39461b;

    /* renamed from: c, reason: collision with root package name */
    private byte f39462c;

    public ResponseApdu(byte[] bArr) {
        this.f39460a = new byte[0];
        if (bArr.length >= 2) {
            this.f39461b = bArr[bArr.length - 2];
            this.f39462c = bArr[bArr.length - 1];
            if (bArr.length > 2) {
                this.f39460a = Arrays.copyOfRange(bArr, 0, bArr.length - 2);
            }
        }
    }

    public byte[] getData() {
        return this.f39460a;
    }

    public byte getSw1() {
        return this.f39461b;
    }

    public byte getSw2() {
        return this.f39462c;
    }

    public boolean isSuccessful() {
        return this.f39461b == -112 && this.f39462c == 0;
    }
}

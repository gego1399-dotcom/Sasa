package com.oppwa.mobile.connect.core.nfc.model.apdu;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class CommandApdu {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f39453a;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private byte f39454a;

        /* renamed from: b, reason: collision with root package name */
        private byte f39455b;

        /* renamed from: c, reason: collision with root package name */
        private byte f39456c;

        /* renamed from: d, reason: collision with root package name */
        private byte f39457d;

        /* renamed from: e, reason: collision with root package name */
        private byte f39458e;

        /* renamed from: f, reason: collision with root package name */
        private byte[] f39459f = new byte[0];

        public CommandApdu build() {
            return new CommandApdu(this);
        }

        public Builder setCla(int i10) {
            this.f39454a = (byte) i10;
            return this;
        }

        public Builder setData(byte[] bArr) {
            this.f39459f = bArr;
            return this;
        }

        public Builder setIns(int i10) {
            this.f39455b = (byte) i10;
            return this;
        }

        public Builder setLc(int i10) {
            this.f39458e = (byte) i10;
            return this;
        }

        public Builder setP1(int i10) {
            this.f39456c = (byte) i10;
            return this;
        }

        public Builder setP2(int i10) {
            this.f39457d = (byte) i10;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f39453a, ((CommandApdu) obj).f39453a);
    }

    public byte[] getBytes() {
        return this.f39453a;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f39453a);
    }

    private CommandApdu(Builder builder) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(builder.f39454a);
        byteArrayOutputStream.write(builder.f39455b);
        byteArrayOutputStream.write(builder.f39456c);
        byteArrayOutputStream.write(builder.f39457d);
        byteArrayOutputStream.write(builder.f39458e);
        byteArrayOutputStream.write(builder.f39459f, 0, builder.f39459f.length);
        this.f39453a = byteArrayOutputStream.toByteArray();
    }
}

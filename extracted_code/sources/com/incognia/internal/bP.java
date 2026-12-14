package com.incognia.internal;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class bP {

    /* renamed from: f9, reason: collision with root package name */
    public static final byte[] f36963f9 = new byte[0];

    /* renamed from: W, reason: collision with root package name */
    public final InputStream f36964W;

    /* renamed from: b, reason: collision with root package name */
    public final ByteArrayOutputStream f36965b = new ByteArrayOutputStream(4);

    public bP(InputStream inputStream) {
        this.f36964W = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream);
    }

    public final gN W() {
        Object obj;
        byte[] bArr;
        long j10 = 0;
        for (int i10 = 0; i10 < b(this.f36965b).length; i10++) {
            j10 += (UByte.m77constructorimpl(r0[i10]) & 255) << (i10 * 7);
        }
        int i11 = (int) (j10 >> 3);
        byte b7 = (byte) (7 & j10);
        Iterator it = ((List) QLZ.f36289W.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((QLZ) obj).f36290b == b7) {
                break;
            }
        }
        Object obj2 = (QLZ) obj;
        if (obj2 == null) {
            obj2 = wDK.f38396f9;
        }
        if (Intrinsics.areEqual(obj2, wDK.f38396f9)) {
            bArr = b(this.f36965b);
        } else if (Intrinsics.areEqual(obj2, qG3.f37925f9)) {
            byte[] bArr2 = new byte[8];
            int read = this.f36964W.read(bArr2);
            bArr = read == -1 ? f36963f9 : Arrays.copyOf(bArr2, read);
        } else if (Intrinsics.areEqual(obj2, voK.f38382f9)) {
            byte[] bArr3 = new byte[4];
            int read2 = this.f36964W.read(bArr3);
            bArr = read2 == -1 ? f36963f9 : Arrays.copyOf(bArr3, read2);
        } else if (Intrinsics.areEqual(obj2, l25.f37583f9)) {
            byte[] bArr4 = new byte[xFC.W(b(this.f36965b)).intValue()];
            int read3 = this.f36964W.read(bArr4);
            bArr = read3 == -1 ? f36963f9 : Arrays.copyOf(bArr4, read3);
        } else {
            bArr = f36963f9;
        }
        return new gN(i11, bArr);
    }

    public final boolean b() {
        return this.f36964W.available() > 0;
    }

    public final byte[] b(ByteArrayOutputStream byteArrayOutputStream) {
        int read = this.f36964W.read();
        while ((read & (-128)) != 0) {
            byteArrayOutputStream.write(read ^ (-128));
            read = this.f36964W.read();
        }
        byteArrayOutputStream.write(read);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.reset();
        return byteArray;
    }
}

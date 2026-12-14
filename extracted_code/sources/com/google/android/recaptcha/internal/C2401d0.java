package com.google.android.recaptcha.internal;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* renamed from: com.google.android.recaptcha.internal.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2401d0 extends InputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public Iterator f32241a;

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f32242b;

    /* renamed from: c, reason: collision with root package name */
    public int f32243c;

    /* renamed from: d, reason: collision with root package name */
    public int f32244d;

    /* renamed from: e, reason: collision with root package name */
    public int f32245e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f32246f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f32247g;

    /* renamed from: h, reason: collision with root package name */
    public int f32248h;

    public final boolean a() {
        ByteBuffer byteBuffer;
        Iterator it = this.f32241a;
        do {
            this.f32244d++;
            if (!it.hasNext()) {
                return false;
            }
            byteBuffer = (ByteBuffer) it.next();
            this.f32242b = byteBuffer;
        } while (!byteBuffer.hasRemaining());
        this.f32245e = this.f32242b.position();
        if (this.f32242b.hasArray()) {
            this.f32246f = true;
            this.f32247g = this.f32242b.array();
            this.f32248h = this.f32242b.arrayOffset();
        } else {
            this.f32246f = false;
            this.f32247g = null;
        }
        return true;
    }

    public final void b(int i10) {
        int i11 = this.f32245e + i10;
        this.f32245e = i11;
        if (i11 == this.f32242b.limit()) {
            a();
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f32244d == this.f32243c) {
            return -1;
        }
        if (this.f32246f) {
            int i10 = this.f32247g[this.f32245e + this.f32248h] & 255;
            b(1);
            return i10;
        }
        int i11 = this.f32242b.get(this.f32245e) & 255;
        b(1);
        return i11;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        if (this.f32244d == this.f32243c) {
            return -1;
        }
        int limit = this.f32242b.limit();
        int i12 = this.f32245e;
        int i13 = limit - i12;
        if (i11 > i13) {
            i11 = i13;
        }
        if (this.f32246f) {
            System.arraycopy(this.f32247g, i12 + this.f32248h, bArr, i10, i11);
            b(i11);
            return i11;
        }
        int position = this.f32242b.position();
        this.f32242b.position(this.f32245e);
        this.f32242b.get(bArr, i10, i11);
        this.f32242b.position(position);
        b(i11);
        return i11;
    }
}

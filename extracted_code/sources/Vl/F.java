package Vl;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f17116a;

    /* renamed from: b, reason: collision with root package name */
    public int f17117b;

    /* renamed from: c, reason: collision with root package name */
    public int f17118c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17119d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f17120e;

    /* renamed from: f, reason: collision with root package name */
    public F f17121f;

    /* renamed from: g, reason: collision with root package name */
    public F f17122g;

    public F() {
        this.f17116a = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
        this.f17120e = true;
        this.f17119d = false;
    }

    public final F a() {
        F f6 = this.f17121f;
        if (f6 == this) {
            f6 = null;
        }
        F f10 = this.f17122g;
        Intrinsics.checkNotNull(f10);
        f10.f17121f = this.f17121f;
        F f11 = this.f17121f;
        Intrinsics.checkNotNull(f11);
        f11.f17122g = this.f17122g;
        this.f17121f = null;
        this.f17122g = null;
        return f6;
    }

    public final void b(F segment) {
        Intrinsics.d(segment, "segment");
        segment.f17122g = this;
        segment.f17121f = this.f17121f;
        F f6 = this.f17121f;
        Intrinsics.checkNotNull(f6);
        f6.f17122g = segment;
        this.f17121f = segment;
    }

    public final F c() {
        this.f17119d = true;
        return new F(this.f17116a, this.f17117b, this.f17118c, true, false);
    }

    public final void d(F sink, int i10) {
        Intrinsics.d(sink, "sink");
        byte[] bArr = sink.f17116a;
        if (!sink.f17120e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.f17118c;
        int i12 = i11 + i10;
        if (i12 > 8192) {
            if (sink.f17119d) {
                throw new IllegalArgumentException();
            }
            int i13 = sink.f17117b;
            if (i12 - i13 > 8192) {
                throw new IllegalArgumentException();
            }
            ArraysKt.t(0, i13, i11, bArr, bArr);
            sink.f17118c -= sink.f17117b;
            sink.f17117b = 0;
        }
        int i14 = sink.f17118c;
        int i15 = this.f17117b;
        ArraysKt.t(i14, i15, i15 + i10, this.f17116a, bArr);
        sink.f17118c += i10;
        this.f17117b += i10;
    }

    public F(byte[] data, int i10, int i11, boolean z5, boolean z6) {
        Intrinsics.d(data, "data");
        this.f17116a = data;
        this.f17117b = i10;
        this.f17118c = i11;
        this.f17119d = z5;
        this.f17120e = z6;
    }
}

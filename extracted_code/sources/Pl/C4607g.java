package pl;

import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: pl.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4607g {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f54047a;

    /* renamed from: b, reason: collision with root package name */
    public int f54048b;

    /* renamed from: c, reason: collision with root package name */
    public int f54049c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC4611k f54050d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f54051e;

    /* renamed from: f, reason: collision with root package name */
    public C4607g f54052f;

    /* renamed from: g, reason: collision with root package name */
    public C4607g f54053g;

    public C4607g() {
        this.f54047a = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
        this.f54051e = true;
        this.f54050d = null;
    }

    public final int a() {
        return this.f54047a.length - this.f54049c;
    }

    public final int b() {
        return this.f54049c - this.f54048b;
    }

    public final byte c(int i10) {
        return this.f54047a[this.f54048b + i10];
    }

    public final C4607g d() {
        C4607g c4607g = this.f54052f;
        C4607g c4607g2 = this.f54053g;
        if (c4607g2 != null) {
            Intrinsics.checkNotNull(c4607g2);
            c4607g2.f54052f = this.f54052f;
        }
        C4607g c4607g3 = this.f54052f;
        if (c4607g3 != null) {
            Intrinsics.checkNotNull(c4607g3);
            c4607g3.f54053g = this.f54053g;
        }
        this.f54052f = null;
        this.f54053g = null;
        return c4607g;
    }

    public final void e(C4607g segment) {
        Intrinsics.d(segment, "segment");
        segment.f54053g = this;
        segment.f54052f = this.f54052f;
        C4607g c4607g = this.f54052f;
        if (c4607g != null) {
            Intrinsics.checkNotNull(c4607g);
            c4607g.f54053g = segment;
        }
        this.f54052f = segment;
    }

    public final C4607g f() {
        AbstractC4611k abstractC4611k = this.f54050d;
        if (abstractC4611k == null) {
            C4607g c4607g = AbstractC4608h.f54054a;
            abstractC4611k = new C4606f();
            this.f54050d = abstractC4611k;
        }
        int i10 = this.f54048b;
        int i11 = this.f54049c;
        C4606f.f54045c.incrementAndGet((C4606f) abstractC4611k);
        Unit unit = Unit.INSTANCE;
        return new C4607g(this.f54047a, i10, i11, abstractC4611k);
    }

    public final void g(C4607g sink, int i10) {
        Intrinsics.d(sink, "sink");
        if (!sink.f54051e) {
            throw new IllegalStateException("only owner can write");
        }
        if (sink.f54049c + i10 > 8192) {
            AbstractC4611k abstractC4611k = sink.f54050d;
            if (abstractC4611k != null && ((C4606f) abstractC4611k).f54046b > 0) {
                throw new IllegalArgumentException();
            }
            int i11 = sink.f54049c;
            int i12 = sink.f54048b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f54047a;
            ArraysKt.t(0, i12, i11, bArr, bArr);
            sink.f54049c -= sink.f54048b;
            sink.f54048b = 0;
        }
        byte[] bArr2 = this.f54047a;
        byte[] bArr3 = sink.f54047a;
        int i13 = sink.f54049c;
        int i14 = this.f54048b;
        ArraysKt.t(i13, i14, i14 + i10, bArr2, bArr3);
        sink.f54049c += i10;
        this.f54048b += i10;
    }

    public C4607g(byte[] bArr, int i10, int i11, AbstractC4611k abstractC4611k) {
        this.f54047a = bArr;
        this.f54048b = i10;
        this.f54049c = i11;
        this.f54050d = abstractC4611k;
        this.f54051e = false;
    }
}

package com.bumptech.glide.load.data;

import L6.x;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class h implements g {

    /* renamed from: c, reason: collision with root package name */
    public static final M6.a f25528c = new M6.a(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25529a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f25530b;

    public h() {
        this.f25529a = 0;
        this.f25530b = new HashMap();
    }

    private final void b() {
    }

    private final void c() {
    }

    @Override // com.bumptech.glide.load.data.g
    public void a() {
        switch (this.f25529a) {
            case 1:
            case 2:
                break;
            default:
                ((x) this.f25530b).release();
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.g
    public Object d() {
        switch (this.f25529a) {
            case 1:
                return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f25530b).rewind();
            case 2:
                return this.f25530b;
            default:
                x xVar = (x) this.f25530b;
                xVar.reset();
                return xVar;
        }
    }

    public ParcelFileDescriptor e() {
        return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f25530b).rewind();
    }

    public h(InputStream inputStream, F6.f fVar) {
        this.f25529a = 3;
        x xVar = new x(inputStream, fVar);
        this.f25530b = xVar;
        xVar.mark(5242880);
    }

    public h(ParcelFileDescriptor parcelFileDescriptor) {
        this.f25529a = 1;
        this.f25530b = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public h(Object obj) {
        this.f25529a = 2;
        this.f25530b = obj;
    }
}

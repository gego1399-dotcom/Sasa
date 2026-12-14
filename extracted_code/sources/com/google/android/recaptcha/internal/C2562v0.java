package com.google.android.recaptcha.internal;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.recaptcha.internal.v0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2562v0 extends AbstractC2597z {

    /* renamed from: b, reason: collision with root package name */
    public final Ak.A f32687b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractC2597z f32688c;

    public C2562v0(C2571w0 c2571w0) {
        super(0);
        this.f32687b = new Ak.A(c2571w0);
        this.f32688c = b();
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2597z
    public final byte a() {
        AbstractC2597z abstractC2597z = this.f32688c;
        if (abstractC2597z == null) {
            throw new NoSuchElementException();
        }
        byte a2 = abstractC2597z.a();
        if (!this.f32688c.hasNext()) {
            this.f32688c = b();
        }
        return a2;
    }

    public final C2588y b() {
        Ak.A a2 = this.f32687b;
        if (a2.hasNext()) {
            return new C2588y(a2.b());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32688c != null;
    }
}

package com.google.android.recaptcha.internal;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: com.google.android.recaptcha.internal.m5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2487m5 extends AbstractC2597z {

    /* renamed from: b, reason: collision with root package name */
    public final C2442h5 f32510b;

    /* renamed from: c, reason: collision with root package name */
    public Object f32511c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC2597z f32512d;

    public C2487m5(C2523q5 c2523q5) {
        super(1);
        Objects.requireNonNull(c2523q5);
        this.f32510b = c2523q5.f32602a.entrySet().y().listIterator(0);
        this.f32511c = null;
        this.f32512d = C2531r5.f32616e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32512d.hasNext() || this.f32510b.hasNext();
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2597z, java.util.Iterator, java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.f32512d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f32510b.next();
            this.f32511c = entry.getKey();
            this.f32512d = ((AbstractC2433g5) entry.getValue()).f();
        }
        Object obj = this.f32511c;
        Objects.requireNonNull(obj);
        return new AbstractMap.SimpleImmutableEntry(obj, this.f32512d.next());
    }
}

package com.google.android.recaptcha.internal;

import java.util.Iterator;

/* renamed from: com.google.android.recaptcha.internal.w5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2576w5 extends AbstractC2505o5 {

    /* renamed from: d, reason: collision with root package name */
    public final transient C2594y5 f32720d;

    /* renamed from: e, reason: collision with root package name */
    public final transient C2585x5 f32721e;

    public C2576w5(C2594y5 c2594y5, C2585x5 c2585x5) {
        this.f32720d = c2594y5;
        this.f32721e = c2585x5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f32720d.get(obj) != null;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final AbstractC2597z f() {
        return this.f32721e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f32721e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32720d.f32838f;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final boolean t() {
        return true;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final int w(Object[] objArr) {
        return this.f32721e.w(objArr);
    }
}

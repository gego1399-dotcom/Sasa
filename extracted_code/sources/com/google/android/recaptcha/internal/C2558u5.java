package com.google.android.recaptcha.internal;

import java.util.AbstractMap;
import java.util.Objects;

/* renamed from: com.google.android.recaptcha.internal.u5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2558u5 extends AbstractC2469k5 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2567v5 f32680c;

    public C2558u5(C2567v5 c2567v5) {
        this.f32680c = c2567v5;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i10) {
        C2567v5 c2567v5 = this.f32680c;
        M6.t(i10, c2567v5.f32702f);
        Object[] objArr = c2567v5.f32701e;
        int i11 = i10 + i10;
        Object obj = objArr[i11];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32680c.f32702f;
    }
}

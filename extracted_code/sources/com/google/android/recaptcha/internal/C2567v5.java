package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.recaptcha.internal.v5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2567v5 extends AbstractC2505o5 {

    /* renamed from: d, reason: collision with root package name */
    public final transient C2594y5 f32700d;

    /* renamed from: e, reason: collision with root package name */
    public final transient Object[] f32701e;

    /* renamed from: f, reason: collision with root package name */
    public final transient int f32702f;

    public C2567v5(C2594y5 c2594y5, Object[] objArr, int i10) {
        this.f32700d = c2594y5;
        this.f32701e = objArr;
        this.f32702f = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f32700d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final AbstractC2597z f() {
        return y().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return y().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32702f;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final boolean t() {
        return true;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final int w(Object[] objArr) {
        return y().w(objArr);
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2505o5
    public final AbstractC2469k5 z() {
        return new C2558u5(this);
    }
}

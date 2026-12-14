package com.google.android.recaptcha.internal;

import java.util.Iterator;

/* renamed from: com.google.android.recaptcha.internal.z5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2603z5 extends AbstractC2505o5 {

    /* renamed from: i, reason: collision with root package name */
    public static final Object[] f32850i;

    /* renamed from: j, reason: collision with root package name */
    public static final C2603z5 f32851j;

    /* renamed from: d, reason: collision with root package name */
    public final transient Object[] f32852d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f32853e;

    /* renamed from: f, reason: collision with root package name */
    public final transient Object[] f32854f;

    /* renamed from: g, reason: collision with root package name */
    public final transient int f32855g;

    /* renamed from: h, reason: collision with root package name */
    public final transient int f32856h;

    static {
        Object[] objArr = new Object[0];
        f32850i = objArr;
        f32851j = new C2603z5(0, 0, 0, objArr, objArr);
    }

    public C2603z5(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f32852d = objArr;
        this.f32853e = i10;
        this.f32854f = objArr2;
        this.f32855g = i11;
        this.f32856h = i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f32854f;
            if (objArr.length != 0) {
                int j10 = M6.j(obj);
                while (true) {
                    int i10 = j10 & this.f32855g;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    j10 = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final AbstractC2597z f() {
        return y().listIterator(0);
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2505o5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f32853e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return y().listIterator(0);
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final Object[] n() {
        return this.f32852d;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final int r() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final int s() {
        return this.f32856h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32856h;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final boolean t() {
        return false;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final int w(Object[] objArr) {
        Object[] objArr2 = this.f32852d;
        int i10 = this.f32856h;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2505o5
    public final AbstractC2469k5 z() {
        C2442h5 c2442h5 = AbstractC2469k5.f32476b;
        int i10 = this.f32856h;
        return i10 == 0 ? C2549t5.f32662e : new C2549t5(i10, this.f32852d);
    }
}

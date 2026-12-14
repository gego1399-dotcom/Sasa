package com.google.android.recaptcha.internal;

import hd.C3587t;
import java.util.AbstractMap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* renamed from: com.google.android.recaptcha.internal.b5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2388b5 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32194a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f32195b;

    /* renamed from: c, reason: collision with root package name */
    public int f32196c;

    /* renamed from: d, reason: collision with root package name */
    public int f32197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMap f32198e;

    public AbstractC2388b5(C2415e5 c2415e5) {
        Objects.requireNonNull(c2415e5);
        this.f32198e = c2415e5;
        this.f32195b = c2415e5.f32289e;
        this.f32196c = c2415e5.isEmpty() ? -1 : 0;
        this.f32197d = -1;
    }

    public abstract Object a(int i10);

    public abstract Object b(int i10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f32194a) {
            case 0:
                if (this.f32196c >= 0) {
                }
                break;
            default:
                if (this.f32196c >= 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f32194a) {
            case 0:
                C2415e5 c2415e5 = (C2415e5) this.f32198e;
                if (c2415e5.f32289e != this.f32195b) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f32196c;
                this.f32197d = i10;
                Object b7 = b(i10);
                int i11 = this.f32196c + 1;
                if (i11 >= c2415e5.f32290f) {
                    i11 = -1;
                }
                this.f32196c = i11;
                return b7;
            default:
                C3587t c3587t = (C3587t) this.f32198e;
                if (c3587t.f46342e != this.f32195b) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i12 = this.f32196c;
                this.f32197d = i12;
                Object a2 = a(i12);
                int i13 = this.f32196c + 1;
                if (i13 >= c3587t.f46343f) {
                    i13 = -1;
                }
                this.f32196c = i13;
                return a2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f32194a) {
            case 0:
                C2415e5 c2415e5 = (C2415e5) this.f32198e;
                if (c2415e5.f32289e != this.f32195b) {
                    throw new ConcurrentModificationException();
                }
                M6.r("no calls to next() since the last call to remove()", this.f32197d >= 0);
                this.f32195b += 32;
                c2415e5.remove(c2415e5.a()[this.f32197d]);
                this.f32196c--;
                this.f32197d = -1;
                return;
            default:
                C3587t c3587t = (C3587t) this.f32198e;
                if (c3587t.f46342e != this.f32195b) {
                    throw new ConcurrentModificationException();
                }
                P4.y.w("no calls to next() since the last call to remove()", this.f32197d >= 0);
                this.f32195b += 32;
                c3587t.remove(c3587t.k()[this.f32197d]);
                this.f32196c--;
                this.f32197d = -1;
                return;
        }
    }

    public AbstractC2388b5(C3587t c3587t) {
        this.f32198e = c3587t;
        this.f32195b = c3587t.f46342e;
        this.f32196c = c3587t.isEmpty() ? -1 : 0;
        this.f32197d = -1;
    }
}

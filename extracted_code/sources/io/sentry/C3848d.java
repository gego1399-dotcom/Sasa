package io.sentry;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: io.sentry.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3848d implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public int f49067a;

    /* renamed from: b, reason: collision with root package name */
    public int f49068b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f49069c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3851e f49070d;

    public C3848d(C3851e c3851e) {
        this.f49070d = c3851e;
        this.f49067a = c3851e.f49079b;
        this.f49069c = c3851e.f49081d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f49069c || this.f49067a != this.f49070d.f49080c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f49069c = false;
        int i10 = this.f49067a;
        this.f49068b = i10;
        int i11 = i10 + 1;
        C3851e c3851e = this.f49070d;
        this.f49067a = i11 < c3851e.f49082e ? i11 : 0;
        return c3851e.f49078a[i10];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10;
        C3851e c3851e = this.f49070d;
        int i11 = c3851e.f49082e;
        int i12 = this.f49068b;
        if (i12 == -1) {
            throw new IllegalStateException();
        }
        int i13 = c3851e.f49079b;
        if (i12 == i13) {
            c3851e.remove();
            this.f49068b = -1;
            return;
        }
        int i14 = i12 + 1;
        if (i13 >= i12 || i14 >= (i10 = c3851e.f49080c)) {
            while (i14 != c3851e.f49080c) {
                if (i14 >= i11) {
                    Object[] objArr = c3851e.f49078a;
                    objArr[i14 - 1] = objArr[0];
                } else {
                    Object[] objArr2 = c3851e.f49078a;
                    int i15 = i14 - 1;
                    if (i15 < 0) {
                        i15 = i11 - 1;
                    }
                    objArr2[i15] = objArr2[i14];
                    i14++;
                    if (i14 >= i11) {
                    }
                }
                i14 = 0;
            }
        } else {
            Object[] objArr3 = c3851e.f49078a;
            System.arraycopy(objArr3, i14, objArr3, i12, i10 - i14);
        }
        this.f49068b = -1;
        int i16 = c3851e.f49080c - 1;
        if (i16 < 0) {
            i16 = i11 - 1;
        }
        c3851e.f49080c = i16;
        c3851e.f49078a[i16] = null;
        c3851e.f49081d = false;
        int i17 = this.f49067a - 1;
        if (i17 < 0) {
            i17 = i11 - 1;
        }
        this.f49067a = i17;
    }
}

package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class I2 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29738a;

    /* renamed from: b, reason: collision with root package name */
    public int f29739b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29740c;

    public /* synthetic */ I2(int i10, Object obj) {
        this.f29738a = i10;
        this.f29740c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f29738a) {
            case 0:
                if (this.f29739b < ((J2) this.f29740c).f29754a.length()) {
                }
                break;
            case 1:
                if (this.f29739b < ((J2) this.f29740c).f29754a.length()) {
                }
                break;
            default:
                if (this.f29739b < ((C2284r0) this.f29740c).B()) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        switch (this.f29738a) {
            case 0:
                String str = ((J2) this.f29740c).f29754a;
                int i10 = this.f29739b;
                if (i10 >= str.length()) {
                    throw new NoSuchElementException();
                }
                this.f29739b = i10 + 1;
                return new J2(String.valueOf(i10));
            case 1:
                J2 j22 = (J2) this.f29740c;
                String str2 = j22.f29754a;
                int i11 = this.f29739b;
                if (i11 >= str2.length()) {
                    throw new NoSuchElementException();
                }
                this.f29739b = i11 + 1;
                return new J2(String.valueOf(j22.f29754a.charAt(i11)));
            default:
                C2284r0 c2284r0 = (C2284r0) this.f29740c;
                if (this.f29739b >= c2284r0.B()) {
                    int i12 = this.f29739b;
                    throw new NoSuchElementException(A.B.j(i12, "Out of bounds index: ", new StringBuilder(String.valueOf(i12).length() + 21)));
                }
                int i13 = this.f29739b;
                this.f29739b = i13 + 1;
                return c2284r0.D(i13);
        }
    }
}

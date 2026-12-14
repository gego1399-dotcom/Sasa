package Qj;

import Rd.A0;
import java.util.Iterator;

/* loaded from: classes.dex */
public class e implements Iterable, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f12957a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12958b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12959c;

    public e(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f12957a = i10;
        this.f12958b = A0.x(i10, i11, i12);
        this.f12959c = i12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (isEmpty() && ((e) obj).isEmpty()) {
            return true;
        }
        e eVar = (e) obj;
        return this.f12957a == eVar.f12957a && this.f12958b == eVar.f12958b && this.f12959c == eVar.f12959c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f12957a * 31) + this.f12958b) * 31) + this.f12959c;
    }

    public boolean isEmpty() {
        int i10 = this.f12959c;
        int i11 = this.f12958b;
        int i12 = this.f12957a;
        return i10 > 0 ? i12 > i11 : i12 < i11;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new f(this.f12957a, this.f12958b, this.f12959c);
    }

    public String toString() {
        StringBuilder sb2;
        int i10 = this.f12958b;
        int i11 = this.f12957a;
        int i12 = this.f12959c;
        if (i12 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append("..");
            sb2.append(i10);
            sb2.append(" step ");
            sb2.append(i12);
        } else {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append(" downTo ");
            sb2.append(i10);
            sb2.append(" step ");
            sb2.append(-i12);
        }
        return sb2.toString();
    }
}

package Ak;

import androidx.datastore.preferences.protobuf.c0;
import com.google.android.gms.internal.measurement.V0;
import com.google.android.gms.internal.measurement.W0;
import com.google.protobuf.A0;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class I implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f870a;

    /* renamed from: b, reason: collision with root package name */
    public int f871b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f872c;

    /* renamed from: d, reason: collision with root package name */
    public Iterator f873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMap f874e;

    public /* synthetic */ I(AbstractMap abstractMap, int i10) {
        this.f870a = i10;
        this.f874e = abstractMap;
        this.f871b = -1;
    }

    public Iterator a() {
        switch (this.f870a) {
            case 0:
                if (this.f873d == null) {
                    this.f873d = ((D) this.f874e).f860c.entrySet().iterator();
                }
                break;
            case 1:
                if (this.f873d == null) {
                    this.f873d = ((c0) this.f874e).f21261b.entrySet().iterator();
                }
                break;
            default:
                if (this.f873d == null) {
                    this.f873d = ((A0) this.f874e).f33354c.entrySet().iterator();
                }
                break;
        }
        return this.f873d;
    }

    public Iterator b() {
        if (this.f873d == null) {
            this.f873d = ((V0) this.f874e).f30015c.entrySet().iterator();
        }
        return this.f873d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f870a) {
            case 0:
                return this.f871b + 1 < ((D) this.f874e).f859b.size() || a().hasNext();
            case 1:
                int i10 = this.f871b + 1;
                c0 c0Var = (c0) this.f874e;
                if (i10 >= c0Var.f21260a.size()) {
                    return !c0Var.f21261b.isEmpty() && a().hasNext();
                }
                return true;
            case 2:
                int i11 = this.f871b + 1;
                V0 v02 = (V0) this.f874e;
                if (i11 >= v02.f30014b) {
                    return !v02.f30015c.isEmpty() && b().hasNext();
                }
                return true;
            default:
                int i12 = this.f871b + 1;
                A0 a02 = (A0) this.f874e;
                if (i12 >= a02.f33353b.size()) {
                    return !a02.f33354c.isEmpty() && a().hasNext();
                }
                return true;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f870a) {
            case 0:
                this.f872c = true;
                int i10 = this.f871b + 1;
                this.f871b = i10;
                D d7 = (D) this.f874e;
                return i10 < d7.f859b.size() ? (Map.Entry) d7.f859b.get(this.f871b) : (Map.Entry) a().next();
            case 1:
                this.f872c = true;
                int i11 = this.f871b + 1;
                this.f871b = i11;
                c0 c0Var = (c0) this.f874e;
                return i11 < c0Var.f21260a.size() ? (Map.Entry) c0Var.f21260a.get(this.f871b) : (Map.Entry) a().next();
            case 2:
                this.f872c = true;
                int i12 = this.f871b + 1;
                this.f871b = i12;
                V0 v02 = (V0) this.f874e;
                return i12 < v02.f30014b ? (W0) v02.f30013a[i12] : (Map.Entry) b().next();
            default:
                this.f872c = true;
                int i13 = this.f871b + 1;
                this.f871b = i13;
                A0 a02 = (A0) this.f874e;
                return i13 < a02.f33353b.size() ? (Map.Entry) a02.f33353b.get(this.f871b) : (Map.Entry) a().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10 = this.f870a;
        AbstractMap abstractMap = this.f874e;
        switch (i10) {
            case 0:
                D d7 = (D) abstractMap;
                if (!this.f872c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f872c = false;
                int i11 = D.f857f;
                d7.b();
                if (this.f871b >= d7.f859b.size()) {
                    a().remove();
                    return;
                }
                int i12 = this.f871b;
                this.f871b = i12 - 1;
                d7.f(i12);
                return;
            case 1:
                c0 c0Var = (c0) abstractMap;
                if (!this.f872c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f872c = false;
                int i13 = c0.f21259f;
                c0Var.b();
                if (this.f871b >= c0Var.f21260a.size()) {
                    a().remove();
                    return;
                }
                int i14 = this.f871b;
                this.f871b = i14 - 1;
                c0Var.h(i14);
                return;
            case 2:
                if (!this.f872c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f872c = false;
                V0 v02 = (V0) abstractMap;
                v02.f();
                int i15 = this.f871b;
                if (i15 >= v02.f30014b) {
                    b().remove();
                    return;
                } else {
                    this.f871b = i15 - 1;
                    v02.d(i15);
                    return;
                }
            default:
                A0 a02 = (A0) abstractMap;
                if (!this.f872c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f872c = false;
                int i16 = A0.f33351g;
                a02.b();
                if (this.f871b >= a02.f33353b.size()) {
                    a().remove();
                    return;
                }
                int i17 = this.f871b;
                this.f871b = i17 - 1;
                a02.g(i17);
                return;
        }
    }

    public /* synthetic */ I(V0 v02) {
        this.f870a = 2;
        Objects.requireNonNull(v02);
        this.f874e = v02;
        this.f871b = -1;
    }
}

package Ak;

import androidx.datastore.preferences.protobuf.C1273g;
import com.google.android.gms.internal.measurement.V;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.protobuf.AbstractC2663k;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public final class w implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f947a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f948b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final int f949c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Iterable f950d;

    public w(com.google.android.gms.internal.auth.T t9) {
        this.f950d = t9;
        this.f949c = t9.r();
    }

    public byte a() {
        switch (this.f947a) {
            case 0:
                try {
                    byte[] bArr = ((x) this.f950d).f951b;
                    int i10 = this.f948b;
                    this.f948b = i10 + 1;
                    return bArr[i10];
                } catch (ArrayIndexOutOfBoundsException e10) {
                    throw new NoSuchElementException(e10.getMessage());
                }
            case 1:
                int i11 = this.f948b;
                if (i11 >= this.f949c) {
                    throw new NoSuchElementException();
                }
                this.f948b = i11 + 1;
                return ((C1273g) this.f950d).w(i11);
            case 2:
            case 3:
            default:
                int i12 = this.f948b;
                if (i12 >= this.f949c) {
                    throw new NoSuchElementException();
                }
                this.f948b = i12 + 1;
                return ((AbstractC2663k) this.f950d).t(i12);
            case 4:
                int i13 = this.f948b;
                if (i13 >= this.f949c) {
                    throw new NoSuchElementException();
                }
                this.f948b = i13 + 1;
                return ((AbstractC2615j) this.f950d).t(i13);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f947a) {
            case 0:
                if (this.f948b < this.f949c) {
                }
                break;
            case 1:
                if (this.f948b < this.f949c) {
                }
                break;
            case 2:
                if (this.f948b < this.f949c) {
                }
                break;
            case 3:
                if (this.f948b < this.f949c) {
                }
                break;
            case 4:
                if (this.f948b < this.f949c) {
                }
                break;
            default:
                if (this.f948b < this.f949c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f947a) {
            case 0:
                return Byte.valueOf(a());
            case 1:
                return Byte.valueOf(a());
            case 2:
                int i10 = this.f948b;
                if (i10 >= this.f949c) {
                    throw new NoSuchElementException();
                }
                this.f948b = i10 + 1;
                return Byte.valueOf(((com.google.android.gms.internal.auth.T) this.f950d).n(i10));
            case 3:
                int i11 = this.f948b;
                if (i11 >= this.f949c) {
                    throw new NoSuchElementException();
                }
                this.f948b = i11 + 1;
                return Byte.valueOf(((V) this.f950d).f(i11));
            case 4:
                return Byte.valueOf(a());
            default:
                return Byte.valueOf(a());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f947a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public w(V v10) {
        this.f950d = v10;
        this.f949c = v10.n();
    }

    public w(C1273g c1273g) {
        this.f950d = c1273g;
        this.f949c = c1273g.size();
    }

    public w(AbstractC2615j abstractC2615j) {
        this.f950d = abstractC2615j;
        this.f949c = abstractC2615j.size();
    }

    public w(AbstractC2663k abstractC2663k) {
        this.f950d = abstractC2663k;
        this.f949c = abstractC2663k.size();
    }

    public w(x xVar) {
        this.f950d = xVar;
        this.f949c = xVar.f951b.length;
    }
}

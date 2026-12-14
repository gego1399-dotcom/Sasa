package cc;

import Rd.A0;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class m implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public String f23685a;

    /* renamed from: c, reason: collision with root package name */
    public final String f23687c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f23688d;

    /* renamed from: f, reason: collision with root package name */
    public int f23690f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f23691g;

    /* renamed from: b, reason: collision with root package name */
    public int f23686b = 2;

    /* renamed from: e, reason: collision with root package name */
    public int f23689e = 0;

    public m(Dc.c cVar, String str, l lVar) {
        this.f23691g = lVar;
        cVar.getClass();
        this.f23688d = cVar.f3497b;
        this.f23690f = Integer.MAX_VALUE;
        this.f23687c = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        String str;
        int i11;
        int i12 = this.f23686b;
        if (i12 == 4) {
            throw new IllegalStateException();
        }
        int i13 = i12 - 1;
        String str2 = null;
        if (i12 == 0) {
            throw null;
        }
        if (i13 == 0) {
            return true;
        }
        if (i13 != 2) {
            this.f23686b = 4;
            int i14 = this.f23689e;
            while (true) {
                i10 = this.f23689e;
                if (i10 == -1) {
                    this.f23686b = 3;
                    break;
                }
                str = this.f23687c;
                int length = str.length();
                A0.W(i10, length);
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    }
                    if (str.charAt(i10) == this.f23691g.f23684a) {
                        break;
                    }
                    i10++;
                }
                if (i10 == -1) {
                    i10 = str.length();
                    this.f23689e = -1;
                    i11 = -1;
                } else {
                    i11 = i10 + 1;
                    this.f23689e = i11;
                }
                if (i11 == i14) {
                    int i15 = i11 + 1;
                    this.f23689e = i15;
                    if (i15 > str.length()) {
                        this.f23689e = -1;
                    }
                } else {
                    if (i14 < i10) {
                        str.charAt(i14);
                    }
                    if (i14 < i10) {
                        str.charAt(i10 - 1);
                    }
                    if (!this.f23688d || i14 != i10) {
                        break;
                    }
                    i14 = this.f23689e;
                }
            }
            int i16 = this.f23690f;
            if (i16 == 1) {
                i10 = str.length();
                this.f23689e = -1;
                if (i10 > i14) {
                    str.charAt(i10 - 1);
                }
            } else {
                this.f23690f = i16 - 1;
            }
            str2 = str.subSequence(i14, i10).toString();
            this.f23685a = str2;
            if (this.f23686b != 3) {
                this.f23686b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f23686b = 2;
        String str = this.f23685a;
        this.f23685a = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}

package Hi;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements CharSequence, Appendable {

    /* renamed from: a, reason: collision with root package name */
    public final Ui.c f6653a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f6654b;

    /* renamed from: c, reason: collision with root package name */
    public char[] f6655c;

    /* renamed from: d, reason: collision with root package name */
    public String f6656d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6657e;

    /* renamed from: f, reason: collision with root package name */
    public int f6658f;

    /* renamed from: g, reason: collision with root package name */
    public int f6659g;

    public c() {
        Ui.c pool = e.f6660a;
        Intrinsics.d(pool, "pool");
        this.f6653a = pool;
    }

    public final char[] a(int i10) {
        ArrayList arrayList = this.f6654b;
        if (arrayList != null) {
            char[] cArr = this.f6655c;
            Intrinsics.checkNotNull(cArr);
            return (char[]) arrayList.get(i10 / cArr.length);
        }
        if (i10 >= 2048) {
            e(i10);
            throw null;
        }
        char[] cArr2 = this.f6655c;
        if (cArr2 != null) {
            return cArr2;
        }
        e(i10);
        throw null;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c2) {
        char[] d7 = d();
        char[] cArr = this.f6655c;
        Intrinsics.checkNotNull(cArr);
        int length = cArr.length;
        int i10 = this.f6658f;
        d7[length - i10] = c2;
        this.f6656d = null;
        this.f6658f = i10 - 1;
        this.f6659g++;
        return this;
    }

    public final CharSequence b(int i10, int i11) {
        if (i10 == i11) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(i11 - i10);
        for (int i12 = i10 - (i10 % 2048); i12 < i11; i12 += 2048) {
            char[] a2 = a(i12);
            int min = Math.min(i11 - i12, 2048);
            for (int max = Math.max(0, i10 - i12); max < min; max++) {
                sb2.append(a2[max]);
            }
        }
        return sb2;
    }

    public final char c(int i10) {
        char[] a2 = a(i10);
        char[] cArr = this.f6655c;
        Intrinsics.checkNotNull(cArr);
        return a2[i10 % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "index is negative: ").toString());
        }
        if (i10 < this.f6659g) {
            return c(i10);
        }
        throw new IllegalArgumentException(j0.f.j(j0.f.l(i10, "index ", " is not in range [0, "), this.f6659g, ')').toString());
    }

    public final char[] d() {
        if (this.f6658f != 0) {
            char[] cArr = this.f6655c;
            Intrinsics.checkNotNull(cArr);
            return cArr;
        }
        char[] cArr2 = (char[]) this.f6653a.k1();
        char[] cArr3 = this.f6655c;
        this.f6655c = cArr2;
        this.f6658f = cArr2.length;
        this.f6657e = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.f6654b;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f6654b = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    public final void e(int i10) {
        if (this.f6657e) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(" is not in range [0; ");
        char[] cArr = this.f6655c;
        Intrinsics.checkNotNull(cArr);
        sb2.append(cArr.length - this.f6658f);
        sb2.append(')');
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.f6659g == charSequence.length()) {
                int i10 = this.f6659g;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (c(i11) != charSequence.charAt(i11)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f6656d;
        if (str != null) {
            return str.hashCode();
        }
        int i10 = this.f6659g;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + c(i12);
        }
        return i11;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f6659g;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        if (i10 <= i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException(j0.f.f(i10, "startIndex is negative: ").toString());
            }
            if (i11 <= this.f6659g) {
                return new b(this, i10, i11);
            }
            throw new IllegalArgumentException(j0.f.j(j0.f.l(i11, "endIndex (", ") is greater than length ("), this.f6659g, ')').toString());
        }
        throw new IllegalArgumentException(("startIndex (" + i10 + ") should be less or equal to endIndex (" + i11 + ')').toString());
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.f6656d;
        if (str != null) {
            return str;
        }
        String obj = b(0, this.f6659g).toString();
        this.f6656d = obj;
        return obj;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i10, int i11) {
        if (charSequence == null) {
            return this;
        }
        int i12 = i10;
        while (i12 < i11) {
            char[] d7 = d();
            int length = d7.length;
            int i13 = this.f6658f;
            int i14 = length - i13;
            int min = Math.min(i11 - i12, i13);
            for (int i15 = 0; i15 < min; i15++) {
                d7[i14 + i15] = charSequence.charAt(i12 + i15);
            }
            i12 += min;
            this.f6658f -= min;
        }
        this.f6656d = null;
        this.f6659g = (i11 - i10) + this.f6659g;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}

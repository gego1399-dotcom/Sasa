package Hi;

/* loaded from: classes4.dex */
public final class b implements CharSequence {

    /* renamed from: a, reason: collision with root package name */
    public final int f6649a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6650b;

    /* renamed from: c, reason: collision with root package name */
    public String f6651c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f6652d;

    public b(c cVar, int i10, int i11) {
        this.f6652d = cVar;
        this.f6649a = i10;
        this.f6650b = i11;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        int i11 = this.f6649a + i10;
        if (i10 < 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "index is negative: ").toString());
        }
        if (i11 < this.f6650b) {
            return this.f6652d.c(i11);
        }
        StringBuilder l10 = j0.f.l(i10, "index (", ") should be less than length (");
        l10.append(length());
        l10.append(')');
        throw new IllegalArgumentException(l10.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() == length()) {
                int length = length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (this.f6652d.c(this.f6649a + i10) != charSequence.charAt(i10)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f6651c;
        if (str != null) {
            return str.hashCode();
        }
        int i10 = 0;
        for (int i11 = this.f6649a; i11 < this.f6650b; i11++) {
            i10 = (i10 * 31) + this.f6652d.c(i11);
        }
        return i10;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f6650b - this.f6649a;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "start is negative: ").toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(("start (" + i10 + ") should be less or equal to end (" + i11 + ')').toString());
        }
        int i12 = this.f6650b;
        int i13 = this.f6649a;
        if (i11 > i12 - i13) {
            throw new IllegalArgumentException(("end should be less than length (" + length() + ')').toString());
        }
        if (i10 == i11) {
            return "";
        }
        return new b(this.f6652d, i10 + i13, i13 + i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.f6651c;
        if (str != null) {
            return str;
        }
        String obj = this.f6652d.b(this.f6649a, this.f6650b).toString();
        this.f6651c = obj;
        return obj;
    }
}

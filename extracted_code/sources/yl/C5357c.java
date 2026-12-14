package yl;

/* renamed from: yl.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5357c implements CharSequence {

    /* renamed from: a, reason: collision with root package name */
    public final char[] f58604a;

    /* renamed from: b, reason: collision with root package name */
    public int f58605b;

    public C5357c(char[] cArr) {
        this.f58604a = cArr;
        this.f58605b = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f58604a[i10];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f58605b;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return kotlin.text.p.a1(this.f58604a, i10, Math.min(i11, this.f58605b));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i10 = this.f58605b;
        return kotlin.text.p.a1(this.f58604a, 0, Math.min(i10, i10));
    }
}

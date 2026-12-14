package P1;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f12008e = new byte[1792];

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f12009a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12010b;

    /* renamed from: c, reason: collision with root package name */
    public int f12011c;

    /* renamed from: d, reason: collision with root package name */
    public char f12012d;

    static {
        for (int i10 = 0; i10 < 1792; i10++) {
            f12008e[i10] = Character.getDirectionality(i10);
        }
    }

    public a(CharSequence charSequence) {
        this.f12009a = charSequence;
        this.f12010b = charSequence.length();
    }

    public final byte a() {
        int i10 = this.f12011c - 1;
        CharSequence charSequence = this.f12009a;
        char charAt = charSequence.charAt(i10);
        this.f12012d = charAt;
        if (Character.isLowSurrogate(charAt)) {
            int codePointBefore = Character.codePointBefore(charSequence, this.f12011c);
            this.f12011c -= Character.charCount(codePointBefore);
            return Character.getDirectionality(codePointBefore);
        }
        this.f12011c--;
        char c2 = this.f12012d;
        return c2 < 1792 ? f12008e[c2] : Character.getDirectionality(c2);
    }
}

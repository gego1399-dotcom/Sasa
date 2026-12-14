package E6;

/* loaded from: classes3.dex */
public final class y implements Appendable {

    /* renamed from: a, reason: collision with root package name */
    public final Appendable f4127a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4128b = true;

    public y(Appendable appendable) {
        this.f4127a = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c2) {
        boolean z5 = this.f4128b;
        Appendable appendable = this.f4127a;
        if (z5) {
            this.f4128b = false;
            appendable.append("  ");
        }
        this.f4128b = c2 == '\n';
        appendable.append(c2);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i10, int i11) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z5 = this.f4128b;
        Appendable appendable = this.f4127a;
        boolean z6 = false;
        if (z5) {
            this.f4128b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i11 - 1) == '\n') {
            z6 = true;
        }
        this.f4128b = z6;
        appendable.append(charSequence, i10, i11);
        return this;
    }
}

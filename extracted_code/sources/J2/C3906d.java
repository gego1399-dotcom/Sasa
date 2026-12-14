package j2;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* renamed from: j2.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3906d implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f49754a;

    /* renamed from: b, reason: collision with root package name */
    public RunnableC3905c f49755b;

    public C3906d(TextView textView) {
        this.f49754a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        TextView textView = this.f49754a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int c2 = h2.j.a().c();
        if (c2 != 0) {
            if (c2 == 1) {
                if ((i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i10 != 0 || i11 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return h2.j.a().g(0, charSequence.length(), 0, charSequence);
            }
            if (c2 != 3) {
                return charSequence;
            }
        }
        h2.j a2 = h2.j.a();
        if (this.f49755b == null) {
            this.f49755b = new RunnableC3905c(textView, this);
        }
        a2.h(this.f49755b);
        return charSequence;
    }
}

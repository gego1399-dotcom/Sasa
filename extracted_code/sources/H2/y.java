package h2;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import de.C2960k;
import java.util.stream.IntStream;

/* loaded from: classes3.dex */
public final class y implements Spannable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f46129a = false;

    /* renamed from: b, reason: collision with root package name */
    public Spannable f46130b;

    public y(Spannable spannable) {
        this.f46130b = spannable;
    }

    public final void a() {
        Spannable spannable = this.f46130b;
        if (!this.f46129a) {
            if ((Build.VERSION.SDK_INT < 28 ? new C2960k(24) : new x(24)).m(spannable)) {
                this.f46130b = new SpannableString(spannable);
            }
        }
        this.f46129a = true;
    }

    public final Spannable b() {
        return this.f46130b;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f46130b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f46130b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f46130b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f46130b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f46130b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f46130b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i10, int i11, Class cls) {
        return this.f46130b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f46130b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f46130b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f46130b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f46130b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return this.f46130b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f46130b.toString();
    }

    public y(CharSequence charSequence) {
        this.f46130b = new SpannableString(charSequence);
    }
}

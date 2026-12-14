package g1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* loaded from: classes3.dex */
public final class k extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f45102a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f45103b;

    public k(boolean z5, boolean z6) {
        this.f45102a = z5;
        this.f45103b = z6;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f45102a);
        textPaint.setStrikeThruText(this.f45103b);
    }
}

package f1;

import android.text.TextPaint;

/* renamed from: f1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3248b extends io.sentry.config.a {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f44403a;

    /* renamed from: b, reason: collision with root package name */
    public final TextPaint f44404b;

    public C3248b(CharSequence charSequence, TextPaint textPaint) {
        this.f44403a = charSequence;
        this.f44404b = textPaint;
    }

    @Override // io.sentry.config.a
    public final int P(int i10) {
        CharSequence charSequence = this.f44403a;
        return this.f44404b.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 0);
    }

    @Override // io.sentry.config.a
    public final int V(int i10) {
        CharSequence charSequence = this.f44403a;
        return this.f44404b.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 2);
    }
}

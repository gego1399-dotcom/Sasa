package f1;

import java.text.BreakIterator;

/* renamed from: f1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3249c extends io.sentry.config.a {

    /* renamed from: a, reason: collision with root package name */
    public final BreakIterator f44405a;

    public C3249c(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f44405a = characterInstance;
    }

    @Override // io.sentry.config.a
    public final int P(int i10) {
        return this.f44405a.following(i10);
    }

    @Override // io.sentry.config.a
    public final int V(int i10) {
        return this.f44405a.preceding(i10);
    }
}

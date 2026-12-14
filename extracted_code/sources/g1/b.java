package g1;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes3.dex */
public final class b extends MetricAffectingSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45076a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f45077b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f45076a = i10;
        this.f45077b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f45076a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f45077b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f45077b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f45076a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f45077b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f45077b);
                break;
        }
    }
}

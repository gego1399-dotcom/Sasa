package g1;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes3.dex */
public final class a extends MetricAffectingSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45074a;

    /* renamed from: b, reason: collision with root package name */
    public final float f45075b;

    public /* synthetic */ a(float f6, int i10) {
        this.f45074a = i10;
        this.f45075b = f6;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f45074a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f45075b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f45075b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f45074a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f45075b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f45075b);
                break;
        }
    }
}

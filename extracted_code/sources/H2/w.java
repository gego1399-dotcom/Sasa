package h2;

import Em.X;
import Rd.A0;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import i2.C3654a;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class w extends ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    public final v f46125b;

    /* renamed from: e, reason: collision with root package name */
    public TextPaint f46128e;

    /* renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f46124a = new Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    public short f46126c = -1;

    /* renamed from: d, reason: collision with root package name */
    public float f46127d = 1.0f;

    public w(v vVar) {
        A0.k(vVar, "rasterizer cannot be null");
        this.f46125b = vVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f6, int i12, int i13, int i14, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i10, i11, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f46128e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f46128e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            characterStyle.updateDrawState(textPaint);
                        }
                    }
                }
            }
            if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f6, i12, f6 + this.f46126c, i14, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        j.a().getClass();
        float f10 = i13;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        v vVar = this.f46125b;
        X x10 = vVar.f46122b;
        Typeface typeface = (Typeface) x10.f4421e;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) x10.f4419c, vVar.f46121a * 2, 2, f6, f10, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f46124a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        v vVar = this.f46125b;
        this.f46127d = abs / (vVar.b().a(14) != 0 ? ((ByteBuffer) r8.f46662d).getShort(r1 + r8.f46659a) : (short) 0);
        C3654a b7 = vVar.b();
        int a2 = b7.a(14);
        if (a2 != 0) {
            ((ByteBuffer) b7.f46662d).getShort(a2 + b7.f46659a);
        }
        short s6 = (short) ((vVar.b().a(12) != 0 ? ((ByteBuffer) r5.f46662d).getShort(r7 + r5.f46659a) : (short) 0) * this.f46127d);
        this.f46126c = s6;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s6;
    }
}

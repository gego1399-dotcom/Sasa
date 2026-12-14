package g1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i extends ReplacementSpan {

    /* renamed from: a, reason: collision with root package name */
    public Paint.FontMetricsInt f45094a;

    /* renamed from: b, reason: collision with root package name */
    public int f45095b;

    /* renamed from: c, reason: collision with root package name */
    public int f45096c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f45097d;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f45094a;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        Intrinsics.k("fontMetrics");
        throw null;
    }

    public final int b() {
        if (!this.f45097d) {
            j1.a.b("PlaceholderSpan is not laid out yet.");
        }
        return this.f45096c;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f6, int i12, int i13, int i14, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        this.f45097d = true;
        paint.getTextSize();
        this.f45094a = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            j1.a.a("Invalid fontMetrics: line height can not be negative.");
        }
        this.f45095b = (int) Math.ceil(BitmapDescriptorFactory.HUE_RED);
        this.f45096c = (int) Math.ceil(BitmapDescriptorFactory.HUE_RED);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            if (fontMetricsInt.ascent > (-b())) {
                fontMetricsInt.ascent = -b();
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        if (!this.f45097d) {
            j1.a.b("PlaceholderSpan is not laid out yet.");
        }
        return this.f45095b;
    }
}

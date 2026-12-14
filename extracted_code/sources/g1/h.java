package g1;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class h implements LineHeightSpan {

    /* renamed from: a, reason: collision with root package name */
    public final float f45082a;

    /* renamed from: b, reason: collision with root package name */
    public final int f45083b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f45084c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f45085d;

    /* renamed from: e, reason: collision with root package name */
    public final float f45086e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f45087f;

    /* renamed from: g, reason: collision with root package name */
    public int f45088g = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: h, reason: collision with root package name */
    public int f45089h = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: i, reason: collision with root package name */
    public int f45090i = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: j, reason: collision with root package name */
    public int f45091j = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: k, reason: collision with root package name */
    public int f45092k;

    /* renamed from: l, reason: collision with root package name */
    public int f45093l;

    public h(float f6, int i10, boolean z5, boolean z6, float f10, boolean z10) {
        this.f45082a = f6;
        this.f45083b = i10;
        this.f45084c = z5;
        this.f45085d = z6;
        this.f45086e = f10;
        this.f45087f = z10;
        if ((BitmapDescriptorFactory.HUE_RED > f10 || f10 > 1.0f) && f10 != -1.0f) {
            j1.a.b("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        int i14 = fontMetricsInt.descent;
        int i15 = fontMetricsInt.ascent;
        if (i14 - i15 <= 0) {
            return;
        }
        boolean z5 = i10 == 0;
        boolean z6 = i11 == this.f45083b;
        boolean z10 = this.f45085d;
        boolean z11 = this.f45084c;
        if (z5 && z6 && z11 && z10) {
            return;
        }
        if (this.f45088g == Integer.MIN_VALUE) {
            int i16 = i14 - i15;
            int ceil = (int) Math.ceil(this.f45082a);
            int i17 = ceil - i16;
            if (!this.f45087f || i17 > 0) {
                float f6 = this.f45086e;
                if (f6 == -1.0f) {
                    f6 = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                int ceil2 = (int) (i17 <= 0 ? Math.ceil(i17 * f6) : Math.ceil((1.0f - f6) * i17));
                int i18 = fontMetricsInt.descent;
                int i19 = ceil2 + i18;
                this.f45090i = i19;
                int i20 = i19 - ceil;
                this.f45089h = i20;
                if (z11) {
                    i20 = fontMetricsInt.ascent;
                }
                this.f45088g = i20;
                if (z10) {
                    i19 = i18;
                }
                this.f45091j = i19;
                this.f45092k = fontMetricsInt.ascent - i20;
                this.f45093l = i19 - i18;
            } else {
                int i21 = fontMetricsInt.ascent;
                this.f45089h = i21;
                int i22 = fontMetricsInt.descent;
                this.f45090i = i22;
                this.f45088g = i21;
                this.f45091j = i22;
                this.f45092k = 0;
                this.f45093l = 0;
            }
        }
        fontMetricsInt.ascent = z5 ? this.f45088g : this.f45089h;
        fontMetricsInt.descent = z6 ? this.f45091j : this.f45090i;
    }
}

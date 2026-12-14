package Nc;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f10805a;

    /* renamed from: b, reason: collision with root package name */
    public final TextPaint f10806b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10807c;

    /* renamed from: d, reason: collision with root package name */
    public int f10808d;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10814j;

    /* renamed from: e, reason: collision with root package name */
    public Layout.Alignment f10809e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f, reason: collision with root package name */
    public int f10810f = Integer.MAX_VALUE;

    /* renamed from: g, reason: collision with root package name */
    public float f10811g = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    public int f10812h = 1;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10813i = true;

    /* renamed from: k, reason: collision with root package name */
    public TextUtils.TruncateAt f10815k = null;

    public f(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f10805a = charSequence;
        this.f10806b = textPaint;
        this.f10807c = i10;
        this.f10808d = charSequence.length();
    }

    public final StaticLayout a() {
        if (this.f10805a == null) {
            this.f10805a = "";
        }
        int max = Math.max(0, this.f10807c);
        CharSequence charSequence = this.f10805a;
        int i10 = this.f10810f;
        TextPaint textPaint = this.f10806b;
        if (i10 == 1) {
            charSequence = TextUtils.ellipsize(charSequence, textPaint, max, this.f10815k);
        }
        int min = Math.min(charSequence.length(), this.f10808d);
        this.f10808d = min;
        if (this.f10814j && this.f10810f == 1) {
            this.f10809e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
        obtain.setAlignment(this.f10809e);
        obtain.setIncludePad(this.f10813i);
        obtain.setTextDirection(this.f10814j ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f10815k;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f10810f);
        float f6 = this.f10811g;
        if (f6 != 1.0f) {
            obtain.setLineSpacing(BitmapDescriptorFactory.HUE_RED, f6);
        }
        if (this.f10810f > 1) {
            obtain.setHyphenationFrequency(this.f10812h);
        }
        return obtain.build();
    }
}

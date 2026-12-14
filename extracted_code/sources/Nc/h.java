package Nc;

import android.text.TextPaint;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    public float f10818c;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f10820e;

    /* renamed from: f, reason: collision with root package name */
    public Qc.d f10821f;

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f10816a = new TextPaint(1);

    /* renamed from: b, reason: collision with root package name */
    public final Ic.b f10817b = new Ic.b(1, this);

    /* renamed from: d, reason: collision with root package name */
    public boolean f10819d = true;

    public h(Ic.f fVar) {
        this.f10820e = new WeakReference(null);
        this.f10820e = new WeakReference(fVar);
    }

    public final float a(String str) {
        if (!this.f10819d) {
            return this.f10818c;
        }
        TextPaint textPaint = this.f10816a;
        this.f10818c = str == null ? BitmapDescriptorFactory.HUE_RED : textPaint.measureText((CharSequence) str, 0, str.length());
        if (str != null) {
            Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f10819d = false;
        return this.f10818c;
    }
}

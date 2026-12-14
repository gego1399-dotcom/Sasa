package g1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* loaded from: classes3.dex */
public final class j extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final int f45098a;

    /* renamed from: b, reason: collision with root package name */
    public final float f45099b;

    /* renamed from: c, reason: collision with root package name */
    public final float f45100c;

    /* renamed from: d, reason: collision with root package name */
    public final float f45101d;

    public j(int i10, float f6, float f10, float f11) {
        this.f45098a = i10;
        this.f45099b = f6;
        this.f45100c = f10;
        this.f45101d = f11;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f45101d, this.f45099b, this.f45100c, this.f45098a);
    }
}

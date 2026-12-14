package n1;

import A0.O;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.d;
import com.deliveryhero.perseus.e;
import h0.F;
import h0.InterfaceC3475b0;
import l1.j;
import z0.C5367e;

/* renamed from: n1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4337b extends CharacterStyle implements UpdateAppearance {

    /* renamed from: a, reason: collision with root package name */
    public final O f52136a;

    /* renamed from: b, reason: collision with root package name */
    public final float f52137b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3475b0 f52138c = d.j(new C5367e(9205357640488583168L));

    /* renamed from: d, reason: collision with root package name */
    public final F f52139d = d.e(new e(18, this));

    public C4337b(O o3, float f6) {
        this.f52136a = o3;
        this.f52137b = f6;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        j.b(textPaint, this.f52137b);
        textPaint.setShader((Shader) this.f52139d.getValue());
    }
}

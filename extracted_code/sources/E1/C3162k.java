package e1;

import android.os.Build;
import android.text.BoringLayout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import kotlin.collections.C4073c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e1.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3162k {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f43876a;

    /* renamed from: b, reason: collision with root package name */
    public final TextPaint f43877b;

    /* renamed from: c, reason: collision with root package name */
    public final int f43878c;

    /* renamed from: d, reason: collision with root package name */
    public float f43879d = Float.NaN;

    /* renamed from: e, reason: collision with root package name */
    public float f43880e = Float.NaN;

    /* renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f43881f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f43882g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f43883h;

    public C3162k(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f43876a = charSequence;
        this.f43877b = textPaint;
        this.f43878c = i10;
    }

    public final BoringLayout.Metrics a() {
        if (!this.f43882g) {
            TextDirectionHeuristic a2 = AbstractC3169r.a(this.f43878c);
            int i10 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f43876a;
            TextPaint textPaint = this.f43877b;
            this.f43881f = i10 >= 33 ? AbstractC3155d.a(charSequence, textPaint, a2) : !a2.isRtl(charSequence, 0, charSequence.length()) ? BoringLayout.isBoring(charSequence, textPaint, null) : null;
            this.f43882g = true;
        }
        return this.f43881f;
    }

    public final CharSequence b() {
        CharacterStyle[] characterStyleArr;
        CharSequence charSequence = this.f43883h;
        if (charSequence != null) {
            Intrinsics.checkNotNull(charSequence);
            return charSequence;
        }
        CharSequence charSequence2 = this.f43876a;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence2;
            if (AbstractC3165n.f(spanned, CharacterStyle.class) && (characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, charSequence2.length(), CharacterStyle.class)) != null && characterStyleArr.length != 0) {
                C4073c g8 = A.g(characterStyleArr);
                SpannableString spannableString = null;
                while (g8.hasNext()) {
                    CharacterStyle characterStyle = (CharacterStyle) g8.next();
                    if (!(characterStyle instanceof MetricAffectingSpan)) {
                        if (spannableString == null) {
                            spannableString = new SpannableString(charSequence2);
                        }
                        spannableString.removeSpan(characterStyle);
                    }
                }
                if (spannableString != null) {
                    charSequence2 = spannableString;
                }
            }
        }
        this.f43883h = charSequence2;
        return charSequence2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (e1.AbstractC3165n.f(r2, g1.e.class) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (r3.getLetterSpacing() == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float c() {
        /*
            r6 = this;
            float r0 = r6.f43879d
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb
            float r0 = r6.f43879d
            return r0
        Lb:
            android.text.BoringLayout$Metrics r0 = r6.a()
            if (r0 == 0) goto L14
            int r0 = r0.width
            goto L15
        L14:
            r0 = -1
        L15:
            float r0 = (float) r0
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            android.text.TextPaint r3 = r6.f43877b
            if (r2 >= 0) goto L34
            java.lang.CharSequence r0 = r6.b()
            int r0 = r0.length()
            java.lang.CharSequence r2 = r6.b()
            r4 = 0
            float r0 = android.text.Layout.getDesiredWidth(r2, r4, r0, r3)
            double r4 = (double) r0
            double r4 = java.lang.Math.ceil(r4)
            float r0 = (float) r4
        L34:
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 != 0) goto L39
            goto L5d
        L39:
            java.lang.CharSequence r2 = r6.f43876a
            boolean r4 = r2 instanceof android.text.Spanned
            if (r4 == 0) goto L51
            android.text.Spanned r2 = (android.text.Spanned) r2
            java.lang.Class<g1.f> r4 = g1.f.class
            boolean r4 = e1.AbstractC3165n.f(r2, r4)
            if (r4 != 0) goto L5a
            java.lang.Class<g1.e> r4 = g1.e.class
            boolean r2 = e1.AbstractC3165n.f(r2, r4)
            if (r2 != 0) goto L5a
        L51:
            float r2 = r3.getLetterSpacing()
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L5a
            goto L5d
        L5a:
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
        L5d:
            r6.f43879d = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.C3162k.c():float");
    }
}

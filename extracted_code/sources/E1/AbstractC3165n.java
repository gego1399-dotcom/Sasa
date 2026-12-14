package e1;

import B.F;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import f1.InterfaceC3250d;
import java.text.Bidi;
import kotlin.collections.ArraysKt;
import kotlin.collections.C4073c;
import kotlin.jvm.internal.A;

/* renamed from: e1.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3165n {
    public static StaticLayout a(CharSequence charSequence, TextPaint textPaint, int i10, int i11, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i12, TextUtils.TruncateAt truncateAt, int i13, int i14, boolean z5, int i15, int i16, int i17, int i18) {
        if (i11 < 0) {
            j1.a.a("invalid start value");
        }
        int length = charSequence.length();
        if (i11 < 0 || i11 > length) {
            j1.a.a("invalid end value");
        }
        if (i12 < 0) {
            j1.a.a("invalid maxLines value");
        }
        if (i10 < 0) {
            j1.a.a("invalid width value");
        }
        if (i13 < 0) {
            j1.a.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, i11, textPaint, i10);
        obtain.setTextDirection(textDirectionHeuristic);
        obtain.setAlignment(alignment);
        obtain.setMaxLines(i12);
        obtain.setEllipsize(truncateAt);
        obtain.setEllipsizedWidth(i13);
        obtain.setLineSpacing(BitmapDescriptorFactory.HUE_RED, 1.0f);
        obtain.setIncludePad(z5);
        obtain.setBreakStrategy(i15);
        obtain.setHyphenationFrequency(i18);
        obtain.setIndents(null, null);
        int i19 = Build.VERSION.SDK_INT;
        obtain.setJustificationMode(i14);
        if (i19 >= 28) {
            AbstractC3163l.a(obtain);
        }
        if (i19 >= 33) {
            AbstractC3155d.d(obtain, i16, i17);
        }
        if (i19 >= 35) {
            AbstractC3164m.a(obtain);
        }
        return obtain.build();
    }

    public static final Rect b(TextPaint textPaint, CharSequence charSequence, int i10, int i11) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i10 - 1, i11, MetricAffectingSpan.class) != i11) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i10 < i11) {
                    int nextSpanTransition = spanned.nextSpanTransition(i10, i11, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i10, nextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    C4073c g8 = A.g(metricAffectingSpanArr);
                    while (g8.hasNext()) {
                        MetricAffectingSpan metricAffectingSpan = (MetricAffectingSpan) g8.next();
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        AbstractC3156e.j(textPaint2, charSequence, i10, nextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i10, nextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i10 = nextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC3156e.j(textPaint, charSequence, i10, i11, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i10, i11, rect3);
        return rect3;
    }

    public static final float c(int i10, int i11, float[] fArr) {
        return fArr[((i10 - i11) * 2) + 1];
    }

    public static final int d(Layout layout, int i10, boolean z5) {
        if (i10 <= 0) {
            return 0;
        }
        if (i10 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i10);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i10 || lineEnd == i10) {
            if (lineStart == i10) {
                if (z5) {
                    return lineForOffset - 1;
                }
            } else if (!z5) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    public static final int e(C3168q c3168q, Layout layout, Km.f fVar, int i10, RectF rectF, InterfaceC3250d interfaceC3250d, F f6, boolean z5) {
        C3161j[] c3161jArr;
        int i11;
        C3161j[] c3161jArr2;
        int i12;
        int f10;
        int i13;
        int i14;
        int d7;
        Bidi createLineBidi;
        boolean z6;
        float a2;
        float a10;
        float f11;
        int lineTop = layout.getLineTop(i10);
        int lineBottom = layout.getLineBottom(i10);
        int lineStart = layout.getLineStart(i10);
        int lineEnd = layout.getLineEnd(i10);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i15 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i15];
        Layout layout2 = c3168q.f43892f;
        int lineStart2 = layout2.getLineStart(i10);
        int f12 = c3168q.f(i10);
        if (i15 < (f12 - lineStart2) * 2) {
            j1.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        Z0.g gVar = new Z0.g(c3168q);
        boolean z10 = false;
        boolean z11 = layout2.getParagraphDirection(i10) == 1;
        int i16 = 0;
        while (lineStart2 < f12) {
            boolean isRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z11 && !isRtlCharAt) {
                a2 = gVar.a(lineStart2, z10, z10, true);
                f11 = gVar.a(lineStart2 + 1, true, true, true);
                z6 = z11;
            } else if (z11 && isRtlCharAt) {
                z6 = z11;
                f11 = gVar.a(lineStart2, false, false, false);
                a2 = gVar.a(lineStart2 + 1, true, true, false);
            } else {
                z6 = z11;
                if (isRtlCharAt) {
                    a10 = gVar.a(lineStart2, false, false, true);
                    a2 = gVar.a(lineStart2 + 1, true, true, true);
                } else {
                    a2 = gVar.a(lineStart2, false, false, false);
                    a10 = gVar.a(lineStart2 + 1, true, true, false);
                }
                f11 = a10;
            }
            fArr[i16] = a2;
            fArr[i16 + 1] = f11;
            i16 += 2;
            lineStart2++;
            z11 = z6;
            z10 = false;
        }
        Layout layout3 = (Layout) fVar.f9360b;
        int lineStart3 = layout3.getLineStart(i10);
        int lineEnd2 = layout3.getLineEnd(i10);
        int B10 = fVar.B(lineStart3, false);
        int C9 = fVar.C(B10);
        int i17 = lineStart3 - C9;
        int i18 = lineEnd2 - C9;
        Bidi r5 = fVar.r(B10);
        if (r5 == null || (createLineBidi = r5.createLineBidi(i17, i18)) == null) {
            c3161jArr = new C3161j[]{new C3161j(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = createLineBidi.getRunCount();
            c3161jArr = new C3161j[runCount];
            int i19 = 0;
            while (i19 < runCount) {
                int i20 = runCount;
                c3161jArr[i19] = new C3161j(createLineBidi.getRunStart(i19) + lineStart3, createLineBidi.getRunLimit(i19) + lineStart3, createLineBidi.getRunLevel(i19) % 2 == 1);
                i19++;
                runCount = i20;
            }
        }
        Qj.e K5 = z5 ? ArraysKt.K(c3161jArr) : new Qj.e(c3161jArr.length - 1, 0, -1);
        int i21 = K5.f12957a;
        int i22 = K5.f12958b;
        int i23 = K5.f12959c;
        if ((i23 <= 0 || i21 > i22) && (i23 >= 0 || i22 > i21)) {
            return -1;
        }
        while (true) {
            C3161j c3161j = c3161jArr[i21];
            boolean z12 = c3161j.f43875c;
            int i24 = c3161j.f43873a;
            int i25 = c3161j.f43874b;
            float f13 = z12 ? fArr[((i25 - 1) - lineStart) * 2] : fArr[(i24 - lineStart) * 2];
            float c2 = z12 ? c(i24, lineStart, fArr) : c(i25 - 1, lineStart, fArr);
            if (z5) {
                float f14 = rectF.left;
                if (c2 >= f14) {
                    i11 = i23;
                    float f15 = rectF.right;
                    if (f13 <= f15) {
                        if ((z12 || f14 > f13) && (!z12 || f15 < c2)) {
                            int i26 = i25;
                            int i27 = i24;
                            while (true) {
                                i13 = i26;
                                if (i26 - i27 <= 1) {
                                    break;
                                }
                                int i28 = (i13 + i27) / 2;
                                float f16 = fArr[(i28 - lineStart) * 2];
                                if ((z12 || f16 <= rectF.left) && (!z12 || f16 >= rectF.right)) {
                                    i26 = i13;
                                    i27 = i28;
                                } else {
                                    i26 = i28;
                                }
                            }
                            i14 = z12 ? i13 : i27;
                        } else {
                            i14 = i24;
                        }
                        int f17 = interfaceC3250d.f(i14);
                        if (f17 != -1 && (d7 = interfaceC3250d.d(f17)) < i25) {
                            if (d7 >= i24) {
                                i24 = d7;
                            }
                            if (f17 > i25) {
                                f17 = i25;
                            }
                            c3161jArr2 = c3161jArr;
                            RectF rectF2 = new RectF(BitmapDescriptorFactory.HUE_RED, lineTop, BitmapDescriptorFactory.HUE_RED, lineBottom);
                            int i29 = f17;
                            while (true) {
                                rectF2.left = z12 ? fArr[((i29 - 1) - lineStart) * 2] : fArr[(i24 - lineStart) * 2];
                                rectF2.right = z12 ? c(i24, lineStart, fArr) : c(i29 - 1, lineStart, fArr);
                                if (!((Boolean) f6.invoke(rectF2, rectF)).booleanValue()) {
                                    i24 = interfaceC3250d.b(i24);
                                    if (i24 == -1 || i24 >= i25) {
                                        break;
                                    }
                                    i29 = interfaceC3250d.f(i24);
                                    if (i29 > i25) {
                                        i29 = i25;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i24 = -1;
                        }
                    }
                } else {
                    i11 = i23;
                }
                c3161jArr2 = c3161jArr;
                i24 = -1;
            } else {
                i11 = i23;
                c3161jArr2 = c3161jArr;
                float f18 = rectF.left;
                if (c2 >= f18) {
                    float f19 = rectF.right;
                    if (f13 <= f19) {
                        if ((z12 || f19 < c2) && (!z12 || f18 > f13)) {
                            int i30 = i25;
                            int i31 = i24;
                            while (i30 - i31 > 1) {
                                int i32 = (i30 + i31) / 2;
                                float f20 = fArr[(i32 - lineStart) * 2];
                                int i33 = i30;
                                if ((z12 || f20 <= rectF.right) && (!z12 || f20 >= rectF.left)) {
                                    i30 = i33;
                                    i31 = i32;
                                } else {
                                    i30 = i32;
                                }
                            }
                            i12 = z12 ? i30 : i31;
                        } else {
                            i12 = i25 - 1;
                        }
                        int d8 = interfaceC3250d.d(i12 + 1);
                        if (d8 != -1 && (f10 = interfaceC3250d.f(d8)) > i24) {
                            if (d8 < i24) {
                                d8 = i24;
                            }
                            if (f10 <= i25) {
                                i25 = f10;
                            }
                            RectF rectF3 = new RectF(BitmapDescriptorFactory.HUE_RED, lineTop, BitmapDescriptorFactory.HUE_RED, lineBottom);
                            int i34 = d8;
                            while (true) {
                                rectF3.left = z12 ? fArr[((i25 - 1) - lineStart) * 2] : fArr[(i34 - lineStart) * 2];
                                rectF3.right = z12 ? c(i34, lineStart, fArr) : c(i25 - 1, lineStart, fArr);
                                if (!((Boolean) f6.invoke(rectF3, rectF)).booleanValue()) {
                                    i25 = interfaceC3250d.m(i25);
                                    if (i25 == -1 || i25 <= i24) {
                                        break;
                                    }
                                    i34 = interfaceC3250d.d(i25);
                                    if (i34 < i24) {
                                        i34 = i24;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
                i25 = -1;
                i24 = i25;
            }
            if (i24 >= 0) {
                return i24;
            }
            if (i21 == i22) {
                return -1;
            }
            i21 += i11;
            i23 = i11;
            c3161jArr = c3161jArr2;
        }
    }

    public static final boolean f(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }
}

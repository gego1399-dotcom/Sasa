package androidx.media3.ui;

import B2.a;
import B2.b;
import B2.g;
import U3.c;
import U3.d;
import U3.j;
import U3.n;
import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.k;

/* loaded from: classes3.dex */
public final class SubtitleView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public List f21874a;

    /* renamed from: b, reason: collision with root package name */
    public d f21875b;

    /* renamed from: c, reason: collision with root package name */
    public float f21876c;

    /* renamed from: d, reason: collision with root package name */
    public float f21877d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f21878e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21879f;

    /* renamed from: g, reason: collision with root package name */
    public int f21880g;

    /* renamed from: h, reason: collision with root package name */
    public j f21881h;

    /* renamed from: i, reason: collision with root package name */
    public View f21882i;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21874a = Collections.EMPTY_LIST;
        this.f21875b = d.f16021g;
        this.f21876c = 0.0533f;
        this.f21877d = 0.08f;
        this.f21878e = true;
        this.f21879f = true;
        c cVar = new c(context, 0);
        this.f21881h = cVar;
        this.f21882i = cVar;
        addView(cVar);
        this.f21880g = 1;
    }

    private List<b> getCuesWithStylingPreferencesApplied() {
        if (this.f21878e && this.f21879f) {
            return this.f21874a;
        }
        ArrayList arrayList = new ArrayList(this.f21874a.size());
        for (int i10 = 0; i10 < this.f21874a.size(); i10++) {
            a a2 = ((b) this.f21874a.get(i10)).a();
            if (!this.f21878e) {
                a2.n = false;
                CharSequence charSequence = a2.f1409a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        a2.f1409a = SpannableString.valueOf(charSequence);
                        a2.f1410b = null;
                    }
                    CharSequence charSequence2 = a2.f1409a;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof g)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                k.S(a2);
            } else if (!this.f21879f) {
                k.S(a2);
            }
            arrayList.add(a2.a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private d getUserCaptionStyle() {
        boolean isInEditMode = isInEditMode();
        d dVar = d.f16021g;
        if (isInEditMode) {
            return dVar;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        if (captioningManager != null && captioningManager.isEnabled()) {
            CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
            dVar = new d(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
        }
        return dVar;
    }

    private <T extends View & j> void setView(T t9) {
        removeView(this.f21882i);
        View view = this.f21882i;
        if (view instanceof n) {
            ((n) view).f16075b.destroy();
        }
        this.f21882i = t9;
        this.f21881h = t9;
        addView(t9);
    }

    public final void a() {
        this.f21881h.a(getCuesWithStylingPreferencesApplied(), this.f21875b, this.f21876c, this.f21877d);
    }

    public void setApplyEmbeddedFontSizes(boolean z5) {
        this.f21879f = z5;
        a();
    }

    public void setApplyEmbeddedStyles(boolean z5) {
        this.f21878e = z5;
        a();
    }

    public void setBottomPaddingFraction(float f6) {
        this.f21877d = f6;
        a();
    }

    public void setCues(List<b> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f21874a = list;
        a();
    }

    public void setFractionalTextSize(float f6) {
        this.f21876c = f6;
        a();
    }

    public void setStyle(d dVar) {
        this.f21875b = dVar;
        a();
    }

    public void setViewType(int i10) {
        if (this.f21880g == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new c(getContext(), 0));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new n(getContext()));
        }
        this.f21880g = i10;
    }
}

package com.google.android.material.snackbar;

import Ol.d;
import R1.W;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.talabat.R;
import java.util.WeakHashMap;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public TextView f31384a;

    /* renamed from: b, reason: collision with root package name */
    public Button f31385b;

    /* renamed from: c, reason: collision with root package name */
    public int f31386c;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d.M(context, R.attr.motionEasingEmphasizedInterpolator, AbstractC5415a.f59144b);
    }

    public final boolean a(int i10, int i11, int i12) {
        boolean z5;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f31384a.getPaddingTop() == i11 && this.f31384a.getPaddingBottom() == i12) {
            return z5;
        }
        TextView textView = this.f31384a;
        WeakHashMap weakHashMap = W.f13115a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i11, textView.getPaddingEnd(), i12);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i11, textView.getPaddingRight(), i12);
        return true;
    }

    public Button getActionView() {
        return this.f31385b;
    }

    public TextView getMessageView() {
        return this.f31384a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f31384a = (TextView) findViewById(R.id.snackbar_text);
        this.f31385b = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f31384a.getLayout();
        boolean z5 = layout != null && layout.getLineCount() > 1;
        if (!z5 || this.f31386c <= 0 || this.f31385b.getMeasuredWidth() <= this.f31386c) {
            if (!z5) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f31386c = i10;
    }
}

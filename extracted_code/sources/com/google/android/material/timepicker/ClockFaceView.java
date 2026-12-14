package com.google.android.material.timepicker;

import A1.m;
import H1.l;
import R1.W;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.j;
import org.mp4parser.boxes.iso14496.part12.FreeSpaceBox;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
class ClockFaceView extends e implements d {

    /* renamed from: A, reason: collision with root package name */
    public final int f31464A;

    /* renamed from: B, reason: collision with root package name */
    public final int f31465B;

    /* renamed from: C, reason: collision with root package name */
    public final int f31466C;

    /* renamed from: D, reason: collision with root package name */
    public final int f31467D;

    /* renamed from: E, reason: collision with root package name */
    public final String[] f31468E;

    /* renamed from: F, reason: collision with root package name */
    public float f31469F;

    /* renamed from: G, reason: collision with root package name */
    public final ColorStateList f31470G;

    /* renamed from: s, reason: collision with root package name */
    public final ClockHandView f31471s;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f31472t;
    public final RectF u;

    /* renamed from: v, reason: collision with root package name */
    public final Rect f31473v;

    /* renamed from: w, reason: collision with root package name */
    public final SparseArray f31474w;

    /* renamed from: x, reason: collision with root package name */
    public final c f31475x;

    /* renamed from: y, reason: collision with root package name */
    public final int[] f31476y;

    /* renamed from: z, reason: collision with root package name */
    public final float[] f31477z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31472t = new Rect();
        this.u = new RectF();
        this.f31473v = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.f31474w = sparseArray;
        this.f31477z = new float[]{BitmapDescriptorFactory.HUE_RED, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58500g, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList G5 = j.G(context, obtainStyledAttributes, 1);
        this.f31470G = G5;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f31471s = clockHandView;
        this.f31464A = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = G5.getColorForState(new int[]{android.R.attr.state_selected}, G5.getDefaultColor());
        this.f31476y = new int[]{colorForState, colorForState, G5.getDefaultColor()};
        clockHandView.f31480c.add(this);
        int defaultColor = l.a(context.getResources(), R.color.material_timepicker_clockface, context.getTheme()).getDefaultColor();
        ColorStateList G10 = j.G(context, obtainStyledAttributes, 0);
        setBackgroundColor(G10 != null ? G10.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f31475x = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f31468E = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z5 = false;
        for (int i10 = 0; i10 < Math.max(this.f31468E.length, size); i10++) {
            TextView textView = (TextView) sparseArray.get(i10);
            if (i10 >= this.f31468E.length) {
                removeView(textView);
                sparseArray.remove(i10);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i10, textView);
                    addView(textView);
                }
                textView.setText(this.f31468E[i10]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i10));
                int i11 = (i10 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i11));
                z5 = i11 > 1 ? true : z5;
                W.l(textView, this.f31475x);
                textView.setTextColor(this.f31470G);
            }
        }
        ClockHandView clockHandView2 = this.f31471s;
        if (clockHandView2.f31479b && !z5) {
            clockHandView2.m = 1;
        }
        clockHandView2.f31479b = z5;
        clockHandView2.invalidate();
        this.f31465B = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f31466C = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f31467D = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.e
    public final void e() {
        m mVar = new m();
        mVar.b(this);
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != R.id.circle_center && !FreeSpaceBox.TYPE.equals(childAt.getTag())) {
                int i11 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!hashMap.containsKey(i11)) {
                    hashMap.put(i11, new ArrayList());
                }
                ((List) hashMap.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List list = (List) entry.getValue();
            int round = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f31496q * 0.66f) : this.f31496q;
            Iterator it = list.iterator();
            float f6 = BitmapDescriptorFactory.HUE_RED;
            while (it.hasNext()) {
                int id2 = ((View) it.next()).getId();
                Integer valueOf = Integer.valueOf(id2);
                HashMap hashMap2 = mVar.f507c;
                if (!hashMap2.containsKey(valueOf)) {
                    hashMap2.put(Integer.valueOf(id2), new A1.h());
                }
                A1.i iVar = ((A1.h) hashMap2.get(Integer.valueOf(id2))).f422d;
                iVar.f478w = R.id.circle_center;
                iVar.f479x = round;
                iVar.f480y = f6;
                f6 += 360.0f / list.size();
            }
        }
        mVar.a(this);
        setConstraintSet(null);
        requestLayout();
        int i12 = 0;
        while (true) {
            SparseArray sparseArray = this.f31474w;
            if (i12 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i12)).setVisibility(0);
            i12++;
        }
    }

    public final void f() {
        SparseArray sparseArray;
        Rect rect;
        RectF rectF;
        RectF rectF2 = this.f31471s.f31484g;
        float f6 = Float.MAX_VALUE;
        TextView textView = null;
        int i10 = 0;
        while (true) {
            sparseArray = this.f31474w;
            int size = sparseArray.size();
            rect = this.f31472t;
            rectF = this.u;
            if (i10 >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float height = rectF.height() * rectF.width();
                if (height < f6) {
                    textView = textView2;
                    f6 = height;
                }
            }
            i10++;
        }
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            TextView textView3 = (TextView) sparseArray.get(i11);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                textView3.getLineBounds(0, this.f31473v);
                rectF.inset(r8.left, r8.top);
                textView3.getPaint().setShader(!RectF.intersects(rectF2, rectF) ? null : new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f31476y, this.f31477z, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f31468E.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        super.onLayout(z5, i10, i11, i12, i13);
        f();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int max = (int) (this.f31467D / Math.max(Math.max(this.f31465B / displayMetrics.heightPixels, this.f31466C / displayMetrics.widthPixels), 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        setMeasuredDimension(max, max);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }
}

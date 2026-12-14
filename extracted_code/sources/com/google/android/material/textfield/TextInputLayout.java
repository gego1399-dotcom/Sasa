package com.google.android.material.textfield;

import A.B;
import Dc.b;
import Dl.c;
import Fi.N;
import H1.l;
import R1.P;
import R1.W;
import Rh.C;
import Rj.J;
import Tc.e;
import Tc.f;
import Tc.g;
import Tc.j;
import Wc.m;
import Wc.p;
import Wc.q;
import Wc.t;
import Wc.v;
import Wc.w;
import Wc.x;
import Wc.y;
import a.AbstractC1046a;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AbstractC1249q0;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C1255u;
import androidx.customview.view.AbsSavedState;
import com.google.android.gms.auth.api.signin.internal.i;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.internal.CheckableImageButton;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import kc.d;
import x8.AbstractC5192a;
import y4.C5315h;
import yc.AbstractC5339a;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: r1, reason: collision with root package name */
    public static final int[][] f31387r1 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* renamed from: A, reason: collision with root package name */
    public ColorStateList f31388A;

    /* renamed from: B, reason: collision with root package name */
    public ColorStateList f31389B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f31390C;

    /* renamed from: D, reason: collision with root package name */
    public CharSequence f31391D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f31392E;

    /* renamed from: F, reason: collision with root package name */
    public g f31393F;

    /* renamed from: G, reason: collision with root package name */
    public g f31394G;

    /* renamed from: H, reason: collision with root package name */
    public StateListDrawable f31395H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f31396I;

    /* renamed from: J, reason: collision with root package name */
    public g f31397J;

    /* renamed from: K, reason: collision with root package name */
    public g f31398K;

    /* renamed from: L, reason: collision with root package name */
    public j f31399L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f31400M;

    /* renamed from: N, reason: collision with root package name */
    public final int f31401N;

    /* renamed from: O, reason: collision with root package name */
    public int f31402O;

    /* renamed from: O0, reason: collision with root package name */
    public final Rect f31403O0;

    /* renamed from: P, reason: collision with root package name */
    public int f31404P;

    /* renamed from: P0, reason: collision with root package name */
    public final RectF f31405P0;

    /* renamed from: Q, reason: collision with root package name */
    public int f31406Q;

    /* renamed from: Q0, reason: collision with root package name */
    public Typeface f31407Q0;

    /* renamed from: R, reason: collision with root package name */
    public int f31408R;

    /* renamed from: R0, reason: collision with root package name */
    public ColorDrawable f31409R0;

    /* renamed from: S, reason: collision with root package name */
    public int f31410S;

    /* renamed from: S0, reason: collision with root package name */
    public int f31411S0;

    /* renamed from: T, reason: collision with root package name */
    public int f31412T;

    /* renamed from: T0, reason: collision with root package name */
    public final LinkedHashSet f31413T0;

    /* renamed from: U0, reason: collision with root package name */
    public ColorDrawable f31414U0;

    /* renamed from: V, reason: collision with root package name */
    public int f31415V;
    public int V0;

    /* renamed from: W, reason: collision with root package name */
    public final Rect f31416W;

    /* renamed from: W0, reason: collision with root package name */
    public Drawable f31417W0;

    /* renamed from: X0, reason: collision with root package name */
    public ColorStateList f31418X0;

    /* renamed from: Y0, reason: collision with root package name */
    public ColorStateList f31419Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public int f31420Z0;

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f31421a;

    /* renamed from: a1, reason: collision with root package name */
    public int f31422a1;

    /* renamed from: b, reason: collision with root package name */
    public final v f31423b;

    /* renamed from: b1, reason: collision with root package name */
    public int f31424b1;

    /* renamed from: c, reason: collision with root package name */
    public final m f31425c;

    /* renamed from: c1, reason: collision with root package name */
    public ColorStateList f31426c1;

    /* renamed from: d, reason: collision with root package name */
    public EditText f31427d;

    /* renamed from: d1, reason: collision with root package name */
    public int f31428d1;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f31429e;

    /* renamed from: e1, reason: collision with root package name */
    public int f31430e1;

    /* renamed from: f, reason: collision with root package name */
    public int f31431f;

    /* renamed from: f1, reason: collision with root package name */
    public int f31432f1;

    /* renamed from: g, reason: collision with root package name */
    public int f31433g;

    /* renamed from: g1, reason: collision with root package name */
    public int f31434g1;

    /* renamed from: h, reason: collision with root package name */
    public int f31435h;

    /* renamed from: h1, reason: collision with root package name */
    public int f31436h1;

    /* renamed from: i, reason: collision with root package name */
    public int f31437i;

    /* renamed from: i1, reason: collision with root package name */
    public int f31438i1;

    /* renamed from: j, reason: collision with root package name */
    public final q f31439j;

    /* renamed from: j1, reason: collision with root package name */
    public boolean f31440j1;

    /* renamed from: k, reason: collision with root package name */
    public boolean f31441k;

    /* renamed from: k1, reason: collision with root package name */
    public final Nc.a f31442k1;

    /* renamed from: l, reason: collision with root package name */
    public int f31443l;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f31444l1;
    public boolean m;

    /* renamed from: m1, reason: collision with root package name */
    public boolean f31445m1;
    public y n;

    /* renamed from: n1, reason: collision with root package name */
    public ValueAnimator f31446n1;

    /* renamed from: o, reason: collision with root package name */
    public AppCompatTextView f31447o;

    /* renamed from: o1, reason: collision with root package name */
    public boolean f31448o1;

    /* renamed from: p, reason: collision with root package name */
    public int f31449p;
    public boolean p1;

    /* renamed from: q, reason: collision with root package name */
    public int f31450q;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f31451q1;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f31452r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f31453s;

    /* renamed from: t, reason: collision with root package name */
    public AppCompatTextView f31454t;
    public ColorStateList u;

    /* renamed from: v, reason: collision with root package name */
    public int f31455v;

    /* renamed from: w, reason: collision with root package name */
    public C5315h f31456w;

    /* renamed from: x, reason: collision with root package name */
    public C5315h f31457x;

    /* renamed from: y, reason: collision with root package name */
    public ColorStateList f31458y;

    /* renamed from: z, reason: collision with root package name */
    public ColorStateList f31459z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public CharSequence f31460c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f31461d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f31460c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f31461d = parcel.readInt() == 1;
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f31460c) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f31460c, parcel, i10);
            parcel.writeInt(this.f31461d ? 1 : 0);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(Yc.a.a(context, attributeSet, com.talabat.R.attr.textInputStyle, com.talabat.R.style.Widget_Design_TextInputLayout), attributeSet, com.talabat.R.attr.textInputStyle);
        this.f31431f = -1;
        this.f31433g = -1;
        this.f31435h = -1;
        this.f31437i = -1;
        this.f31439j = new q(this);
        this.n = new Sd.a(8);
        this.f31416W = new Rect();
        this.f31403O0 = new Rect();
        this.f31405P0 = new RectF();
        this.f31413T0 = new LinkedHashSet();
        Nc.a aVar = new Nc.a(this);
        this.f31442k1 = aVar;
        this.f31451q1 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f31421a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = AbstractC5415a.f59143a;
        aVar.f10761Q = linearInterpolator;
        aVar.h(false);
        aVar.f10760P = linearInterpolator;
        aVar.h(false);
        if (aVar.f10781g != 8388659) {
            aVar.f10781g = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START;
            aVar.h(false);
        }
        Nc.j.a(context2, attributeSet, com.talabat.R.attr.textInputStyle, com.talabat.R.style.Widget_Design_TextInputLayout);
        int[] iArr = AbstractC5339a.f58492E;
        Nc.j.b(context2, attributeSet, iArr, com.talabat.R.attr.textInputStyle, com.talabat.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.talabat.R.attr.textInputStyle, com.talabat.R.style.Widget_Design_TextInputLayout);
        i iVar = new i(context2, obtainStyledAttributes);
        v vVar = new v(this, iVar);
        this.f31423b = vVar;
        this.f31390C = obtainStyledAttributes.getBoolean(48, true);
        setHint(obtainStyledAttributes.getText(4));
        this.f31445m1 = obtainStyledAttributes.getBoolean(47, true);
        this.f31444l1 = obtainStyledAttributes.getBoolean(42, true);
        if (obtainStyledAttributes.hasValue(6)) {
            setMinEms(obtainStyledAttributes.getInt(6, -1));
        } else if (obtainStyledAttributes.hasValue(3)) {
            setMinWidth(obtainStyledAttributes.getDimensionPixelSize(3, -1));
        }
        if (obtainStyledAttributes.hasValue(5)) {
            setMaxEms(obtainStyledAttributes.getInt(5, -1));
        } else if (obtainStyledAttributes.hasValue(2)) {
            setMaxWidth(obtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.f31399L = j.b(context2, attributeSet, com.talabat.R.attr.textInputStyle, com.talabat.R.style.Widget_Design_TextInputLayout).a();
        this.f31401N = context2.getResources().getDimensionPixelOffset(com.talabat.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f31404P = obtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.f31408R = obtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.talabat.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f31410S = obtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.talabat.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f31406Q = this.f31408R;
        float dimension = obtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = obtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = obtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = obtainStyledAttributes.getDimension(11, -1.0f);
        c e10 = this.f31399L.e();
        if (dimension >= BitmapDescriptorFactory.HUE_RED) {
            e10.f3587e = new Tc.a(dimension);
        }
        if (dimension2 >= BitmapDescriptorFactory.HUE_RED) {
            e10.f3588f = new Tc.a(dimension2);
        }
        if (dimension3 >= BitmapDescriptorFactory.HUE_RED) {
            e10.f3589g = new Tc.a(dimension3);
        }
        if (dimension4 >= BitmapDescriptorFactory.HUE_RED) {
            e10.f3590h = new Tc.a(dimension4);
        }
        this.f31399L = e10.a();
        ColorStateList H4 = kotlin.jvm.internal.j.H(context2, iVar, 7);
        if (H4 != null) {
            int defaultColor = H4.getDefaultColor();
            this.f31428d1 = defaultColor;
            this.f31415V = defaultColor;
            if (H4.isStateful()) {
                this.f31430e1 = H4.getColorForState(new int[]{-16842910}, -1);
                this.f31432f1 = H4.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f31434g1 = H4.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f31432f1 = this.f31428d1;
                ColorStateList a2 = l.a(context2.getResources(), com.talabat.R.color.mtrl_filled_background_color, context2.getTheme());
                this.f31430e1 = a2.getColorForState(new int[]{-16842910}, -1);
                this.f31434g1 = a2.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f31415V = 0;
            this.f31428d1 = 0;
            this.f31430e1 = 0;
            this.f31432f1 = 0;
            this.f31434g1 = 0;
        }
        if (obtainStyledAttributes.hasValue(1)) {
            ColorStateList x10 = iVar.x(1);
            this.f31419Y0 = x10;
            this.f31418X0 = x10;
        }
        ColorStateList H10 = kotlin.jvm.internal.j.H(context2, iVar, 14);
        this.f31424b1 = obtainStyledAttributes.getColor(14, 0);
        this.f31420Z0 = context2.getColor(com.talabat.R.color.mtrl_textinput_default_box_stroke_color);
        this.f31436h1 = context2.getColor(com.talabat.R.color.mtrl_textinput_disabled_color);
        this.f31422a1 = context2.getColor(com.talabat.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (H10 != null) {
            setBoxStrokeColorStateList(H10);
        }
        if (obtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(kotlin.jvm.internal.j.H(context2, iVar, 15));
        }
        if (obtainStyledAttributes.getResourceId(49, -1) != -1) {
            setHintTextAppearance(obtainStyledAttributes.getResourceId(49, 0));
        }
        this.f31388A = iVar.x(24);
        this.f31389B = iVar.x(25);
        int resourceId = obtainStyledAttributes.getResourceId(40, 0);
        CharSequence text = obtainStyledAttributes.getText(35);
        int i10 = obtainStyledAttributes.getInt(34, 1);
        boolean z5 = obtainStyledAttributes.getBoolean(36, false);
        int resourceId2 = obtainStyledAttributes.getResourceId(45, 0);
        boolean z6 = obtainStyledAttributes.getBoolean(44, false);
        CharSequence text2 = obtainStyledAttributes.getText(43);
        int resourceId3 = obtainStyledAttributes.getResourceId(57, 0);
        CharSequence text3 = obtainStyledAttributes.getText(56);
        boolean z10 = obtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(obtainStyledAttributes.getInt(19, -1));
        this.f31450q = obtainStyledAttributes.getResourceId(22, 0);
        this.f31449p = obtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(obtainStyledAttributes.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i10);
        setCounterOverflowTextAppearance(this.f31449p);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f31450q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (obtainStyledAttributes.hasValue(41)) {
            setErrorTextColor(iVar.x(41));
        }
        if (obtainStyledAttributes.hasValue(46)) {
            setHelperTextColor(iVar.x(46));
        }
        if (obtainStyledAttributes.hasValue(50)) {
            setHintTextColor(iVar.x(50));
        }
        if (obtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(iVar.x(23));
        }
        if (obtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(iVar.x(21));
        }
        if (obtainStyledAttributes.hasValue(58)) {
            setPlaceholderTextColor(iVar.x(58));
        }
        m mVar = new m(this, iVar);
        this.f31425c = mVar;
        boolean z11 = obtainStyledAttributes.getBoolean(0, true);
        iVar.K();
        WeakHashMap weakHashMap = W.f13115a;
        setImportantForAccessibility(2);
        P.b(this, 1);
        frameLayout.addView(vVar);
        frameLayout.addView(mVar);
        addView(frameLayout);
        setEnabled(z11);
        setHelperTextEnabled(z6);
        setErrorEnabled(z5);
        setCounterEnabled(z10);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f31427d;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.f31393F;
        }
        int z5 = AbstractC5192a.z(this.f31427d, com.talabat.R.attr.colorControlHighlight);
        int i10 = this.f31402O;
        int[][] iArr = f31387r1;
        if (i10 != 2) {
            if (i10 != 1) {
                return null;
            }
            g gVar = this.f31393F;
            int i11 = this.f31415V;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{AbstractC5192a.I(0.1f, z5, i11), i11}), gVar, gVar);
        }
        Context context = getContext();
        g gVar2 = this.f31393F;
        TypedValue K5 = d.K(context, com.talabat.R.attr.colorSurface, "TextInputLayout");
        int i12 = K5.resourceId;
        int color = i12 != 0 ? context.getColor(i12) : K5.data;
        g gVar3 = new g(gVar2.f15743a.f15728a);
        int I10 = AbstractC5192a.I(0.1f, z5, color);
        gVar3.k(new ColorStateList(iArr, new int[]{I10, 0}));
        gVar3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{I10, color});
        g gVar4 = new g(gVar2.f15743a.f15728a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f31395H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f31395H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f31395H.addState(new int[0], f(false));
        }
        return this.f31395H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f31394G == null) {
            this.f31394G = f(true);
        }
        return this.f31394G;
    }

    public static void k(ViewGroup viewGroup, boolean z5) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z5);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z5);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f31427d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        getEndIconMode();
        this.f31427d = editText;
        int i10 = this.f31431f;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f31435h);
        }
        int i11 = this.f31433g;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f31437i);
        }
        this.f31396I = false;
        i();
        setTextInputAccessibilityDelegate(new x(this));
        Typeface typeface = this.f31427d.getTypeface();
        Nc.a aVar = this.f31442k1;
        aVar.m(typeface);
        float textSize = this.f31427d.getTextSize();
        if (aVar.f10782h != textSize) {
            aVar.f10782h = textSize;
            aVar.h(false);
        }
        int i12 = Build.VERSION.SDK_INT;
        float letterSpacing = this.f31427d.getLetterSpacing();
        if (aVar.f10767W != letterSpacing) {
            aVar.f10767W = letterSpacing;
            aVar.h(false);
        }
        int gravity = this.f31427d.getGravity();
        int i13 = (gravity & (-113)) | 48;
        if (aVar.f10781g != i13) {
            aVar.f10781g = i13;
            aVar.h(false);
        }
        if (aVar.f10779f != gravity) {
            aVar.f10779f = gravity;
            aVar.h(false);
        }
        WeakHashMap weakHashMap = W.f13115a;
        this.f31438i1 = editText.getMinimumHeight();
        this.f31427d.addTextChangedListener(new w(this, editText));
        if (this.f31418X0 == null) {
            this.f31418X0 = this.f31427d.getHintTextColors();
        }
        if (this.f31390C) {
            if (TextUtils.isEmpty(this.f31391D)) {
                CharSequence hint = this.f31427d.getHint();
                this.f31429e = hint;
                setHint(hint);
                this.f31427d.setHint((CharSequence) null);
            }
            this.f31392E = true;
        }
        if (i12 >= 29) {
            p();
        }
        if (this.f31447o != null) {
            n(this.f31427d.getText());
        }
        r();
        this.f31439j.b();
        this.f31423b.bringToFront();
        m mVar = this.f31425c;
        mVar.bringToFront();
        Iterator it = this.f31413T0.iterator();
        while (it.hasNext()) {
            ((Wc.l) it.next()).a(this);
        }
        mVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f31391D)) {
            return;
        }
        this.f31391D = charSequence;
        Nc.a aVar = this.f31442k1;
        if (charSequence == null || !TextUtils.equals(aVar.f10745A, charSequence)) {
            aVar.f10745A = charSequence;
            aVar.f10746B = null;
            Bitmap bitmap = aVar.f10749E;
            if (bitmap != null) {
                bitmap.recycle();
                aVar.f10749E = null;
            }
            aVar.h(false);
        }
        if (this.f31440j1) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z5) {
        if (this.f31453s == z5) {
            return;
        }
        if (z5) {
            AppCompatTextView appCompatTextView = this.f31454t;
            if (appCompatTextView != null) {
                this.f31421a.addView(appCompatTextView);
                this.f31454t.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f31454t;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.f31454t = null;
        }
        this.f31453s = z5;
    }

    public final void a(float f6) {
        Nc.a aVar = this.f31442k1;
        if (aVar.f10773b == f6) {
            return;
        }
        int i10 = 1;
        if (this.f31446n1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f31446n1 = valueAnimator;
            valueAnimator.setInterpolator(Ol.d.M(getContext(), com.talabat.R.attr.motionEasingEmphasizedInterpolator, AbstractC5415a.f59144b));
            this.f31446n1.setDuration(Ol.d.L(getContext(), com.talabat.R.attr.motionDurationMedium4, 167));
            this.f31446n1.addUpdateListener(new b(i10, this));
        }
        this.f31446n1.setFloatValues(aVar.f10773b, f6);
        this.f31446n1.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f31421a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i10;
        int i11;
        g gVar = this.f31393F;
        if (gVar == null) {
            return;
        }
        j jVar = gVar.f15743a.f15728a;
        j jVar2 = this.f31399L;
        if (jVar != jVar2) {
            gVar.setShapeAppearanceModel(jVar2);
        }
        if (this.f31402O == 2 && (i10 = this.f31406Q) > -1 && (i11 = this.f31412T) != 0) {
            g gVar2 = this.f31393F;
            gVar2.f15743a.f15737j = i10;
            gVar2.invalidateSelf();
            ColorStateList valueOf = ColorStateList.valueOf(i11);
            f fVar = gVar2.f15743a;
            if (fVar.f15731d != valueOf) {
                fVar.f15731d = valueOf;
                gVar2.onStateChange(gVar2.getState());
            }
        }
        int i12 = this.f31415V;
        if (this.f31402O == 1) {
            i12 = I1.a.b(this.f31415V, AbstractC5192a.y(getContext(), com.talabat.R.attr.colorSurface, 0));
        }
        this.f31415V = i12;
        this.f31393F.k(ColorStateList.valueOf(i12));
        g gVar3 = this.f31397J;
        if (gVar3 != null && this.f31398K != null) {
            if (this.f31406Q > -1 && this.f31412T != 0) {
                gVar3.k(this.f31427d.isFocused() ? ColorStateList.valueOf(this.f31420Z0) : ColorStateList.valueOf(this.f31412T));
                this.f31398K.k(ColorStateList.valueOf(this.f31412T));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float d7;
        if (!this.f31390C) {
            return 0;
        }
        int i10 = this.f31402O;
        Nc.a aVar = this.f31442k1;
        if (i10 == 0) {
            d7 = aVar.d();
        } else {
            if (i10 != 2) {
                return 0;
            }
            d7 = aVar.d() / 2.0f;
        }
        return (int) d7;
    }

    public final C5315h d() {
        C5315h c5315h = new C5315h();
        c5315h.f58325c = Ol.d.L(getContext(), com.talabat.R.attr.motionDurationShort2, 87);
        c5315h.f58326d = Ol.d.M(getContext(), com.talabat.R.attr.motionEasingLinearInterpolator, AbstractC5415a.f59143a);
        return c5315h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f31427d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f31429e != null) {
            boolean z5 = this.f31392E;
            this.f31392E = false;
            CharSequence hint = editText.getHint();
            this.f31427d.setHint(this.f31429e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f31427d.setHint(hint);
                this.f31392E = z5;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        FrameLayout frameLayout = this.f31421a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i11 = 0; i11 < frameLayout.getChildCount(); i11++) {
            View childAt = frameLayout.getChildAt(i11);
            ViewStructure newChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(newChild, i10);
            if (childAt == this.f31427d) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.p1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.p1 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g gVar;
        Canvas canvas2 = canvas;
        super.draw(canvas);
        boolean z5 = this.f31390C;
        Nc.a aVar = this.f31442k1;
        if (z5) {
            TextPaint textPaint = aVar.f10758N;
            RectF rectF = aVar.f10777e;
            int save = canvas2.save();
            if (aVar.f10746B != null && rectF.width() > BitmapDescriptorFactory.HUE_RED && rectF.height() > BitmapDescriptorFactory.HUE_RED) {
                textPaint.setTextSize(aVar.f10751G);
                float f6 = aVar.f10788p;
                float f10 = aVar.f10789q;
                float f11 = aVar.f10750F;
                if (f11 != 1.0f) {
                    canvas2.scale(f11, f11, f6, f10);
                }
                if (aVar.f10776d0 <= 1 || aVar.f10747C) {
                    canvas2.translate(f6, f10);
                    aVar.f10769Y.draw(canvas2);
                } else {
                    float lineStart = aVar.f10788p - aVar.f10769Y.getLineStart(0);
                    int alpha = textPaint.getAlpha();
                    canvas2.translate(lineStart, f10);
                    float f12 = alpha;
                    textPaint.setAlpha((int) (aVar.b0 * f12));
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 31) {
                        float f13 = aVar.f10752H;
                        float f14 = aVar.f10753I;
                        float f15 = aVar.f10754J;
                        int i11 = aVar.f10755K;
                        textPaint.setShadowLayer(f13, f14, f15, I1.a.d(i11, (textPaint.getAlpha() * Color.alpha(i11)) / 255));
                    }
                    aVar.f10769Y.draw(canvas2);
                    textPaint.setAlpha((int) (aVar.f10772a0 * f12));
                    if (i10 >= 31) {
                        float f16 = aVar.f10752H;
                        float f17 = aVar.f10753I;
                        float f18 = aVar.f10754J;
                        int i12 = aVar.f10755K;
                        textPaint.setShadowLayer(f16, f17, f18, I1.a.d(i12, (Color.alpha(i12) * textPaint.getAlpha()) / 255));
                    }
                    int lineBaseline = aVar.f10769Y.getLineBaseline(0);
                    CharSequence charSequence = aVar.c0;
                    float f19 = lineBaseline;
                    canvas2.drawText(charSequence, 0, charSequence.length(), BitmapDescriptorFactory.HUE_RED, f19, textPaint);
                    if (i10 >= 31) {
                        textPaint.setShadowLayer(aVar.f10752H, aVar.f10753I, aVar.f10754J, aVar.f10755K);
                    }
                    String trim = aVar.c0.toString().trim();
                    if (trim.endsWith("…")) {
                        trim = B.i(1, 0, trim);
                    }
                    String str = trim;
                    textPaint.setAlpha(alpha);
                    canvas2 = canvas;
                    canvas2.drawText(str, 0, Math.min(aVar.f10769Y.getLineEnd(0), str.length()), BitmapDescriptorFactory.HUE_RED, f19, (Paint) textPaint);
                }
                canvas2.restoreToCount(save);
            }
        }
        if (this.f31398K == null || (gVar = this.f31397J) == null) {
            return;
        }
        gVar.draw(canvas2);
        if (this.f31427d.isFocused()) {
            Rect bounds = this.f31398K.getBounds();
            Rect bounds2 = this.f31397J.getBounds();
            float f20 = aVar.f10773b;
            int centerX = bounds2.centerX();
            bounds.left = AbstractC5415a.c(f20, centerX, bounds2.left);
            bounds.right = AbstractC5415a.c(f20, centerX, bounds2.right);
            this.f31398K.draw(canvas2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.f31448o1
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.f31448o1 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            Nc.a r3 = r4.f31442k1
            if (r3 == 0) goto L2f
            r3.f10756L = r1
            android.content.res.ColorStateList r1 = r3.f10785k
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.f10784j
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.h(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.f31427d
            if (r3 == 0) goto L47
            java.util.WeakHashMap r3 = R1.W.f13115a
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L43
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L43
            goto L44
        L43:
            r0 = r2
        L44:
            r4.u(r0, r2)
        L47:
            r4.r()
            r4.x()
            if (r1 == 0) goto L52
            r4.invalidate()
        L52:
            r4.f31448o1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final boolean e() {
        return this.f31390C && !TextUtils.isEmpty(this.f31391D) && (this.f31393F instanceof Wc.g);
    }

    public final g f(boolean z5) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.talabat.R.dimen.mtrl_shape_corner_size_small_component);
        float f6 = z5 ? dimensionPixelOffset : BitmapDescriptorFactory.HUE_RED;
        EditText editText = this.f31427d;
        float popupElevation = editText instanceof t ? ((t) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.talabat.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.talabat.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        Tc.i iVar = new Tc.i();
        Tc.i iVar2 = new Tc.i();
        Tc.i iVar3 = new Tc.i();
        Tc.i iVar4 = new Tc.i();
        int i10 = 0;
        e eVar = new e(i10);
        e eVar2 = new e(i10);
        e eVar3 = new e(i10);
        e eVar4 = new e(i10);
        Tc.a aVar = new Tc.a(f6);
        Tc.a aVar2 = new Tc.a(f6);
        Tc.a aVar3 = new Tc.a(dimensionPixelOffset);
        Tc.a aVar4 = new Tc.a(dimensionPixelOffset);
        j jVar = new j();
        jVar.f15764a = iVar;
        jVar.f15765b = iVar2;
        jVar.f15766c = iVar3;
        jVar.f15767d = iVar4;
        jVar.f15768e = aVar;
        jVar.f15769f = aVar2;
        jVar.f15770g = aVar4;
        jVar.f15771h = aVar3;
        jVar.f15772i = eVar;
        jVar.f15773j = eVar2;
        jVar.f15774k = eVar3;
        jVar.f15775l = eVar4;
        EditText editText2 = this.f31427d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof t ? ((t) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = g.f15742x;
            TypedValue K5 = d.K(context, com.talabat.R.attr.colorSurface, g.class.getSimpleName());
            int i11 = K5.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i11 != 0 ? context.getColor(i11) : K5.data);
        }
        g gVar = new g();
        gVar.i(context);
        gVar.k(dropDownBackgroundTintList);
        gVar.j(popupElevation);
        gVar.setShapeAppearanceModel(jVar);
        f fVar = gVar.f15743a;
        if (fVar.f15734g == null) {
            fVar.f15734g = new Rect();
        }
        gVar.f15743a.f15734g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i10, boolean z5) {
        return ((z5 || getPrefixText() == null) ? (!z5 || getSuffixText() == null) ? this.f31427d.getCompoundPaddingLeft() : this.f31425c.c() : this.f31423b.a()) + i10;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f31427d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public g getBoxBackground() {
        int i10 = this.f31402O;
        if (i10 == 1 || i10 == 2) {
            return this.f31393F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f31415V;
    }

    public int getBoxBackgroundMode() {
        return this.f31402O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f31404P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean e10 = Nc.j.e(this);
        RectF rectF = this.f31405P0;
        return e10 ? this.f31399L.f15771h.a(rectF) : this.f31399L.f15770g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean e10 = Nc.j.e(this);
        RectF rectF = this.f31405P0;
        return e10 ? this.f31399L.f15770g.a(rectF) : this.f31399L.f15771h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean e10 = Nc.j.e(this);
        RectF rectF = this.f31405P0;
        return e10 ? this.f31399L.f15768e.a(rectF) : this.f31399L.f15769f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean e10 = Nc.j.e(this);
        RectF rectF = this.f31405P0;
        return e10 ? this.f31399L.f15769f.a(rectF) : this.f31399L.f15768e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f31424b1;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f31426c1;
    }

    public int getBoxStrokeWidth() {
        return this.f31408R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f31410S;
    }

    public int getCounterMaxLength() {
        return this.f31443l;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.f31441k && this.m && (appCompatTextView = this.f31447o) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f31459z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f31458y;
    }

    public ColorStateList getCursorColor() {
        return this.f31388A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f31389B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f31418X0;
    }

    public EditText getEditText() {
        return this.f31427d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f31425c.f17899g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f31425c.f17899g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f31425c.m;
    }

    public int getEndIconMode() {
        return this.f31425c.f17901i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f31425c.n;
    }

    public CheckableImageButton getEndIconView() {
        return this.f31425c.f17899g;
    }

    public CharSequence getError() {
        q qVar = this.f31439j;
        if (qVar.f17938q) {
            return qVar.f17937p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f31439j.f17941t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f31439j.f17940s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.f31439j.f17939r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f31425c.f17895c.getDrawable();
    }

    public CharSequence getHelperText() {
        q qVar = this.f31439j;
        if (qVar.f17944x) {
            return qVar.f17943w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.f31439j.f17945y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f31390C) {
            return this.f31391D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f31442k1.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        Nc.a aVar = this.f31442k1;
        return aVar.e(aVar.f10785k);
    }

    public ColorStateList getHintTextColor() {
        return this.f31419Y0;
    }

    public y getLengthCounter() {
        return this.n;
    }

    public int getMaxEms() {
        return this.f31433g;
    }

    public int getMaxWidth() {
        return this.f31437i;
    }

    public int getMinEms() {
        return this.f31431f;
    }

    public int getMinWidth() {
        return this.f31435h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f31425c.f17899g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f31425c.f17899g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f31453s) {
            return this.f31452r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f31455v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.u;
    }

    public CharSequence getPrefixText() {
        return this.f31423b.f17964c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f31423b.f17963b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f31423b.f17963b;
    }

    public j getShapeAppearanceModel() {
        return this.f31399L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f31423b.f17965d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f31423b.f17965d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f31423b.f17968g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f31423b.f17969h;
    }

    public CharSequence getSuffixText() {
        return this.f31425c.f17906p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f31425c.f17907q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f31425c.f17907q;
    }

    public Typeface getTypeface() {
        return this.f31407Q0;
    }

    public final int h(int i10, boolean z5) {
        return i10 - ((z5 || getSuffixText() == null) ? (!z5 || getPrefixText() == null) ? this.f31427d.getCompoundPaddingRight() : this.f31423b.a() : this.f31425c.c());
    }

    public final void i() {
        int i10 = this.f31402O;
        if (i10 == 0) {
            this.f31393F = null;
            this.f31397J = null;
            this.f31398K = null;
        } else if (i10 == 1) {
            this.f31393F = new g(this.f31399L);
            this.f31397J = new g();
            this.f31398K = new g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(C.k(this.f31402O, " is illegal; only @BoxBackgroundMode constants are supported.", new StringBuilder()));
            }
            if (!this.f31390C || (this.f31393F instanceof Wc.g)) {
                this.f31393F = new g(this.f31399L);
            } else {
                j jVar = this.f31399L;
                int i11 = Wc.g.f17874z;
                if (jVar == null) {
                    jVar = new j();
                }
                Wc.f fVar = new Wc.f(jVar, new RectF());
                Wc.g gVar = new Wc.g(fVar);
                gVar.f17875y = fVar;
                this.f31393F = gVar;
            }
            this.f31397J = null;
            this.f31398K = null;
        }
        s();
        x();
        if (this.f31402O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f31404P = getResources().getDimensionPixelSize(com.talabat.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (kotlin.jvm.internal.j.V(getContext())) {
                this.f31404P = getResources().getDimensionPixelSize(com.talabat.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f31427d != null && this.f31402O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f31427d;
                WeakHashMap weakHashMap = W.f13115a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.talabat.R.dimen.material_filled_edittext_font_2_0_padding_top), this.f31427d.getPaddingEnd(), getResources().getDimensionPixelSize(com.talabat.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (kotlin.jvm.internal.j.V(getContext())) {
                EditText editText2 = this.f31427d;
                WeakHashMap weakHashMap2 = W.f13115a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.talabat.R.dimen.material_filled_edittext_font_1_3_padding_top), this.f31427d.getPaddingEnd(), getResources().getDimensionPixelSize(com.talabat.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f31402O != 0) {
            t();
        }
        EditText editText3 = this.f31427d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i12 = this.f31402O;
                if (i12 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i12 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public final void j() {
        float f6;
        float f10;
        float f11;
        RectF rectF;
        float f12;
        int i10;
        float f13;
        int i11;
        if (e()) {
            int width = this.f31427d.getWidth();
            int gravity = this.f31427d.getGravity();
            Nc.a aVar = this.f31442k1;
            boolean b7 = aVar.b(aVar.f10745A);
            aVar.f10747C = b7;
            Rect rect = aVar.f10775d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (b7) {
                        i11 = rect.left;
                        f11 = i11;
                    } else {
                        f6 = rect.right;
                        f10 = aVar.f10770Z;
                    }
                } else if (b7) {
                    f6 = rect.right;
                    f10 = aVar.f10770Z;
                } else {
                    i11 = rect.left;
                    f11 = i11;
                }
                float max = Math.max(f11, rect.left);
                rectF = this.f31405P0;
                rectF.left = max;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f12 = (width / 2.0f) + (aVar.f10770Z / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (aVar.f10747C) {
                        f13 = aVar.f10770Z;
                        f12 = f13 + max;
                    } else {
                        i10 = rect.right;
                        f12 = i10;
                    }
                } else if (aVar.f10747C) {
                    i10 = rect.right;
                    f12 = i10;
                } else {
                    f13 = aVar.f10770Z;
                    f12 = f13 + max;
                }
                rectF.right = Math.min(f12, rect.right);
                rectF.bottom = aVar.d() + rect.top;
                if (rectF.width() > BitmapDescriptorFactory.HUE_RED || rectF.height() <= BitmapDescriptorFactory.HUE_RED) {
                }
                float f14 = rectF.left;
                float f15 = this.f31401N;
                rectF.left = f14 - f15;
                rectF.right += f15;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f31406Q);
                Wc.g gVar = (Wc.g) this.f31393F;
                gVar.getClass();
                gVar.q(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f6 = width / 2.0f;
            f10 = aVar.f10770Z / 2.0f;
            f11 = f6 - f10;
            float max2 = Math.max(f11, rect.left);
            rectF = this.f31405P0;
            rectF.left = max2;
            rectF.top = rect.top;
            if (gravity != 17) {
            }
            f12 = (width / 2.0f) + (aVar.f10770Z / 2.0f);
            rectF.right = Math.min(f12, rect.right);
            rectF.bottom = aVar.d() + rect.top;
            if (rectF.width() > BitmapDescriptorFactory.HUE_RED) {
            }
        }
    }

    public final void l(AppCompatTextView appCompatTextView, int i10) {
        try {
            appCompatTextView.setTextAppearance(i10);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(com.talabat.R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(getContext().getColor(com.talabat.R.color.design_error));
    }

    public final boolean m() {
        q qVar = this.f31439j;
        return (qVar.f17936o != 1 || qVar.f17939r == null || TextUtils.isEmpty(qVar.f17937p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((Sd.a) this.n).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z5 = this.m;
        int i10 = this.f31443l;
        if (i10 == -1) {
            this.f31447o.setText(String.valueOf(length));
            this.f31447o.setContentDescription(null);
            this.m = false;
        } else {
            this.m = length > i10;
            Context context = getContext();
            this.f31447o.setContentDescription(context.getString(this.m ? com.talabat.R.string.character_counter_overflowed_content_description : com.talabat.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f31443l)));
            if (z5 != this.m) {
                o();
            }
            P1.b c2 = P1.b.c();
            AppCompatTextView appCompatTextView = this.f31447o;
            String string = getContext().getString(com.talabat.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f31443l));
            c2.getClass();
            Dc.c cVar = P1.f.f12023a;
            appCompatTextView.setText(string != null ? c2.d(string).toString() : null);
        }
        if (this.f31427d == null || z5 == this.m) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f31447o;
        if (appCompatTextView != null) {
            l(appCompatTextView, this.m ? this.f31449p : this.f31450q);
            if (!this.m && (colorStateList2 = this.f31458y) != null) {
                this.f31447o.setTextColor(colorStateList2);
            }
            if (!this.m || (colorStateList = this.f31459z) == null) {
                return;
            }
            this.f31447o.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f31442k1.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int max;
        m mVar = this.f31425c;
        mVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z5 = false;
        this.f31451q1 = false;
        if (this.f31427d != null && this.f31427d.getMeasuredHeight() < (max = Math.max(mVar.getMeasuredHeight(), this.f31423b.getMeasuredHeight()))) {
            this.f31427d.setMinimumHeight(max);
            z5 = true;
        }
        boolean q5 = q();
        if (z5 || q5) {
            this.f31427d.post(new A2.b(27, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        super.onLayout(z5, i10, i11, i12, i13);
        EditText editText = this.f31427d;
        if (editText != null) {
            ThreadLocal threadLocal = Nc.b.f10798a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.f31416W;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = Nc.b.f10798a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            Nc.b.a(this, editText, matrix);
            ThreadLocal threadLocal3 = Nc.b.f10799b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            g gVar = this.f31397J;
            if (gVar != null) {
                int i14 = rect.bottom;
                gVar.setBounds(rect.left, i14 - this.f31408R, rect.right, i14);
            }
            g gVar2 = this.f31398K;
            if (gVar2 != null) {
                int i15 = rect.bottom;
                gVar2.setBounds(rect.left, i15 - this.f31410S, rect.right, i15);
            }
            if (this.f31390C) {
                float textSize = this.f31427d.getTextSize();
                Nc.a aVar = this.f31442k1;
                if (aVar.f10782h != textSize) {
                    aVar.f10782h = textSize;
                    aVar.h(false);
                }
                int gravity = this.f31427d.getGravity();
                int i16 = (gravity & (-113)) | 48;
                if (aVar.f10781g != i16) {
                    aVar.f10781g = i16;
                    aVar.h(false);
                }
                if (aVar.f10779f != gravity) {
                    aVar.f10779f = gravity;
                    aVar.h(false);
                }
                if (this.f31427d == null) {
                    throw new IllegalStateException();
                }
                boolean e10 = Nc.j.e(this);
                int i17 = rect.bottom;
                Rect rect2 = this.f31403O0;
                rect2.bottom = i17;
                int i18 = this.f31402O;
                if (i18 == 1) {
                    rect2.left = g(rect.left, e10);
                    rect2.top = rect.top + this.f31404P;
                    rect2.right = h(rect.right, e10);
                } else if (i18 != 2) {
                    rect2.left = g(rect.left, e10);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, e10);
                } else {
                    rect2.left = this.f31427d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f31427d.getPaddingRight();
                }
                int i19 = rect2.left;
                int i20 = rect2.top;
                int i21 = rect2.right;
                int i22 = rect2.bottom;
                Rect rect3 = aVar.f10775d;
                if (rect3.left != i19 || rect3.top != i20 || rect3.right != i21 || rect3.bottom != i22) {
                    rect3.set(i19, i20, i21, i22);
                    aVar.f10757M = true;
                }
                if (this.f31427d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = aVar.f10759O;
                textPaint.setTextSize(aVar.f10782h);
                textPaint.setTypeface(aVar.u);
                textPaint.setLetterSpacing(aVar.f10767W);
                float f6 = -textPaint.ascent();
                rect2.left = this.f31427d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f31402O != 1 || this.f31427d.getMinLines() > 1) ? rect.top + this.f31427d.getCompoundPaddingTop() : (int) (rect.centerY() - (f6 / 2.0f));
                rect2.right = rect.right - this.f31427d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f31402O != 1 || this.f31427d.getMinLines() > 1) ? rect.bottom - this.f31427d.getCompoundPaddingBottom() : (int) (rect2.top + f6);
                rect2.bottom = compoundPaddingBottom;
                int i23 = rect2.left;
                int i24 = rect2.top;
                int i25 = rect2.right;
                Rect rect4 = aVar.f10774c;
                if (rect4.left != i23 || rect4.top != i24 || rect4.right != i25 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i23, i24, i25, compoundPaddingBottom);
                    aVar.f10757M = true;
                }
                aVar.h(false);
                if (!e() || this.f31440j1) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        EditText editText;
        super.onMeasure(i10, i11);
        boolean z5 = this.f31451q1;
        m mVar = this.f31425c;
        if (!z5) {
            mVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f31451q1 = true;
        }
        if (this.f31454t != null && (editText = this.f31427d) != null) {
            this.f31454t.setGravity(editText.getGravity());
            this.f31454t.setPadding(this.f31427d.getCompoundPaddingLeft(), this.f31427d.getCompoundPaddingTop(), this.f31427d.getCompoundPaddingRight(), this.f31427d.getCompoundPaddingBottom());
        }
        mVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f21199a);
        setError(savedState.f31460c);
        if (savedState.f31461d) {
            post(new Dc.f(8, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z5 = i10 == 1;
        if (z5 != this.f31400M) {
            Tc.c cVar = this.f31399L.f15768e;
            RectF rectF = this.f31405P0;
            float a2 = cVar.a(rectF);
            float a10 = this.f31399L.f15769f.a(rectF);
            float a11 = this.f31399L.f15771h.a(rectF);
            float a12 = this.f31399L.f15770g.a(rectF);
            j jVar = this.f31399L;
            J j10 = jVar.f15764a;
            J j11 = jVar.f15765b;
            J j12 = jVar.f15767d;
            J j13 = jVar.f15766c;
            e eVar = new e(0);
            e eVar2 = new e(0);
            e eVar3 = new e(0);
            e eVar4 = new e(0);
            Tc.a aVar = new Tc.a(a10);
            Tc.a aVar2 = new Tc.a(a2);
            Tc.a aVar3 = new Tc.a(a12);
            Tc.a aVar4 = new Tc.a(a11);
            j jVar2 = new j();
            jVar2.f15764a = j11;
            jVar2.f15765b = j10;
            jVar2.f15766c = j12;
            jVar2.f15767d = j13;
            jVar2.f15768e = aVar;
            jVar2.f15769f = aVar2;
            jVar2.f15770g = aVar4;
            jVar2.f15771h = aVar3;
            jVar2.f15772i = eVar;
            jVar2.f15773j = eVar2;
            jVar2.f15774k = eVar3;
            jVar2.f15775l = eVar4;
            this.f31400M = z5;
            setShapeAppearanceModel(jVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m()) {
            savedState.f31460c = getError();
        }
        m mVar = this.f31425c;
        savedState.f31461d = mVar.f17901i != 0 && mVar.f17899g.f31344a;
        return savedState;
    }

    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f31388A;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue I10 = d.I(context, com.talabat.R.attr.colorControlActivated);
            if (I10 != null) {
                int i10 = I10.resourceId;
                if (i10 != 0) {
                    colorStateList2 = l.a(context.getResources(), i10, context.getTheme());
                } else {
                    int i11 = I10.data;
                    if (i11 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i11);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.f31427d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable mutate = this.f31427d.getTextCursorDrawable().mutate();
        if ((m() || (this.f31447o != null && this.m)) && (colorStateList = this.f31389B) != null) {
            colorStateList2 = colorStateList;
        }
        mutate.setTintList(colorStateList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean q() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.q():boolean");
    }

    public final void r() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.f31427d;
        if (editText == null || this.f31402O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = AbstractC1249q0.f20584a;
        Drawable mutate = background.mutate();
        if (m()) {
            mutate.setColorFilter(C1255u.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.m && (appCompatTextView = this.f31447o) != null) {
            mutate.setColorFilter(C1255u.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            mutate.clearColorFilter();
            this.f31427d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.f31427d;
        if (editText == null || this.f31393F == null) {
            return;
        }
        if ((this.f31396I || editText.getBackground() == null) && this.f31402O != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f31427d;
            WeakHashMap weakHashMap = W.f13115a;
            editText2.setBackground(editTextBoxBackground);
            this.f31396I = true;
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f31415V != i10) {
            this.f31415V = i10;
            this.f31428d1 = i10;
            this.f31432f1 = i10;
            this.f31434g1 = i10;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(getContext().getColor(i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f31428d1 = defaultColor;
        this.f31415V = defaultColor;
        this.f31430e1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f31432f1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f31434g1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f31402O) {
            return;
        }
        this.f31402O = i10;
        if (this.f31427d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f31404P = i10;
    }

    public void setBoxCornerFamily(int i10) {
        c e10 = this.f31399L.e();
        Tc.c cVar = this.f31399L.f15768e;
        e10.f3583a = Zl.b.p(i10);
        e10.f3587e = cVar;
        Tc.c cVar2 = this.f31399L.f15769f;
        e10.f3584b = Zl.b.p(i10);
        e10.f3588f = cVar2;
        Tc.c cVar3 = this.f31399L.f15771h;
        e10.f3586d = Zl.b.p(i10);
        e10.f3590h = cVar3;
        Tc.c cVar4 = this.f31399L.f15770g;
        e10.f3585c = Zl.b.p(i10);
        e10.f3589g = cVar4;
        this.f31399L = e10.a();
        b();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f31424b1 != i10) {
            this.f31424b1 = i10;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f31420Z0 = colorStateList.getDefaultColor();
            this.f31436h1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f31422a1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f31424b1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f31424b1 != colorStateList.getDefaultColor()) {
            this.f31424b1 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f31426c1 != colorStateList) {
            this.f31426c1 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f31408R = i10;
        x();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f31410S = i10;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z5) {
        if (this.f31441k != z5) {
            q qVar = this.f31439j;
            if (z5) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
                this.f31447o = appCompatTextView;
                appCompatTextView.setId(com.talabat.R.id.textinput_counter);
                Typeface typeface = this.f31407Q0;
                if (typeface != null) {
                    this.f31447o.setTypeface(typeface);
                }
                this.f31447o.setMaxLines(1);
                qVar.a(this.f31447o, 2);
                ((ViewGroup.MarginLayoutParams) this.f31447o.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.talabat.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f31447o != null) {
                    EditText editText = this.f31427d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                qVar.g(this.f31447o, 2);
                this.f31447o = null;
            }
            this.f31441k = z5;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f31443l != i10) {
            if (i10 > 0) {
                this.f31443l = i10;
            } else {
                this.f31443l = -1;
            }
            if (!this.f31441k || this.f31447o == null) {
                return;
            }
            EditText editText = this.f31427d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f31449p != i10) {
            this.f31449p = i10;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f31459z != colorStateList) {
            this.f31459z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f31450q != i10) {
            this.f31450q = i10;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f31458y != colorStateList) {
            this.f31458y = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f31388A != colorStateList) {
            this.f31388A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f31389B != colorStateList) {
            this.f31389B = colorStateList;
            if (m() || (this.f31447o != null && this.m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f31418X0 = colorStateList;
        this.f31419Y0 = colorStateList;
        if (this.f31427d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        k(this, z5);
        super.setEnabled(z5);
    }

    public void setEndIconActivated(boolean z5) {
        this.f31425c.f17899g.setActivated(z5);
    }

    public void setEndIconCheckable(boolean z5) {
        this.f31425c.f17899g.setCheckable(z5);
    }

    public void setEndIconContentDescription(int i10) {
        m mVar = this.f31425c;
        CharSequence text = i10 != 0 ? mVar.getResources().getText(i10) : null;
        CheckableImageButton checkableImageButton = mVar.f17899g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i10) {
        m mVar = this.f31425c;
        Drawable D10 = i10 != 0 ? Hf.c.D(mVar.getContext(), i10) : null;
        TextInputLayout textInputLayout = mVar.f17893a;
        CheckableImageButton checkableImageButton = mVar.f17899g;
        checkableImageButton.setImageDrawable(D10);
        if (D10 != null) {
            AbstractC1046a.j(textInputLayout, checkableImageButton, mVar.f17903k, mVar.f17904l);
            AbstractC1046a.S(textInputLayout, checkableImageButton, mVar.f17903k);
        }
    }

    public void setEndIconMinSize(int i10) {
        m mVar = this.f31425c;
        if (i10 < 0) {
            mVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != mVar.m) {
            mVar.m = i10;
            CheckableImageButton checkableImageButton = mVar.f17899g;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
            CheckableImageButton checkableImageButton2 = mVar.f17895c;
            checkableImageButton2.setMinimumWidth(i10);
            checkableImageButton2.setMinimumHeight(i10);
        }
    }

    public void setEndIconMode(int i10) {
        this.f31425c.g(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        m mVar = this.f31425c;
        CheckableImageButton checkableImageButton = mVar.f17899g;
        View.OnLongClickListener onLongClickListener = mVar.f17905o;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC1046a.T(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        m mVar = this.f31425c;
        mVar.f17905o = onLongClickListener;
        CheckableImageButton checkableImageButton = mVar.f17899g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC1046a.T(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        m mVar = this.f31425c;
        mVar.n = scaleType;
        mVar.f17899g.setScaleType(scaleType);
        mVar.f17895c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        m mVar = this.f31425c;
        if (mVar.f17903k != colorStateList) {
            mVar.f17903k = colorStateList;
            AbstractC1046a.j(mVar.f17893a, mVar.f17899g, colorStateList, mVar.f17904l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        m mVar = this.f31425c;
        if (mVar.f17904l != mode) {
            mVar.f17904l = mode;
            AbstractC1046a.j(mVar.f17893a, mVar.f17899g, mVar.f17903k, mode);
        }
    }

    public void setEndIconVisible(boolean z5) {
        this.f31425c.h(z5);
    }

    public void setError(CharSequence charSequence) {
        q qVar = this.f31439j;
        if (!qVar.f17938q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            qVar.f();
            return;
        }
        qVar.c();
        qVar.f17937p = charSequence;
        qVar.f17939r.setText(charSequence);
        int i10 = qVar.n;
        if (i10 != 1) {
            qVar.f17936o = 1;
        }
        qVar.i(i10, qVar.f17936o, qVar.h(qVar.f17939r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        q qVar = this.f31439j;
        qVar.f17941t = i10;
        AppCompatTextView appCompatTextView = qVar.f17939r;
        if (appCompatTextView != null) {
            WeakHashMap weakHashMap = W.f13115a;
            appCompatTextView.setAccessibilityLiveRegion(i10);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        q qVar = this.f31439j;
        qVar.f17940s = charSequence;
        AppCompatTextView appCompatTextView = qVar.f17939r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z5) {
        q qVar = this.f31439j;
        TextInputLayout textInputLayout = qVar.f17931h;
        if (qVar.f17938q == z5) {
            return;
        }
        qVar.c();
        if (z5) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(qVar.f17930g, null);
            qVar.f17939r = appCompatTextView;
            appCompatTextView.setId(com.talabat.R.id.textinput_error);
            qVar.f17939r.setTextAlignment(5);
            Typeface typeface = qVar.f17923B;
            if (typeface != null) {
                qVar.f17939r.setTypeface(typeface);
            }
            int i10 = qVar.u;
            qVar.u = i10;
            AppCompatTextView appCompatTextView2 = qVar.f17939r;
            if (appCompatTextView2 != null) {
                qVar.f17931h.l(appCompatTextView2, i10);
            }
            ColorStateList colorStateList = qVar.f17942v;
            qVar.f17942v = colorStateList;
            AppCompatTextView appCompatTextView3 = qVar.f17939r;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = qVar.f17940s;
            qVar.f17940s = charSequence;
            AppCompatTextView appCompatTextView4 = qVar.f17939r;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i11 = qVar.f17941t;
            qVar.f17941t = i11;
            AppCompatTextView appCompatTextView5 = qVar.f17939r;
            if (appCompatTextView5 != null) {
                WeakHashMap weakHashMap = W.f13115a;
                appCompatTextView5.setAccessibilityLiveRegion(i11);
            }
            qVar.f17939r.setVisibility(4);
            qVar.a(qVar.f17939r, 0);
        } else {
            qVar.f();
            qVar.g(qVar.f17939r, 0);
            qVar.f17939r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        qVar.f17938q = z5;
    }

    public void setErrorIconDrawable(int i10) {
        m mVar = this.f31425c;
        mVar.i(i10 != 0 ? Hf.c.D(mVar.getContext(), i10) : null);
        AbstractC1046a.S(mVar.f17893a, mVar.f17895c, mVar.f17896d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        m mVar = this.f31425c;
        CheckableImageButton checkableImageButton = mVar.f17895c;
        View.OnLongClickListener onLongClickListener = mVar.f17898f;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC1046a.T(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        m mVar = this.f31425c;
        mVar.f17898f = onLongClickListener;
        CheckableImageButton checkableImageButton = mVar.f17895c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC1046a.T(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        m mVar = this.f31425c;
        if (mVar.f17896d != colorStateList) {
            mVar.f17896d = colorStateList;
            AbstractC1046a.j(mVar.f17893a, mVar.f17895c, colorStateList, mVar.f17897e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        m mVar = this.f31425c;
        if (mVar.f17897e != mode) {
            mVar.f17897e = mode;
            AbstractC1046a.j(mVar.f17893a, mVar.f17895c, mVar.f17896d, mode);
        }
    }

    public void setErrorTextAppearance(int i10) {
        q qVar = this.f31439j;
        qVar.u = i10;
        AppCompatTextView appCompatTextView = qVar.f17939r;
        if (appCompatTextView != null) {
            qVar.f17931h.l(appCompatTextView, i10);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        q qVar = this.f31439j;
        qVar.f17942v = colorStateList;
        AppCompatTextView appCompatTextView = qVar.f17939r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z5) {
        if (this.f31444l1 != z5) {
            this.f31444l1 = z5;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        q qVar = this.f31439j;
        if (isEmpty) {
            if (qVar.f17944x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!qVar.f17944x) {
            setHelperTextEnabled(true);
        }
        qVar.c();
        qVar.f17943w = charSequence;
        qVar.f17945y.setText(charSequence);
        int i10 = qVar.n;
        if (i10 != 2) {
            qVar.f17936o = 2;
        }
        qVar.i(i10, qVar.f17936o, qVar.h(qVar.f17945y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        q qVar = this.f31439j;
        qVar.f17922A = colorStateList;
        AppCompatTextView appCompatTextView = qVar.f17945y;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z5) {
        q qVar = this.f31439j;
        TextInputLayout textInputLayout = qVar.f17931h;
        if (qVar.f17944x == z5) {
            return;
        }
        qVar.c();
        if (z5) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(qVar.f17930g, null);
            qVar.f17945y = appCompatTextView;
            appCompatTextView.setId(com.talabat.R.id.textinput_helper_text);
            qVar.f17945y.setTextAlignment(5);
            Typeface typeface = qVar.f17923B;
            if (typeface != null) {
                qVar.f17945y.setTypeface(typeface);
            }
            qVar.f17945y.setVisibility(4);
            AppCompatTextView appCompatTextView2 = qVar.f17945y;
            WeakHashMap weakHashMap = W.f13115a;
            appCompatTextView2.setAccessibilityLiveRegion(1);
            int i10 = qVar.f17946z;
            qVar.f17946z = i10;
            AppCompatTextView appCompatTextView3 = qVar.f17945y;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextAppearance(i10);
            }
            ColorStateList colorStateList = qVar.f17922A;
            qVar.f17922A = colorStateList;
            AppCompatTextView appCompatTextView4 = qVar.f17945y;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            qVar.a(qVar.f17945y, 1);
            qVar.f17945y.setAccessibilityDelegate(new p(qVar));
        } else {
            qVar.c();
            int i11 = qVar.n;
            if (i11 == 2) {
                qVar.f17936o = 0;
            }
            qVar.i(i11, qVar.f17936o, qVar.h(qVar.f17945y, ""));
            qVar.g(qVar.f17945y, 1);
            qVar.f17945y = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        qVar.f17944x = z5;
    }

    public void setHelperTextTextAppearance(int i10) {
        q qVar = this.f31439j;
        qVar.f17946z = i10;
        AppCompatTextView appCompatTextView = qVar.f17945y;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i10);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f31390C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z5) {
        this.f31445m1 = z5;
    }

    public void setHintEnabled(boolean z5) {
        if (z5 != this.f31390C) {
            this.f31390C = z5;
            if (z5) {
                CharSequence hint = this.f31427d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f31391D)) {
                        setHint(hint);
                    }
                    this.f31427d.setHint((CharSequence) null);
                }
                this.f31392E = true;
            } else {
                this.f31392E = false;
                if (!TextUtils.isEmpty(this.f31391D) && TextUtils.isEmpty(this.f31427d.getHint())) {
                    this.f31427d.setHint(this.f31391D);
                }
                setHintInternal(null);
            }
            if (this.f31427d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        Nc.a aVar = this.f31442k1;
        TextInputLayout textInputLayout = aVar.f10771a;
        Qc.d dVar = new Qc.d(textInputLayout.getContext(), i10);
        ColorStateList colorStateList = dVar.f12828j;
        if (colorStateList != null) {
            aVar.f10785k = colorStateList;
        }
        float f6 = dVar.f12829k;
        if (f6 != BitmapDescriptorFactory.HUE_RED) {
            aVar.f10783i = f6;
        }
        ColorStateList colorStateList2 = dVar.f12819a;
        if (colorStateList2 != null) {
            aVar.f10765U = colorStateList2;
        }
        aVar.f10763S = dVar.f12823e;
        aVar.f10764T = dVar.f12824f;
        aVar.f10762R = dVar.f12825g;
        aVar.f10766V = dVar.f12827i;
        Qc.a aVar2 = aVar.f10796y;
        if (aVar2 != null) {
            aVar2.f12812c = true;
        }
        N n = new N(22, aVar);
        dVar.a();
        aVar.f10796y = new Qc.a(n, dVar.n);
        dVar.c(textInputLayout.getContext(), aVar.f10796y);
        aVar.h(false);
        this.f31419Y0 = aVar.f10785k;
        if (this.f31427d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f31419Y0 != colorStateList) {
            if (this.f31418X0 == null) {
                Nc.a aVar = this.f31442k1;
                if (aVar.f10785k != colorStateList) {
                    aVar.f10785k = colorStateList;
                    aVar.h(false);
                }
            }
            this.f31419Y0 = colorStateList;
            if (this.f31427d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(y yVar) {
        this.n = yVar;
    }

    public void setMaxEms(int i10) {
        this.f31433g = i10;
        EditText editText = this.f31427d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f31437i = i10;
        EditText editText = this.f31427d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f31431f = i10;
        EditText editText = this.f31427d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f31435h = i10;
        EditText editText = this.f31427d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        m mVar = this.f31425c;
        mVar.f17899g.setContentDescription(i10 != 0 ? mVar.getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        m mVar = this.f31425c;
        mVar.f17899g.setImageDrawable(i10 != 0 ? Hf.c.D(mVar.getContext(), i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z5) {
        m mVar = this.f31425c;
        if (z5 && mVar.f17901i != 1) {
            mVar.g(1);
        } else if (z5) {
            mVar.getClass();
        } else {
            mVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        m mVar = this.f31425c;
        mVar.f17903k = colorStateList;
        AbstractC1046a.j(mVar.f17893a, mVar.f17899g, colorStateList, mVar.f17904l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        m mVar = this.f31425c;
        mVar.f17904l = mode;
        AbstractC1046a.j(mVar.f17893a, mVar.f17899g, mVar.f17903k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f31454t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
            this.f31454t = appCompatTextView;
            appCompatTextView.setId(com.talabat.R.id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.f31454t;
            WeakHashMap weakHashMap = W.f13115a;
            appCompatTextView2.setImportantForAccessibility(2);
            C5315h d7 = d();
            this.f31456w = d7;
            d7.f58324b = 67L;
            this.f31457x = d();
            setPlaceholderTextAppearance(this.f31455v);
            setPlaceholderTextColor(this.u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f31453s) {
                setPlaceholderTextEnabled(true);
            }
            this.f31452r = charSequence;
        }
        EditText editText = this.f31427d;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f31455v = i10;
        AppCompatTextView appCompatTextView = this.f31454t;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.u != colorStateList) {
            this.u = colorStateList;
            AppCompatTextView appCompatTextView = this.f31454t;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        v vVar = this.f31423b;
        vVar.getClass();
        vVar.f17964c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        vVar.f17963b.setText(charSequence);
        vVar.e();
    }

    public void setPrefixTextAppearance(int i10) {
        this.f31423b.f17963b.setTextAppearance(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f31423b.f17963b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(j jVar) {
        g gVar = this.f31393F;
        if (gVar == null || gVar.f15743a.f15728a == jVar) {
            return;
        }
        this.f31399L = jVar;
        b();
    }

    public void setStartIconCheckable(boolean z5) {
        this.f31423b.f17965d.setCheckable(z5);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? Hf.c.D(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        v vVar = this.f31423b;
        if (i10 < 0) {
            vVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != vVar.f17968g) {
            vVar.f17968g = i10;
            CheckableImageButton checkableImageButton = vVar.f17965d;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        v vVar = this.f31423b;
        CheckableImageButton checkableImageButton = vVar.f17965d;
        View.OnLongClickListener onLongClickListener = vVar.f17970i;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC1046a.T(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        v vVar = this.f31423b;
        vVar.f17970i = onLongClickListener;
        CheckableImageButton checkableImageButton = vVar.f17965d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC1046a.T(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        v vVar = this.f31423b;
        vVar.f17969h = scaleType;
        vVar.f17965d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        v vVar = this.f31423b;
        if (vVar.f17966e != colorStateList) {
            vVar.f17966e = colorStateList;
            AbstractC1046a.j(vVar.f17962a, vVar.f17965d, colorStateList, vVar.f17967f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        v vVar = this.f31423b;
        if (vVar.f17967f != mode) {
            vVar.f17967f = mode;
            AbstractC1046a.j(vVar.f17962a, vVar.f17965d, vVar.f17966e, mode);
        }
    }

    public void setStartIconVisible(boolean z5) {
        this.f31423b.c(z5);
    }

    public void setSuffixText(CharSequence charSequence) {
        m mVar = this.f31425c;
        mVar.getClass();
        mVar.f17906p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        mVar.f17907q.setText(charSequence);
        mVar.n();
    }

    public void setSuffixTextAppearance(int i10) {
        this.f31425c.f17907q.setTextAppearance(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f31425c.f17907q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(x xVar) {
        EditText editText = this.f31427d;
        if (editText != null) {
            W.l(editText, xVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f31407Q0) {
            this.f31407Q0 = typeface;
            this.f31442k1.m(typeface);
            q qVar = this.f31439j;
            if (typeface != qVar.f17923B) {
                qVar.f17923B = typeface;
                AppCompatTextView appCompatTextView = qVar.f17939r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = qVar.f17945y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f31447o;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f31402O != 1) {
            FrameLayout frameLayout = this.f31421a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int c2 = c();
            if (c2 != layoutParams.topMargin) {
                layoutParams.topMargin = c2;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z5, boolean z6) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f31427d;
        boolean z10 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f31427d;
        boolean z11 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f31418X0;
        Nc.a aVar = this.f31442k1;
        if (colorStateList2 != null) {
            aVar.i(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f31418X0;
            aVar.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f31436h1) : this.f31436h1));
        } else if (m()) {
            AppCompatTextView appCompatTextView2 = this.f31439j.f17939r;
            aVar.i(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.m && (appCompatTextView = this.f31447o) != null) {
            aVar.i(appCompatTextView.getTextColors());
        } else if (z11 && (colorStateList = this.f31419Y0) != null && aVar.f10785k != colorStateList) {
            aVar.f10785k = colorStateList;
            aVar.h(false);
        }
        m mVar = this.f31425c;
        v vVar = this.f31423b;
        if (z10 || !this.f31444l1 || (isEnabled() && z11)) {
            if (z6 || this.f31440j1) {
                ValueAnimator valueAnimator = this.f31446n1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f31446n1.cancel();
                }
                if (z5 && this.f31445m1) {
                    a(1.0f);
                } else {
                    aVar.k(1.0f);
                }
                this.f31440j1 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f31427d;
                v(editText3 != null ? editText3.getText() : null);
                vVar.f17971j = false;
                vVar.e();
                mVar.f17908r = false;
                mVar.n();
                return;
            }
            return;
        }
        if (z6 || !this.f31440j1) {
            ValueAnimator valueAnimator2 = this.f31446n1;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f31446n1.cancel();
            }
            if (z5 && this.f31445m1) {
                a(BitmapDescriptorFactory.HUE_RED);
            } else {
                aVar.k(BitmapDescriptorFactory.HUE_RED);
            }
            if (e() && !((Wc.g) this.f31393F).f17875y.f17873q.isEmpty() && e()) {
                ((Wc.g) this.f31393F).q(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            }
            this.f31440j1 = true;
            AppCompatTextView appCompatTextView3 = this.f31454t;
            if (appCompatTextView3 != null && this.f31453s) {
                appCompatTextView3.setText((CharSequence) null);
                y4.y.a(this.f31421a, this.f31457x);
                this.f31454t.setVisibility(4);
            }
            vVar.f17971j = true;
            vVar.e();
            mVar.f17908r = true;
            mVar.n();
        }
    }

    public final void v(Editable editable) {
        ((Sd.a) this.n).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f31421a;
        if (length != 0 || this.f31440j1) {
            AppCompatTextView appCompatTextView = this.f31454t;
            if (appCompatTextView == null || !this.f31453s) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            y4.y.a(frameLayout, this.f31457x);
            this.f31454t.setVisibility(4);
            return;
        }
        if (this.f31454t == null || !this.f31453s || TextUtils.isEmpty(this.f31452r)) {
            return;
        }
        this.f31454t.setText(this.f31452r);
        y4.y.a(frameLayout, this.f31456w);
        this.f31454t.setVisibility(0);
        this.f31454t.bringToFront();
        announceForAccessibility(this.f31452r);
    }

    public final void w(boolean z5, boolean z6) {
        int defaultColor = this.f31426c1.getDefaultColor();
        int colorForState = this.f31426c1.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f31426c1.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z5) {
            this.f31412T = colorForState2;
        } else if (z6) {
            this.f31412T = colorForState;
        } else {
            this.f31412T = defaultColor;
        }
    }

    public final void x() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.f31393F == null || this.f31402O == 0) {
            return;
        }
        boolean z5 = false;
        boolean z6 = isFocused() || ((editText2 = this.f31427d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f31427d) != null && editText.isHovered())) {
            z5 = true;
        }
        if (!isEnabled()) {
            this.f31412T = this.f31436h1;
        } else if (m()) {
            if (this.f31426c1 != null) {
                w(z6, z5);
            } else {
                this.f31412T = getErrorCurrentTextColors();
            }
        } else if (!this.m || (appCompatTextView = this.f31447o) == null) {
            if (z6) {
                this.f31412T = this.f31424b1;
            } else if (z5) {
                this.f31412T = this.f31422a1;
            } else {
                this.f31412T = this.f31420Z0;
            }
        } else if (this.f31426c1 != null) {
            w(z6, z5);
        } else {
            this.f31412T = appCompatTextView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        m mVar = this.f31425c;
        TextInputLayout textInputLayout = mVar.f17893a;
        CheckableImageButton checkableImageButton = mVar.f17899g;
        TextInputLayout textInputLayout2 = mVar.f17893a;
        mVar.l();
        AbstractC1046a.S(textInputLayout2, mVar.f17895c, mVar.f17896d);
        AbstractC1046a.S(textInputLayout2, checkableImageButton, mVar.f17903k);
        if (mVar.b() instanceof Wc.j) {
            if (!textInputLayout.m() || checkableImageButton.getDrawable() == null) {
                AbstractC1046a.j(textInputLayout, checkableImageButton, mVar.f17903k, mVar.f17904l);
            } else {
                Drawable mutate = checkableImageButton.getDrawable().mutate();
                mutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(mutate);
            }
        }
        v vVar = this.f31423b;
        AbstractC1046a.S(vVar.f17962a, vVar.f17965d, vVar.f17966e);
        if (this.f31402O == 2) {
            int i10 = this.f31406Q;
            if (z6 && isEnabled()) {
                this.f31406Q = this.f31410S;
            } else {
                this.f31406Q = this.f31408R;
            }
            if (this.f31406Q != i10 && e() && !this.f31440j1) {
                if (e()) {
                    ((Wc.g) this.f31393F).q(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                }
                j();
            }
        }
        if (this.f31402O == 1) {
            if (!isEnabled()) {
                this.f31415V = this.f31430e1;
            } else if (z5 && !z6) {
                this.f31415V = this.f31434g1;
            } else if (z6) {
                this.f31415V = this.f31432f1;
            } else {
                this.f31415V = this.f31428d1;
            }
        }
        b();
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f31423b.f17965d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f31423b.b(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f31425c.f17899g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f31425c.f17899g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f31425c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f31425c.f17899g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        m mVar = this.f31425c;
        TextInputLayout textInputLayout = mVar.f17893a;
        CheckableImageButton checkableImageButton = mVar.f17899g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            AbstractC1046a.j(textInputLayout, checkableImageButton, mVar.f17903k, mVar.f17904l);
            AbstractC1046a.S(textInputLayout, checkableImageButton, mVar.f17903k);
        }
    }
}

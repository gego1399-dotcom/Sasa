package com.google.android.material.checkbox;

import H1.l;
import Hf.c;
import Nc.j;
import Rh.C;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.checkout.components.wallet.BuildConfig;
import com.google.android.gms.auth.api.signin.internal.i;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kc.d;
import x8.AbstractC5192a;
import yc.AbstractC5339a;
import z4.e;

/* loaded from: classes3.dex */
public final class b extends AppCompatCheckBox {

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f31220e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f31221f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f31222g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f31223h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f31224i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f31225j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f31226k;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f31227l;
    public Drawable m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public ColorStateList f31228o;

    /* renamed from: p, reason: collision with root package name */
    public ColorStateList f31229p;

    /* renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f31230q;

    /* renamed from: r, reason: collision with root package name */
    public int f31231r;

    /* renamed from: s, reason: collision with root package name */
    public int[] f31232s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f31233t;
    public CharSequence u;

    /* renamed from: v, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f31234v;

    /* renamed from: w, reason: collision with root package name */
    public final e f31235w;

    /* renamed from: x, reason: collision with root package name */
    public final Hc.a f31236x;

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f31218y = {R.attr.state_indeterminate};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f31219z = {R.attr.state_error};

    /* renamed from: A, reason: collision with root package name */
    public static final int[][] f31216A = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: B, reason: collision with root package name */
    public static final int f31217B = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", BuildConfig.PLATFORM_TYPE);

    public b(Context context, AttributeSet attributeSet) {
        super(Yc.a.a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.f31220e = new LinkedHashSet();
        this.f31221f = new LinkedHashSet();
        Context context2 = getContext();
        e eVar = new e(context2, 0);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = l.f6078a;
        Drawable drawable = resources.getDrawable(R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        eVar.f59002a = drawable;
        drawable.setCallback(eVar.f59001f);
        new P6.b(1, eVar.f59002a.getConstantState());
        this.f31235w = eVar;
        this.f31236x = new Hc.a(this);
        Context context3 = getContext();
        this.f31227l = getButtonDrawable();
        this.f31228o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        j.a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        int[] iArr = AbstractC5339a.f58509r;
        j.b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray obtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        i iVar = new i(context3, obtainStyledAttributes);
        this.m = iVar.z(2);
        if (this.f31227l != null && d.J(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
            if (resourceId == f31217B && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f31227l = c.D(context3, R.drawable.mtrl_checkbox_button);
                this.n = true;
                if (this.m == null) {
                    this.m = c.D(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f31229p = kotlin.jvm.internal.j.H(context3, iVar, 3);
        this.f31230q = j.g(obtainStyledAttributes.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f31223h = obtainStyledAttributes.getBoolean(10, false);
        this.f31224i = obtainStyledAttributes.getBoolean(6, true);
        this.f31225j = obtainStyledAttributes.getBoolean(9, false);
        this.f31226k = obtainStyledAttributes.getText(8);
        if (obtainStyledAttributes.hasValue(7)) {
            setCheckedState(obtainStyledAttributes.getInt(7, 0));
        }
        iVar.K();
        a();
    }

    private String getButtonStateDescription() {
        int i10 = this.f31231r;
        return i10 == 1 ? getResources().getString(R.string.mtrl_checkbox_state_description_checked) : i10 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f31222g == null) {
            int z5 = AbstractC5192a.z(this, R.attr.colorControlActivated);
            int z6 = AbstractC5192a.z(this, R.attr.colorError);
            int z10 = AbstractC5192a.z(this, R.attr.colorSurface);
            int z11 = AbstractC5192a.z(this, R.attr.colorOnSurface);
            this.f31222g = new ColorStateList(f31216A, new int[]{AbstractC5192a.I(1.0f, z10, z6), AbstractC5192a.I(1.0f, z10, z5), AbstractC5192a.I(0.54f, z10, z11), AbstractC5192a.I(0.38f, z10, z11), AbstractC5192a.I(0.38f, z10, z11)});
        }
        return this.f31222g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f31228o;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Bc.a aVar;
        Drawable drawable = this.f31227l;
        ColorStateList colorStateList3 = this.f31228o;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        if (drawable == null) {
            drawable = null;
        } else if (colorStateList3 != null) {
            drawable = drawable.mutate();
            if (buttonTintMode != null) {
                drawable.setTintMode(buttonTintMode);
            }
        }
        this.f31227l = drawable;
        Drawable drawable2 = this.m;
        ColorStateList colorStateList4 = this.f31229p;
        PorterDuff.Mode mode = this.f31230q;
        if (drawable2 == null) {
            drawable2 = null;
        } else if (colorStateList4 != null) {
            drawable2 = drawable2.mutate();
            if (mode != null) {
                drawable2.setTintMode(mode);
            }
        }
        this.m = drawable2;
        if (this.n) {
            e eVar = this.f31235w;
            if (eVar != null) {
                z4.d dVar = eVar.f58997b;
                Drawable drawable3 = eVar.f59002a;
                Hc.a aVar2 = this.f31236x;
                if (drawable3 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable3;
                    if (aVar2.f6319a == null) {
                        aVar2.f6319a = new z4.b(aVar2);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(aVar2.f6319a);
                }
                ArrayList arrayList = eVar.f59000e;
                if (arrayList != null && aVar2 != null) {
                    arrayList.remove(aVar2);
                    if (eVar.f59000e.size() == 0 && (aVar = eVar.f58999d) != null) {
                        dVar.f58994b.removeListener(aVar);
                        eVar.f58999d = null;
                    }
                }
                Drawable drawable4 = eVar.f59002a;
                if (drawable4 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable4;
                    if (aVar2.f6319a == null) {
                        aVar2.f6319a = new z4.b(aVar2);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(aVar2.f6319a);
                } else if (aVar2 != null) {
                    if (eVar.f59000e == null) {
                        eVar.f59000e = new ArrayList();
                    }
                    if (!eVar.f59000e.contains(aVar2)) {
                        eVar.f59000e.add(aVar2);
                        if (eVar.f58999d == null) {
                            eVar.f58999d = new Bc.a(8, eVar);
                        }
                        dVar.f58994b.addListener(eVar.f58999d);
                    }
                }
            }
            Drawable drawable5 = this.f31227l;
            if ((drawable5 instanceof AnimatedStateListDrawable) && eVar != null) {
                ((AnimatedStateListDrawable) drawable5).addTransition(R.id.checked, R.id.unchecked, eVar, false);
                ((AnimatedStateListDrawable) this.f31227l).addTransition(R.id.indeterminate, R.id.unchecked, eVar, false);
            }
        }
        Drawable drawable6 = this.f31227l;
        if (drawable6 != null && (colorStateList2 = this.f31228o) != null) {
            drawable6.setTintList(colorStateList2);
        }
        Drawable drawable7 = this.m;
        if (drawable7 != null && (colorStateList = this.f31229p) != null) {
            drawable7.setTintList(colorStateList);
        }
        Drawable drawable8 = this.f31227l;
        Drawable drawable9 = this.m;
        if (drawable8 == null) {
            drawable8 = drawable9;
        } else if (drawable9 != null) {
            int intrinsicWidth = drawable9.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable8.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable9.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable8.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable8.getIntrinsicWidth() || intrinsicHeight > drawable8.getIntrinsicHeight()) {
                float f6 = intrinsicWidth / intrinsicHeight;
                if (f6 >= drawable8.getIntrinsicWidth() / drawable8.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable8.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f6);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable8.getIntrinsicHeight();
                    intrinsicWidth = (int) (f6 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable8, drawable9});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable8 = layerDrawable;
        }
        super.setButtonDrawable(drawable8);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f31227l;
    }

    public Drawable getButtonIconDrawable() {
        return this.m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f31229p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f31230q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f31228o;
    }

    public int getCheckedState() {
        return this.f31231r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f31226k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f31231r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f31223h && this.f31228o == null && this.f31229p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] copyOf;
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, f31218y);
        }
        if (this.f31225j) {
            View.mergeDrawableStates(onCreateDrawableState, f31219z);
        }
        int i11 = 0;
        while (true) {
            if (i11 >= onCreateDrawableState.length) {
                copyOf = Arrays.copyOf(onCreateDrawableState, onCreateDrawableState.length + 1);
                copyOf[onCreateDrawableState.length] = 16842912;
                break;
            }
            int i12 = onCreateDrawableState[i11];
            if (i12 == 16842912) {
                copyOf = onCreateDrawableState;
                break;
            }
            if (i12 == 0) {
                copyOf = (int[]) onCreateDrawableState.clone();
                copyOf[i11] = 16842912;
                break;
            }
            i11++;
        }
        this.f31232s = copyOf;
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f31224i || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (j.e(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate(width, BitmapDescriptorFactory.HUE_RED);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f31225j) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f31226k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof MaterialCheckBox$SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        MaterialCheckBox$SavedState materialCheckBox$SavedState = (MaterialCheckBox$SavedState) parcelable;
        super.onRestoreInstanceState(materialCheckBox$SavedState.getSuperState());
        setCheckedState(materialCheckBox$SavedState.f31215a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        MaterialCheckBox$SavedState materialCheckBox$SavedState = new MaterialCheckBox$SavedState(super.onSaveInstanceState());
        materialCheckBox$SavedState.f31215a = getCheckedState();
        return materialCheckBox$SavedState;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(c.D(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.m = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(c.D(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f31229p == colorStateList) {
            return;
        }
        this.f31229p = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f31230q == mode) {
            return;
        }
        this.f31230q = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f31228o == colorStateList) {
            return;
        }
        this.f31228o = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z5) {
        this.f31224i = z5;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        setCheckedState(z5 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f31231r != i10) {
            this.f31231r = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.u == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f31233t) {
                return;
            }
            this.f31233t = true;
            LinkedHashSet linkedHashSet = this.f31221f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw C.h(it);
                }
            }
            if (this.f31231r != 2 && (onCheckedChangeListener = this.f31234v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f31233t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f31226k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z5) {
        if (this.f31225j == z5) {
            return;
        }
        this.f31225j = z5;
        refreshDrawableState();
        Iterator it = this.f31220e.iterator();
        if (it.hasNext()) {
            throw C.h(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f31234v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.u = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f31223h = z5;
        if (z5) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f31227l = drawable;
        this.n = false;
        a();
    }
}

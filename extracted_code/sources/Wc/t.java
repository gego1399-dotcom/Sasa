package Wc;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import androidx.appcompat.widget.J0;
import com.google.android.material.textfield.TextInputLayout;
import com.talabat.R;
import java.util.List;
import java.util.Locale;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public final class t extends androidx.appcompat.widget.r {

    /* renamed from: e, reason: collision with root package name */
    public final J0 f17951e;

    /* renamed from: f, reason: collision with root package name */
    public final AccessibilityManager f17952f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f17953g;

    /* renamed from: h, reason: collision with root package name */
    public final int f17954h;

    /* renamed from: i, reason: collision with root package name */
    public final float f17955i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f17956j;

    /* renamed from: k, reason: collision with root package name */
    public int f17957k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f17958l;

    public t(Context context, AttributeSet attributeSet) {
        super(Yc.a.a(context, attributeSet, R.attr.autoCompleteTextViewStyle, 0), attributeSet);
        this.f17953g = new Rect();
        Context context2 = getContext();
        TypedArray f6 = Nc.j.f(context2, attributeSet, AbstractC5339a.f58505l, R.attr.autoCompleteTextViewStyle, R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (f6.hasValue(0) && f6.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f17954h = f6.getResourceId(3, R.layout.mtrl_auto_complete_simple_item);
        this.f17955i = f6.getDimensionPixelOffset(1, R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (f6.hasValue(2)) {
            this.f17956j = ColorStateList.valueOf(f6.getColor(2, 0));
        }
        this.f17957k = f6.getColor(4, 0);
        this.f17958l = kotlin.jvm.internal.j.G(context2, f6, 5);
        this.f17952f = (AccessibilityManager) context2.getSystemService("accessibility");
        J0 j02 = new J0(context2, null, R.attr.listPopupWindowStyle, 0);
        this.f17951e = j02;
        j02.f20396y = true;
        j02.f20397z.setFocusable(true);
        j02.f20387o = this;
        j02.f20397z.setInputMethodMode(2);
        j02.l(getAdapter());
        j02.f20388p = new r(this);
        if (f6.hasValue(6)) {
            setSimpleItems(f6.getResourceId(6, 0));
        }
        f6.recycle();
    }

    public static void a(t tVar, Object obj) {
        tVar.setText(tVar.convertSelectionToString(obj), false);
    }

    public final TextInputLayout b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    public final boolean c() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f17952f;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            return true;
        }
        if (accessibilityManager == null || !accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16)) == null) {
            return false;
        }
        for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
            if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
        if (c()) {
            this.f17951e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f17956j;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout b7 = b();
        return (b7 == null || !b7.f31392E) ? super.getHint() : b7.getHint();
    }

    public float getPopupElevation() {
        return this.f17955i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f17957k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f17958l;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout b7 = b();
        if (b7 != null && b7.f31392E && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : "").equals("meizu")) {
                setHint("");
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f17951e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout b7 = b();
            int i12 = 0;
            if (adapter != null && b7 != null) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                J0 j02 = this.f17951e;
                int min = Math.min(adapter.getCount(), Math.max(0, !j02.f20397z.isShowing() ? -1 : j02.f20377c.getSelectedItemPosition()) + 15);
                View view = null;
                int i13 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i12) {
                        view = null;
                        i12 = itemViewType;
                    }
                    view = adapter.getView(max, view, b7);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i13 = Math.max(i13, view.getMeasuredWidth());
                }
                Drawable background = j02.f20397z.getBackground();
                if (background != null) {
                    Rect rect = this.f17953g;
                    background.getPadding(rect);
                    i13 += rect.left + rect.right;
                }
                i12 = b7.getEndIconView().getMeasuredWidth() + i13;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i12), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z5) {
        if (c()) {
            return;
        }
        super.onWindowFocusChanged(z5);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t9) {
        super.setAdapter(t9);
        this.f17951e.l(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        J0 j02 = this.f17951e;
        if (j02 != null) {
            j02.o(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f17956j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof Tc.g) {
            ((Tc.g) dropDownBackground).k(this.f17956j);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f17951e.f20389q = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        TextInputLayout b7 = b();
        if (b7 != null) {
            b7.s();
        }
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f17957k = i10;
        if (getAdapter() instanceof s) {
            ((s) getAdapter()).a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f17958l = colorStateList;
        if (getAdapter() instanceof s) {
            ((s) getAdapter()).a();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        if (c()) {
            this.f17951e.b();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new s(this, getContext(), this.f17954h, strArr));
    }
}

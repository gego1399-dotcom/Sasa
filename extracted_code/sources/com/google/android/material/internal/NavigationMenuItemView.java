package com.google.android.material.internal;

import Dc.i;
import H1.l;
import Nc.c;
import R1.W;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.B0;
import androidx.appcompat.widget.l1;
import java.util.WeakHashMap;
import q.m;
import q.x;

/* loaded from: classes3.dex */
public class NavigationMenuItemView extends c implements x {

    /* renamed from: G, reason: collision with root package name */
    public static final int[] f31348G = {R.attr.state_checked};

    /* renamed from: A, reason: collision with root package name */
    public FrameLayout f31349A;

    /* renamed from: B, reason: collision with root package name */
    public m f31350B;

    /* renamed from: C, reason: collision with root package name */
    public ColorStateList f31351C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f31352D;

    /* renamed from: E, reason: collision with root package name */
    public Drawable f31353E;

    /* renamed from: F, reason: collision with root package name */
    public final i f31354F;

    /* renamed from: v, reason: collision with root package name */
    public int f31355v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f31356w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f31357x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f31358y;

    /* renamed from: z, reason: collision with root package name */
    public final CheckedTextView f31359z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31358y = true;
        i iVar = new i(3, this);
        this.f31354F = iVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.talabat.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.talabat.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.talabat.R.id.design_menu_item_text);
        this.f31359z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        W.l(checkedTextView, iVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f31349A == null) {
                this.f31349A = (FrameLayout) ((ViewStub) findViewById(com.talabat.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f31349A.removeAllViews();
            this.f31349A.addView(view);
        }
    }

    @Override // q.x
    public final void d(m mVar) {
        StateListDrawable stateListDrawable;
        this.f31350B = mVar;
        int i10 = mVar.f54170a;
        if (i10 > 0) {
            setId(i10);
        }
        setVisibility(mVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.talabat.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f31348G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = W.f13115a;
            setBackground(stateListDrawable);
        }
        setCheckable(mVar.isCheckable());
        setChecked(mVar.isChecked());
        setEnabled(mVar.isEnabled());
        setTitle(mVar.f54174e);
        setIcon(mVar.getIcon());
        setActionView(mVar.getActionView());
        setContentDescription(mVar.f54184q);
        l1.a(this, mVar.f54185r);
        m mVar2 = this.f31350B;
        CharSequence charSequence = mVar2.f54174e;
        CheckedTextView checkedTextView = this.f31359z;
        if (charSequence == null && mVar2.getIcon() == null && this.f31350B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f31349A;
            if (frameLayout != null) {
                B0 b0 = (B0) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) b0).width = -1;
                this.f31349A.setLayoutParams(b0);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f31349A;
        if (frameLayout2 != null) {
            B0 b02 = (B0) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) b02).width = -2;
            this.f31349A.setLayoutParams(b02);
        }
    }

    @Override // q.x
    public m getItemData() {
        return this.f31350B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        m mVar = this.f31350B;
        if (mVar != null && mVar.isCheckable() && this.f31350B.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f31348G);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z5) {
        refreshDrawableState();
        if (this.f31357x != z5) {
            this.f31357x = z5;
            this.f31354F.i(this.f31359z, 2048);
        }
    }

    public void setChecked(boolean z5) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f31359z;
        checkedTextView.setChecked(z5);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z5 && this.f31358y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f31352D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.f31351C);
            }
            int i10 = this.f31355v;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f31356w) {
            if (this.f31353E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = l.f6078a;
                Drawable drawable2 = resources.getDrawable(com.talabat.R.drawable.navigation_empty_icon, theme);
                this.f31353E = drawable2;
                if (drawable2 != null) {
                    int i11 = this.f31355v;
                    drawable2.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f31353E;
        }
        this.f31359z.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f31359z.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f31355v = i10;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f31351C = colorStateList;
        this.f31352D = colorStateList != null;
        m mVar = this.f31350B;
        if (mVar != null) {
            setIcon(mVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f31359z.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z5) {
        this.f31356w = z5;
    }

    public void setTextAppearance(int i10) {
        this.f31359z.setTextAppearance(i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f31359z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f31359z.setText(charSequence);
    }
}

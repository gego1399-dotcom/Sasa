package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* loaded from: classes3.dex */
public class AppCompatSpinner extends Spinner {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f20325i = {R.attr.spinnerMode};

    /* renamed from: a, reason: collision with root package name */
    public final C1251s f20326a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f20327b;

    /* renamed from: c, reason: collision with root package name */
    public final J f20328c;

    /* renamed from: d, reason: collision with root package name */
    public SpinnerAdapter f20329d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f20330e;

    /* renamed from: f, reason: collision with root package name */
    public final T f20331f;

    /* renamed from: g, reason: collision with root package name */
    public int f20332g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f20333h;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new S();

        /* renamed from: a, reason: collision with root package name */
        public boolean f20334a;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f20334a ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
    
        if (r7 == null) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AppCompatSpinner(android.content.Context r13, android.util.AttributeSet r14) {
        /*
            r12 = this;
            r0 = 2130969728(0x7f040480, float:1.7548146E38)
            r12.<init>(r13, r14, r0)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r12.f20333h = r1
            android.content.Context r1 = r12.getContext()
            androidx.appcompat.widget.X0.a(r12, r1)
            int[] r1 = k.AbstractC3997a.u
            com.google.android.gms.auth.api.signin.internal.i r2 = com.google.android.gms.auth.api.signin.internal.i.J(r13, r14, r1, r0)
            java.lang.Object r3 = r2.f28678c
            android.content.res.TypedArray r3 = (android.content.res.TypedArray) r3
            androidx.appcompat.widget.s r4 = new androidx.appcompat.widget.s
            r4.<init>(r12)
            r12.f20326a = r4
            r4 = 4
            r5 = 0
            int r4 = r3.getResourceId(r4, r5)
            if (r4 == 0) goto L35
            p.d r6 = new p.d
            r6.<init>(r13, r4)
            r12.f20327b = r6
            goto L37
        L35:
            r12.f20327b = r13
        L37:
            r4 = -1
            r6 = 0
            int[] r7 = androidx.appcompat.widget.AppCompatSpinner.f20325i     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            android.content.res.TypedArray r7 = r13.obtainStyledAttributes(r14, r7, r0, r5)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            boolean r8 = r7.hasValue(r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L5b
            if (r8 == 0) goto L4d
            int r4 = r7.getInt(r5, r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L5b
            goto L4d
        L4a:
            r13 = move-exception
            r6 = r7
            goto L55
        L4d:
            r7.recycle()
            goto L5e
        L51:
            r13 = move-exception
            goto L55
        L53:
            r7 = r6
            goto L5b
        L55:
            if (r6 == 0) goto L5a
            r6.recycle()
        L5a:
            throw r13
        L5b:
            if (r7 == 0) goto L5e
            goto L4d
        L5e:
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L98
            if (r4 == r8) goto L65
            goto La5
        L65:
            androidx.appcompat.widget.Q r4 = new androidx.appcompat.widget.Q
            android.content.Context r9 = r12.f20327b
            r4.<init>(r12, r9, r14)
            android.content.Context r9 = r12.f20327b
            com.google.android.gms.auth.api.signin.internal.i r1 = com.google.android.gms.auth.api.signin.internal.i.J(r9, r14, r1, r0)
            java.lang.Object r9 = r1.f28678c
            android.content.res.TypedArray r9 = (android.content.res.TypedArray) r9
            r10 = 3
            r11 = -2
            int r9 = r9.getLayoutDimension(r10, r11)
            r12.f20332g = r9
            android.graphics.drawable.Drawable r9 = r1.z(r8)
            r4.o(r9)
            java.lang.String r7 = r3.getString(r7)
            r4.f20426C = r7
            r1.K()
            r12.f20331f = r4
            androidx.appcompat.widget.J r1 = new androidx.appcompat.widget.J
            r1.<init>(r12, r12, r4)
            r12.f20328c = r1
            goto La5
        L98:
            androidx.appcompat.widget.M r1 = new androidx.appcompat.widget.M
            r1.<init>(r12)
            r12.f20331f = r1
            java.lang.String r4 = r3.getString(r7)
            r1.f20415c = r4
        La5:
            java.lang.CharSequence[] r1 = r3.getTextArray(r5)
            if (r1 == 0) goto Lbc
            android.widget.ArrayAdapter r3 = new android.widget.ArrayAdapter
            r4 = 17367048(0x1090008, float:2.5162948E-38)
            r3.<init>(r13, r4, r1)
            r13 = 2131558691(0x7f0d0123, float:1.8742705E38)
            r3.setDropDownViewResource(r13)
            r12.setAdapter(r3)
        Lbc:
            r2.K()
            r12.f20330e = r8
            android.widget.SpinnerAdapter r13 = r12.f20329d
            if (r13 == 0) goto Lca
            r12.setAdapter(r13)
            r12.f20329d = r6
        Lca:
            androidx.appcompat.widget.s r13 = r12.f20326a
            r13.d(r14, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i11 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i11 = Math.max(i11, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i11;
        }
        Rect rect = this.f20333h;
        drawable.getPadding(rect);
        return rect.left + rect.right + i11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1251s c1251s = this.f20326a;
        if (c1251s != null) {
            c1251s.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        T t9 = this.f20331f;
        return t9 != null ? t9.c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        T t9 = this.f20331f;
        return t9 != null ? t9.k() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f20331f != null ? this.f20332g : super.getDropDownWidth();
    }

    public final T getInternalPopup() {
        return this.f20331f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        T t9 = this.f20331f;
        return t9 != null ? t9.f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f20327b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        T t9 = this.f20331f;
        return t9 != null ? t9.e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1251s c1251s = this.f20326a;
        if (c1251s != null) {
            return c1251s.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1251s c1251s = this.f20326a;
        if (c1251s != null) {
            return c1251s.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        T t9 = this.f20331f;
        if (t9 == null || !t9.a()) {
            return;
        }
        t9.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f20331f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f20334a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new K(0, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        T t9 = this.f20331f;
        savedState.f20334a = t9 != null && t9.a();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        J j10 = this.f20328c;
        if (j10 == null || !j10.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        T t9 = this.f20331f;
        if (t9 == null) {
            return super.performClick();
        }
        if (t9.a()) {
            return true;
        }
        t9.j(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1251s c1251s = this.f20326a;
        if (c1251s != null) {
            c1251s.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1251s c1251s = this.f20326a;
        if (c1251s != null) {
            c1251s.f(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        T t9 = this.f20331f;
        if (t9 == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            t9.i(i10);
            t9.d(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        T t9 = this.f20331f;
        if (t9 != null) {
            t9.h(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f20331f != null) {
            this.f20332g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        T t9 = this.f20331f;
        if (t9 != null) {
            t9.o(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(Hf.c.D(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        T t9 = this.f20331f;
        if (t9 != null) {
            t9.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1251s c1251s = this.f20326a;
        if (c1251s != null) {
            c1251s.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1251s c1251s = this.f20326a;
        if (c1251s != null) {
            c1251s.i(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f20330e) {
            this.f20329d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        T t9 = this.f20331f;
        if (t9 != null) {
            Context context = this.f20327b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            N n = new N();
            n.f20417a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                n.f20418b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                L.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            t9.l(n);
        }
    }
}

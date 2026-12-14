package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.talabat.R;
import k.AbstractC3997a;

/* loaded from: classes3.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public boolean f20254a;

    /* renamed from: b, reason: collision with root package name */
    public View f20255b;

    /* renamed from: c, reason: collision with root package name */
    public View f20256c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f20257d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f20258e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f20259f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f20260g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f20261h;

    /* renamed from: i, reason: collision with root package name */
    public final int f20262i;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C1218b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3997a.f50280a);
        boolean z5 = false;
        this.f20257d = obtainStyledAttributes.getDrawable(0);
        this.f20258e = obtainStyledAttributes.getDrawable(2);
        this.f20262i = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f20260g = true;
            this.f20259f = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f20260g ? !(this.f20257d != null || this.f20258e != null) : this.f20259f == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f20257d;
        if (drawable != null && drawable.isStateful()) {
            this.f20257d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f20258e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f20258e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f20259f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f20259f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f20257d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f20258e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f20259f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f20255b = findViewById(R.id.action_bar);
        this.f20256c = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f20254a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        super.onLayout(z5, i10, i11, i12, i13);
        boolean z6 = true;
        if (this.f20260g) {
            Drawable drawable = this.f20259f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = false;
            }
        } else {
            if (this.f20257d == null) {
                z6 = false;
            } else if (this.f20255b.getVisibility() == 0) {
                this.f20257d.setBounds(this.f20255b.getLeft(), this.f20255b.getTop(), this.f20255b.getRight(), this.f20255b.getBottom());
            } else {
                View view = this.f20256c;
                if (view == null || view.getVisibility() != 0) {
                    this.f20257d.setBounds(0, 0, 0, 0);
                } else {
                    this.f20257d.setBounds(this.f20256c.getLeft(), this.f20256c.getTop(), this.f20256c.getRight(), this.f20256c.getBottom());
                }
            }
            this.f20261h = false;
        }
        if (z6) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        if (this.f20255b == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f20262i) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), LinearLayoutManager.INVALID_OFFSET);
        }
        super.onMeasure(i10, i11);
        if (this.f20255b == null) {
            return;
        }
        View.MeasureSpec.getMode(i11);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f20257d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f20257d);
        }
        this.f20257d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f20255b;
            if (view != null) {
                this.f20257d.setBounds(view.getLeft(), this.f20255b.getTop(), this.f20255b.getRight(), this.f20255b.getBottom());
            }
        }
        boolean z5 = false;
        if (!this.f20260g ? !(this.f20257d != null || this.f20258e != null) : this.f20259f == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f20259f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f20259f);
        }
        this.f20259f = drawable;
        boolean z5 = this.f20260g;
        boolean z6 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z5 && (drawable2 = this.f20259f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z5 ? !(this.f20257d != null || this.f20258e != null) : this.f20259f == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f20258e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f20258e);
        }
        this.f20258e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f20261h && this.f20258e != null) {
                throw null;
            }
        }
        boolean z5 = false;
        if (!this.f20260g ? !(this.f20257d != null || this.f20258e != null) : this.f20259f == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(T0 t02) {
    }

    public void setTransitioning(boolean z5) {
        this.f20254a = z5;
        setDescendantFocusability(z5 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z5 = i10 == 0;
        Drawable drawable = this.f20257d;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
        Drawable drawable2 = this.f20258e;
        if (drawable2 != null) {
            drawable2.setVisible(z5, false);
        }
        Drawable drawable3 = this.f20259f;
        if (drawable3 != null) {
            drawable3.setVisible(z5, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f20257d;
        boolean z5 = this.f20260g;
        if (drawable == drawable2 && !z5) {
            return true;
        }
        if (drawable == this.f20258e && this.f20261h) {
            return true;
        }
        return (drawable == this.f20259f && z5) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}

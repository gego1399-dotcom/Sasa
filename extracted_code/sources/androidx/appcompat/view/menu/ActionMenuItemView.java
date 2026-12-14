package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C1236k;
import androidx.appcompat.widget.InterfaceC1242n;
import androidx.appcompat.widget.l1;
import k.AbstractC3997a;
import q.AbstractC4616b;
import q.j;
import q.k;
import q.m;
import q.x;

/* loaded from: classes3.dex */
public class ActionMenuItemView extends AppCompatTextView implements x, View.OnClickListener, InterfaceC1242n {

    /* renamed from: a, reason: collision with root package name */
    public m f20214a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f20215b;

    /* renamed from: c, reason: collision with root package name */
    public Drawable f20216c;

    /* renamed from: d, reason: collision with root package name */
    public j f20217d;

    /* renamed from: e, reason: collision with root package name */
    public C1236k f20218e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC4616b f20219f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f20220g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f20221h;

    /* renamed from: i, reason: collision with root package name */
    public final int f20222i;

    /* renamed from: j, reason: collision with root package name */
    public int f20223j;

    /* renamed from: k, reason: collision with root package name */
    public final int f20224k;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f20220g = e();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3997a.f50282c, 0, 0);
        this.f20222i = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f20224k = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f20223j = -1;
        setSaveEnabled(false);
    }

    @Override // androidx.appcompat.widget.InterfaceC1242n
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.widget.InterfaceC1242n
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.f20214a.getIcon() == null;
    }

    @Override // q.x
    public final void d(m mVar) {
        this.f20214a = mVar;
        setIcon(mVar.getIcon());
        setTitle(mVar.getTitleCondensed());
        setId(mVar.f54170a);
        setVisibility(mVar.isVisible() ? 0 : 8);
        setEnabled(mVar.isEnabled());
        if (mVar.hasSubMenu() && this.f20218e == null) {
            this.f20218e = new C1236k(this);
        }
    }

    public final boolean e() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void f() {
        boolean z5 = true;
        boolean z6 = !TextUtils.isEmpty(this.f20215b);
        if (this.f20216c != null && ((this.f20214a.f54191y & 4) != 4 || (!this.f20220g && !this.f20221h))) {
            z5 = false;
        }
        boolean z10 = z6 & z5;
        setText(z10 ? this.f20215b : null);
        CharSequence charSequence = this.f20214a.f54184q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z10 ? null : this.f20214a.f54174e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f20214a.f54185r;
        if (TextUtils.isEmpty(charSequence2)) {
            l1.a(this, z10 ? null : this.f20214a.f54174e);
        } else {
            l1.a(this, charSequence2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // q.x
    public m getItemData() {
        return this.f20214a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.f20217d;
        if (jVar != null) {
            jVar.a(this.f20214a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f20220g = e();
        f();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i12 = this.f20223j) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int i13 = this.f20222i;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i13) : i13;
        if (mode != 1073741824 && i13 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i11);
        }
        if (!isEmpty || this.f20216c == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f20216c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1236k c1236k;
        if (this.f20214a.hasSubMenu() && (c1236k = this.f20218e) != null && c1236k.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z5) {
    }

    public void setChecked(boolean z5) {
    }

    public void setExpandedFormat(boolean z5) {
        if (this.f20221h != z5) {
            this.f20221h = z5;
            m mVar = this.f20214a;
            if (mVar != null) {
                k kVar = mVar.n;
                kVar.f54152k = true;
                kVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f20216c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f20224k;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        f();
    }

    public void setItemInvoker(j jVar) {
        this.f20217d = jVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        this.f20223j = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(AbstractC4616b abstractC4616b) {
        this.f20219f = abstractC4616b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f20215b = charSequence;
        f();
    }
}

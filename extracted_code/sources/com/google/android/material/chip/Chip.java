package com.google.android.material.chip;

import Ic.b;
import Ic.c;
import Ic.d;
import Ic.e;
import Ic.f;
import Nc.h;
import Nc.j;
import R1.W;
import Tc.u;
import Yc.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import yc.AbstractC5339a;
import zc.C5416b;

/* loaded from: classes3.dex */
public class Chip extends AppCompatCheckBox implements e, u, Checkable {

    /* renamed from: w, reason: collision with root package name */
    public static final Rect f31237w = new Rect();

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f31238x = {R.attr.state_selected};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f31239y = {R.attr.state_checkable};

    /* renamed from: e, reason: collision with root package name */
    public f f31240e;

    /* renamed from: f, reason: collision with root package name */
    public InsetDrawable f31241f;

    /* renamed from: g, reason: collision with root package name */
    public RippleDrawable f31242g;

    /* renamed from: h, reason: collision with root package name */
    public View.OnClickListener f31243h;

    /* renamed from: i, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f31244i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f31245j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f31246k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f31247l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public int f31248o;

    /* renamed from: p, reason: collision with root package name */
    public int f31249p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f31250q;

    /* renamed from: r, reason: collision with root package name */
    public final d f31251r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f31252s;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f31253t;
    public final RectF u;

    /* renamed from: v, reason: collision with root package name */
    public final b f31254v;

    public Chip(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, com.talabat.R.attr.chipStyle, com.talabat.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.talabat.R.attr.chipStyle);
        int resourceId;
        int resourceId2;
        int resourceId3;
        this.f31253t = new Rect();
        this.u = new RectF();
        this.f31254v = new b(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        f fVar = new f(context2, attributeSet);
        Context context3 = fVar.f7837U0;
        int[] iArr = AbstractC5339a.f58499f;
        TypedArray f6 = j.f(context3, attributeSet, iArr, com.talabat.R.attr.chipStyle, com.talabat.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        fVar.f7866u1 = f6.hasValue(37);
        Context context4 = fVar.f7837U0;
        ColorStateList G5 = kotlin.jvm.internal.j.G(context4, f6, 24);
        if (fVar.f7867y != G5) {
            fVar.f7867y = G5;
            fVar.onStateChange(fVar.getState());
        }
        ColorStateList G10 = kotlin.jvm.internal.j.G(context4, f6, 11);
        if (fVar.f7868z != G10) {
            fVar.f7868z = G10;
            fVar.onStateChange(fVar.getState());
        }
        float dimension = f6.getDimension(19, BitmapDescriptorFactory.HUE_RED);
        if (fVar.f7811A != dimension) {
            fVar.f7811A = dimension;
            fVar.invalidateSelf();
            fVar.x();
        }
        if (f6.hasValue(12)) {
            fVar.D(f6.getDimension(12, BitmapDescriptorFactory.HUE_RED));
        }
        fVar.I(kotlin.jvm.internal.j.G(context4, f6, 22));
        fVar.J(f6.getDimension(23, BitmapDescriptorFactory.HUE_RED));
        fVar.S(kotlin.jvm.internal.j.G(context4, f6, 36));
        String text = f6.getText(5);
        text = text == null ? "" : text;
        if (!TextUtils.equals(fVar.f7816F, text)) {
            fVar.f7816F = text;
            fVar.f7847a1.f10819d = true;
            fVar.invalidateSelf();
            fVar.x();
        }
        Qc.d dVar = (!f6.hasValue(0) || (resourceId3 = f6.getResourceId(0, 0)) == 0) ? null : new Qc.d(context4, resourceId3);
        dVar.f12829k = f6.getDimension(1, dVar.f12829k);
        fVar.T(dVar);
        int i10 = f6.getInt(3, 0);
        if (i10 == 1) {
            fVar.f7863r1 = TextUtils.TruncateAt.START;
        } else if (i10 == 2) {
            fVar.f7863r1 = TextUtils.TruncateAt.MIDDLE;
        } else if (i10 == 3) {
            fVar.f7863r1 = TextUtils.TruncateAt.END;
        }
        fVar.H(f6.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            fVar.H(f6.getBoolean(15, false));
        }
        fVar.E(kotlin.jvm.internal.j.I(context4, f6, 14));
        if (f6.hasValue(17)) {
            fVar.G(kotlin.jvm.internal.j.G(context4, f6, 17));
        }
        fVar.F(f6.getDimension(16, -1.0f));
        fVar.P(f6.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            fVar.P(f6.getBoolean(26, false));
        }
        fVar.K(kotlin.jvm.internal.j.I(context4, f6, 25));
        fVar.O(kotlin.jvm.internal.j.G(context4, f6, 30));
        fVar.M(f6.getDimension(28, BitmapDescriptorFactory.HUE_RED));
        fVar.z(f6.getBoolean(6, false));
        fVar.C(f6.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            fVar.C(f6.getBoolean(8, false));
        }
        fVar.A(kotlin.jvm.internal.j.I(context4, f6, 7));
        if (f6.hasValue(9)) {
            fVar.B(kotlin.jvm.internal.j.G(context4, f6, 9));
        }
        fVar.f7839W = (!f6.hasValue(39) || (resourceId2 = f6.getResourceId(39, 0)) == 0) ? null : C5416b.a(context4, resourceId2);
        fVar.f7841X = (!f6.hasValue(33) || (resourceId = f6.getResourceId(33, 0)) == 0) ? null : C5416b.a(context4, resourceId);
        float dimension2 = f6.getDimension(21, BitmapDescriptorFactory.HUE_RED);
        if (fVar.f7843Y != dimension2) {
            fVar.f7843Y = dimension2;
            fVar.invalidateSelf();
            fVar.x();
        }
        fVar.R(f6.getDimension(35, BitmapDescriptorFactory.HUE_RED));
        fVar.Q(f6.getDimension(34, BitmapDescriptorFactory.HUE_RED));
        float dimension3 = f6.getDimension(41, BitmapDescriptorFactory.HUE_RED);
        if (fVar.f7828P0 != dimension3) {
            fVar.f7828P0 = dimension3;
            fVar.invalidateSelf();
            fVar.x();
        }
        float dimension4 = f6.getDimension(40, BitmapDescriptorFactory.HUE_RED);
        if (fVar.f7830Q0 != dimension4) {
            fVar.f7830Q0 = dimension4;
            fVar.invalidateSelf();
            fVar.x();
        }
        fVar.N(f6.getDimension(29, BitmapDescriptorFactory.HUE_RED));
        fVar.L(f6.getDimension(27, BitmapDescriptorFactory.HUE_RED));
        float dimension5 = f6.getDimension(13, BitmapDescriptorFactory.HUE_RED);
        if (fVar.f7836T0 != dimension5) {
            fVar.f7836T0 = dimension5;
            fVar.invalidateSelf();
            fVar.x();
        }
        fVar.f7865t1 = f6.getDimensionPixelSize(4, Integer.MAX_VALUE);
        f6.recycle();
        j.a(context2, attributeSet, com.talabat.R.attr.chipStyle, com.talabat.R.style.Widget_MaterialComponents_Chip_Action);
        j.b(context2, attributeSet, iArr, com.talabat.R.attr.chipStyle, com.talabat.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.talabat.R.attr.chipStyle, com.talabat.R.style.Widget_MaterialComponents_Chip_Action);
        this.n = obtainStyledAttributes.getBoolean(32, false);
        this.f31249p = (int) Math.ceil(obtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        obtainStyledAttributes.recycle();
        setChipDrawable(fVar);
        fVar.j(getElevation());
        j.a(context2, attributeSet, com.talabat.R.attr.chipStyle, com.talabat.R.style.Widget_MaterialComponents_Chip_Action);
        j.b(context2, attributeSet, iArr, com.talabat.R.attr.chipStyle, com.talabat.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.talabat.R.attr.chipStyle, com.talabat.R.style.Widget_MaterialComponents_Chip_Action);
        boolean hasValue = obtainStyledAttributes2.hasValue(37);
        obtainStyledAttributes2.recycle();
        this.f31251r = new d(this, this);
        d();
        if (!hasValue) {
            setOutlineProvider(new c(this));
        }
        setChecked(this.f31245j);
        setText(fVar.f7816F);
        setEllipsize(fVar.f7863r1);
        g();
        if (!this.f31240e.f7864s1) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        f();
        if (this.n) {
            setMinHeight(this.f31249p);
        }
        this.f31248o = getLayoutDirection();
        super.setOnCheckedChangeListener(new Ic.a(0, this));
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.u;
        rectF.setEmpty();
        if (c() && this.f31243h != null) {
            f fVar = this.f31240e;
            Rect bounds = fVar.getBounds();
            rectF.setEmpty();
            if (fVar.W()) {
                float f6 = fVar.f7836T0 + fVar.f7834S0 + fVar.f7827P + fVar.f7832R0 + fVar.f7830Q0;
                if (fVar.getLayoutDirection() == 0) {
                    float f10 = bounds.right;
                    rectF.right = f10;
                    rectF.left = f10 - f6;
                } else {
                    float f11 = bounds.left;
                    rectF.left = f11;
                    rectF.right = f11 + f6;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i10 = (int) closeIconTouchBounds.left;
        int i11 = (int) closeIconTouchBounds.top;
        int i12 = (int) closeIconTouchBounds.right;
        int i13 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f31253t;
        rect.set(i10, i11, i12, i13);
        return rect;
    }

    private Qc.d getTextAppearance() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7847a1.f10821f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z5) {
        if (this.f31247l != z5) {
            this.f31247l = z5;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z5) {
        if (this.f31246k != z5) {
            this.f31246k = z5;
            refreshDrawableState();
        }
    }

    public final void b(int i10) {
        this.f31249p = i10;
        if (!this.n) {
            InsetDrawable insetDrawable = this.f31241f;
            if (insetDrawable == null) {
                int[] iArr = Rc.a.f13927a;
                e();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f31241f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = Rc.a.f13927a;
                    e();
                    return;
                }
                return;
            }
        }
        int max = Math.max(0, i10 - ((int) this.f31240e.f7811A));
        int max2 = Math.max(0, i10 - this.f31240e.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            InsetDrawable insetDrawable2 = this.f31241f;
            if (insetDrawable2 == null) {
                int[] iArr3 = Rc.a.f13927a;
                e();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f31241f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = Rc.a.f13927a;
                    e();
                    return;
                }
                return;
            }
        }
        int i11 = max2 > 0 ? max2 / 2 : 0;
        int i12 = max > 0 ? max / 2 : 0;
        if (this.f31241f != null) {
            Rect rect = new Rect();
            this.f31241f.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                int[] iArr5 = Rc.a.f13927a;
                e();
                return;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        this.f31241f = new InsetDrawable((Drawable) this.f31240e, i11, i12, i11, i12);
        int[] iArr6 = Rc.a.f13927a;
        e();
    }

    public final boolean c() {
        f fVar = this.f31240e;
        if (fVar == null) {
            return false;
        }
        Drawable drawable = fVar.f7823M;
        if (drawable == null) {
            drawable = null;
        }
        return drawable != null;
    }

    public final void d() {
        f fVar;
        if (!c() || (fVar = this.f31240e) == null || !fVar.f7822L || this.f31243h == null) {
            W.l(this, null);
            this.f31252s = false;
        } else {
            W.l(this, this.f31251r);
            this.f31252s = true;
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i10;
        if (!this.f31252s) {
            return super.dispatchHoverEvent(motionEvent);
        }
        d dVar = this.f31251r;
        AccessibilityManager accessibilityManager = dVar.f19083h;
        int i11 = 0;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x10 = motionEvent.getX();
                float y6 = motionEvent.getY();
                Chip chip = dVar.f7808q;
                if (chip.c() && chip.getCloseIconTouchBounds().contains(x10, y6)) {
                    i11 = 1;
                }
                int i12 = dVar.m;
                if (i12 != i11) {
                    dVar.m = i11;
                    dVar.r(i11, 128);
                    dVar.r(i12, 256);
                    return true;
                }
            } else if (action == 10 && (i10 = dVar.m) != Integer.MIN_VALUE) {
                if (i10 != Integer.MIN_VALUE) {
                    dVar.m = LinearLayoutManager.INVALID_OFFSET;
                    dVar.r(LinearLayoutManager.INVALID_OFFSET, 128);
                    dVar.r(i10, 256);
                    return true;
                }
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f31252s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        d dVar = this.f31251r;
        dVar.getClass();
        boolean z5 = false;
        int i10 = 0;
        z5 = false;
        z5 = false;
        z5 = false;
        z5 = false;
        z5 = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i11 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i11 = 33;
                                } else if (keyCode == 21) {
                                    i11 = 17;
                                } else if (keyCode != 22) {
                                    i11 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z6 = false;
                                while (i10 < repeatCount && dVar.n(i11, null)) {
                                    i10++;
                                    z6 = true;
                                }
                                z5 = z6;
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i12 = dVar.f19087l;
                    if (i12 != Integer.MIN_VALUE) {
                        Chip chip = dVar.f7808q;
                        if (i12 == 0) {
                            chip.performClick();
                        } else if (i12 == 1) {
                            chip.playSoundEffect(0);
                            View.OnClickListener onClickListener = chip.f31243h;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                            }
                            if (chip.f31252s) {
                                chip.f31251r.r(1, 1);
                            }
                        }
                    }
                    z5 = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z5 = dVar.n(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z5 = dVar.n(1, null);
            }
        }
        if (!z5 || dVar.f19087l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i10;
        super.drawableStateChanged();
        f fVar = this.f31240e;
        boolean z5 = false;
        if (fVar != null && f.w(fVar.f7823M)) {
            f fVar2 = this.f31240e;
            ?? isEnabled = isEnabled();
            int i11 = isEnabled;
            if (this.m) {
                i11 = isEnabled + 1;
            }
            int i12 = i11;
            if (this.f31247l) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (this.f31246k) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (isChecked()) {
                i14 = i13 + 1;
            }
            int[] iArr = new int[i14];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (this.m) {
                iArr[i10] = 16842908;
                i10++;
            }
            if (this.f31247l) {
                iArr[i10] = 16843623;
                i10++;
            }
            if (this.f31246k) {
                iArr[i10] = 16842919;
                i10++;
            }
            if (isChecked()) {
                iArr[i10] = 16842913;
            }
            if (!Arrays.equals(fVar2.f7861o1, iArr)) {
                fVar2.f7861o1 = iArr;
                if (fVar2.W()) {
                    z5 = fVar2.y(fVar2.getState(), iArr);
                }
            }
        }
        if (z5) {
            invalidate();
        }
    }

    public final void e() {
        this.f31242g = new RippleDrawable(Rc.a.a(this.f31240e.f7815E), getBackgroundDrawable(), null);
        this.f31240e.getClass();
        RippleDrawable rippleDrawable = this.f31242g;
        WeakHashMap weakHashMap = W.f13115a;
        setBackground(rippleDrawable);
        f();
    }

    public final void f() {
        f fVar;
        if (TextUtils.isEmpty(getText()) || (fVar = this.f31240e) == null) {
            return;
        }
        int t9 = (int) (fVar.t() + fVar.f7836T0 + fVar.f7830Q0);
        f fVar2 = this.f31240e;
        int s6 = (int) (fVar2.s() + fVar2.f7843Y + fVar2.f7828P0);
        if (this.f31241f != null) {
            Rect rect = new Rect();
            this.f31241f.getPadding(rect);
            s6 += rect.left;
            t9 += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = W.f13115a;
        setPaddingRelative(s6, paddingTop, t9, paddingBottom);
    }

    public final void g() {
        TextPaint paint = getPaint();
        f fVar = this.f31240e;
        if (fVar != null) {
            paint.drawableState = fVar.getState();
        }
        Qc.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f31254v);
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f31250q)) {
            return this.f31250q;
        }
        f fVar = this.f31240e;
        if (fVar == null || !fVar.f7831R) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f31241f;
        return insetDrawable == null ? this.f31240e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7835T;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7838V;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7868z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        f fVar = this.f31240e;
        return fVar != null ? Math.max(BitmapDescriptorFactory.HUE_RED, fVar.u()) : BitmapDescriptorFactory.HUE_RED;
    }

    public Drawable getChipDrawable() {
        return this.f31240e;
    }

    public float getChipEndPadding() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7836T0 : BitmapDescriptorFactory.HUE_RED;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        f fVar = this.f31240e;
        if (fVar == null || (drawable = fVar.f7818H) == null) {
            return null;
        }
        return drawable;
    }

    public float getChipIconSize() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7820J : BitmapDescriptorFactory.HUE_RED;
    }

    public ColorStateList getChipIconTint() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7819I;
        }
        return null;
    }

    public float getChipMinHeight() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7811A : BitmapDescriptorFactory.HUE_RED;
    }

    public float getChipStartPadding() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7843Y : BitmapDescriptorFactory.HUE_RED;
    }

    public ColorStateList getChipStrokeColor() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7813C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7814D : BitmapDescriptorFactory.HUE_RED;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        f fVar = this.f31240e;
        if (fVar == null || (drawable = fVar.f7823M) == null) {
            return null;
        }
        return drawable;
    }

    public CharSequence getCloseIconContentDescription() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7829Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7834S0 : BitmapDescriptorFactory.HUE_RED;
    }

    public float getCloseIconSize() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7827P : BitmapDescriptorFactory.HUE_RED;
    }

    public float getCloseIconStartPadding() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7832R0 : BitmapDescriptorFactory.HUE_RED;
    }

    public ColorStateList getCloseIconTint() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7825O;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7863r1;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f31252s) {
            d dVar = this.f31251r;
            if (dVar.f19087l == 1 || dVar.f19086k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public C5416b getHideMotionSpec() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7841X;
        }
        return null;
    }

    public float getIconEndPadding() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7826O0 : BitmapDescriptorFactory.HUE_RED;
    }

    public float getIconStartPadding() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7845Z : BitmapDescriptorFactory.HUE_RED;
    }

    public ColorStateList getRippleColor() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7815E;
        }
        return null;
    }

    public Tc.j getShapeAppearanceModel() {
        return this.f31240e.f15743a.f15728a;
    }

    public C5416b getShowMotionSpec() {
        f fVar = this.f31240e;
        if (fVar != null) {
            return fVar.f7839W;
        }
        return null;
    }

    public float getTextEndPadding() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7830Q0 : BitmapDescriptorFactory.HUE_RED;
    }

    public float getTextStartPadding() {
        f fVar = this.f31240e;
        return fVar != null ? fVar.f7828P0 : BitmapDescriptorFactory.HUE_RED;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Zl.b.H(this, this.f31240e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f31238x);
        }
        f fVar = this.f31240e;
        if (fVar != null && fVar.f7831R) {
            View.mergeDrawableStates(onCreateDrawableState, f31239y);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z5, int i10, Rect rect) {
        super.onFocusChanged(z5, i10, rect);
        if (this.f31252s) {
            d dVar = this.f31251r;
            int i11 = dVar.f19087l;
            if (i11 != Integer.MIN_VALUE) {
                dVar.k(i11);
            }
            if (z5) {
                dVar.n(i10, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        f fVar = this.f31240e;
        accessibilityNodeInfo.setCheckable(fVar != null && fVar.f7831R);
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f31248o != i10) {
            this.f31248o = i10;
            f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L4a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.f31246k
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L51
        L2c:
            boolean r0 = r5.f31246k
            if (r0 == 0) goto L45
            r5.playSoundEffect(r3)
            android.view.View$OnClickListener r0 = r5.f31243h
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.f31252s
            if (r0 == 0) goto L43
            Ic.d r0 = r5.f31251r
            r0.r(r2, r2)
        L43:
            r0 = r2
            goto L46
        L45:
            r0 = r3
        L46:
            r5.setCloseIconPressed(r3)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r2)
            goto L2a
        L50:
            r0 = r3
        L51:
            if (r0 != 0) goto L5b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L5a
            goto L5b
        L5a:
            return r3
        L5b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f31250q = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f31242g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f31242g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i10) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z5) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.z(z5);
        }
    }

    public void setCheckableResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.z(fVar.f7837U0.getResources().getBoolean(i10));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        f fVar = this.f31240e;
        if (fVar == null) {
            this.f31245j = z5;
        } else if (fVar.f7831R) {
            super.setChecked(z5);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.A(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z5) {
        setCheckedIconVisible(z5);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.A(Hf.c.D(fVar.f7837U0, i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.B(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.B(F1.b.e(fVar.f7837U0, i10));
        }
    }

    public void setCheckedIconVisible(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.C(fVar.f7837U0.getResources().getBoolean(i10));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        f fVar = this.f31240e;
        if (fVar == null || fVar.f7868z == colorStateList) {
            return;
        }
        fVar.f7868z = colorStateList;
        fVar.onStateChange(fVar.getState());
    }

    public void setChipBackgroundColorResource(int i10) {
        ColorStateList e10;
        f fVar = this.f31240e;
        if (fVar == null || fVar.f7868z == (e10 = F1.b.e(fVar.f7837U0, i10))) {
            return;
        }
        fVar.f7868z = e10;
        fVar.onStateChange(fVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f6) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.D(f6);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.D(fVar.f7837U0.getResources().getDimension(i10));
        }
    }

    public void setChipDrawable(f fVar) {
        f fVar2 = this.f31240e;
        if (fVar2 != fVar) {
            if (fVar2 != null) {
                fVar2.f7862q1 = new WeakReference(null);
            }
            this.f31240e = fVar;
            fVar.f7864s1 = false;
            fVar.f7862q1 = new WeakReference(this);
            b(this.f31249p);
        }
    }

    public void setChipEndPadding(float f6) {
        f fVar = this.f31240e;
        if (fVar == null || fVar.f7836T0 == f6) {
            return;
        }
        fVar.f7836T0 = f6;
        fVar.invalidateSelf();
        fVar.x();
    }

    public void setChipEndPaddingResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            float dimension = fVar.f7837U0.getResources().getDimension(i10);
            if (fVar.f7836T0 != dimension) {
                fVar.f7836T0 = dimension;
                fVar.invalidateSelf();
                fVar.x();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.E(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z5) {
        setChipIconVisible(z5);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.E(Hf.c.D(fVar.f7837U0, i10));
        }
    }

    public void setChipIconSize(float f6) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.F(f6);
        }
    }

    public void setChipIconSizeResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.F(fVar.f7837U0.getResources().getDimension(i10));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.G(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.G(F1.b.e(fVar.f7837U0, i10));
        }
    }

    public void setChipIconVisible(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.H(fVar.f7837U0.getResources().getBoolean(i10));
        }
    }

    public void setChipMinHeight(float f6) {
        f fVar = this.f31240e;
        if (fVar == null || fVar.f7811A == f6) {
            return;
        }
        fVar.f7811A = f6;
        fVar.invalidateSelf();
        fVar.x();
    }

    public void setChipMinHeightResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            float dimension = fVar.f7837U0.getResources().getDimension(i10);
            if (fVar.f7811A != dimension) {
                fVar.f7811A = dimension;
                fVar.invalidateSelf();
                fVar.x();
            }
        }
    }

    public void setChipStartPadding(float f6) {
        f fVar = this.f31240e;
        if (fVar == null || fVar.f7843Y == f6) {
            return;
        }
        fVar.f7843Y = f6;
        fVar.invalidateSelf();
        fVar.x();
    }

    public void setChipStartPaddingResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            float dimension = fVar.f7837U0.getResources().getDimension(i10);
            if (fVar.f7843Y != dimension) {
                fVar.f7843Y = dimension;
                fVar.invalidateSelf();
                fVar.x();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.I(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.I(F1.b.e(fVar.f7837U0, i10));
        }
    }

    public void setChipStrokeWidth(float f6) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.J(f6);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.J(fVar.f7837U0.getResources().getDimension(i10));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.K(drawable);
        }
        d();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        f fVar = this.f31240e;
        if (fVar == null || fVar.f7829Q == charSequence) {
            return;
        }
        P1.b c2 = P1.b.c();
        c2.getClass();
        Dc.c cVar = P1.f.f12023a;
        fVar.f7829Q = c2.d(charSequence);
        fVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z5) {
        setCloseIconVisible(z5);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f6) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.L(f6);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.L(fVar.f7837U0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.K(Hf.c.D(fVar.f7837U0, i10));
        }
        d();
    }

    public void setCloseIconSize(float f6) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.M(f6);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.M(fVar.f7837U0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconStartPadding(float f6) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.N(f6);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.N(fVar.f7837U0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.O(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.O(F1.b.e(fVar.f7837U0, i10));
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.j(f6);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f31240e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.f7863r1 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z5) {
        this.n = z5;
        b(this.f31249p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(C5416b c5416b) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.f7841X = c5416b;
        }
    }

    public void setHideMotionSpecResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.f7841X = C5416b.a(fVar.f7837U0, i10);
        }
    }

    public void setIconEndPadding(float f6) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.Q(f6);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.Q(fVar.f7837U0.getResources().getDimension(i10));
        }
    }

    public void setIconStartPadding(float f6) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.R(f6);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.R(fVar.f7837U0.getResources().getDimension(i10));
        }
    }

    public void setInternalOnCheckedChangeListener(Nc.d dVar) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f31240e == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.f7865t1 = i10;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f31244i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f31243h = onClickListener;
        d();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.S(colorStateList);
        }
        this.f31240e.getClass();
        e();
    }

    public void setRippleColorResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.S(F1.b.e(fVar.f7837U0, i10));
            this.f31240e.getClass();
            e();
        }
    }

    @Override // Tc.u
    public void setShapeAppearanceModel(Tc.j jVar) {
        this.f31240e.setShapeAppearanceModel(jVar);
    }

    public void setShowMotionSpec(C5416b c5416b) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.f7839W = c5416b;
        }
    }

    public void setShowMotionSpecResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.f7839W = C5416b.a(fVar.f7837U0, i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z5) {
        if (!z5) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z5);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        f fVar = this.f31240e;
        if (fVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(fVar.f7864s1 ? null : charSequence, bufferType);
        f fVar2 = this.f31240e;
        if (fVar2 == null || TextUtils.equals(fVar2.f7816F, charSequence)) {
            return;
        }
        fVar2.f7816F = charSequence;
        fVar2.f7847a1.f10819d = true;
        fVar2.invalidateSelf();
        fVar2.x();
    }

    public void setTextAppearance(Qc.d dVar) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.T(dVar);
        }
        g();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f6) {
        f fVar = this.f31240e;
        if (fVar == null || fVar.f7830Q0 == f6) {
            return;
        }
        fVar.f7830Q0 = f6;
        fVar.invalidateSelf();
        fVar.x();
    }

    public void setTextEndPaddingResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            float dimension = fVar.f7837U0.getResources().getDimension(i10);
            if (fVar.f7830Q0 != dimension) {
                fVar.f7830Q0 = dimension;
                fVar.invalidateSelf();
                fVar.x();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i10, float f6) {
        super.setTextSize(i10, f6);
        f fVar = this.f31240e;
        if (fVar != null) {
            float applyDimension = TypedValue.applyDimension(i10, f6, getResources().getDisplayMetrics());
            h hVar = fVar.f7847a1;
            Qc.d dVar = hVar.f10821f;
            if (dVar != null) {
                dVar.f12829k = applyDimension;
                hVar.f10816a.setTextSize(applyDimension);
                fVar.x();
                fVar.invalidateSelf();
            }
        }
        g();
    }

    public void setTextStartPadding(float f6) {
        f fVar = this.f31240e;
        if (fVar == null || fVar.f7828P0 == f6) {
            return;
        }
        fVar.f7828P0 = f6;
        fVar.invalidateSelf();
        fVar.x();
    }

    public void setTextStartPaddingResource(int i10) {
        f fVar = this.f31240e;
        if (fVar != null) {
            float dimension = fVar.f7837U0.getResources().getDimension(i10);
            if (fVar.f7828P0 != dimension) {
                fVar.f7828P0 = dimension;
                fVar.invalidateSelf();
                fVar.x();
            }
        }
    }

    public void setCloseIconVisible(boolean z5) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.P(z5);
        }
        d();
    }

    public void setCheckedIconVisible(boolean z5) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.C(z5);
        }
    }

    public void setChipIconVisible(boolean z5) {
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.H(z5);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.T(new Qc.d(fVar.f7837U0, i10));
        }
        g();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        f fVar = this.f31240e;
        if (fVar != null) {
            fVar.T(new Qc.d(fVar.f7837U0, i10));
        }
        g();
    }
}

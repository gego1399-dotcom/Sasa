package Wc;

import A0.ViewOnAttachStateChangeListenerC0062f;
import Ak.C0111h;
import R1.W;
import Rh.C;
import a.AbstractC1046a;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.talabat.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class m extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f17893a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f17894b;

    /* renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f17895c;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f17896d;

    /* renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f17897e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f17898f;

    /* renamed from: g, reason: collision with root package name */
    public final CheckableImageButton f17899g;

    /* renamed from: h, reason: collision with root package name */
    public final C0111h f17900h;

    /* renamed from: i, reason: collision with root package name */
    public int f17901i;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f17902j;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f17903k;

    /* renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f17904l;
    public int m;
    public ImageView.ScaleType n;

    /* renamed from: o, reason: collision with root package name */
    public View.OnLongClickListener f17905o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f17906p;

    /* renamed from: q, reason: collision with root package name */
    public final AppCompatTextView f17907q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f17908r;

    /* renamed from: s, reason: collision with root package name */
    public EditText f17909s;

    /* renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f17910t;
    public Va.j u;

    /* renamed from: v, reason: collision with root package name */
    public final k f17911v;

    public m(TextInputLayout textInputLayout, com.google.android.gms.auth.api.signin.internal.i iVar) {
        super(textInputLayout.getContext());
        CharSequence text;
        this.f17901i = 0;
        this.f17902j = new LinkedHashSet();
        this.f17911v = new k(this);
        l lVar = new l(this);
        this.f17910t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f17893a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f17894b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton a2 = a(this, from, R.id.text_input_error_icon);
        this.f17895c = a2;
        CheckableImageButton a10 = a(frameLayout, from, R.id.text_input_end_icon);
        this.f17899g = a10;
        this.f17900h = new C0111h(this, iVar);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.f17907q = appCompatTextView;
        TypedArray typedArray = (TypedArray) iVar.f28678c;
        if (typedArray.hasValue(38)) {
            this.f17896d = kotlin.jvm.internal.j.H(getContext(), iVar, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f17897e = Nc.j.g(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(iVar.z(37));
        }
        a2.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = W.f13115a;
        a2.setImportantForAccessibility(2);
        a2.setClickable(false);
        a2.setPressable(false);
        a2.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.f17903k = kotlin.jvm.internal.j.H(getContext(), iVar, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f17904l = Nc.j.g(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && a10.getContentDescription() != (text = typedArray.getText(27))) {
                a10.setContentDescription(text);
            }
            a10.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.f17903k = kotlin.jvm.internal.j.H(getContext(), iVar, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f17904l = Nc.j.g(typedArray.getInt(55, -1), null);
            }
            g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (a10.getContentDescription() != text2) {
                a10.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.m) {
            this.m = dimensionPixelSize;
            a10.setMinimumWidth(dimensionPixelSize);
            a10.setMinimumHeight(dimensionPixelSize);
            a2.setMinimumWidth(dimensionPixelSize);
            a2.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType p10 = AbstractC1046a.p(typedArray.getInt(31, -1));
            this.n = p10;
            a10.setScaleType(p10);
            a2.setScaleType(p10);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            appCompatTextView.setTextColor(iVar.x(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.f17906p = TextUtils.isEmpty(text3) ? null : text3;
        appCompatTextView.setText(text3);
        n();
        frameLayout.addView(a10);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(a2);
        textInputLayout.f31413T0.add(lVar);
        if (textInputLayout.f31427d != null) {
            lVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0062f(4, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        if (kotlin.jvm.internal.j.V(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final n b() {
        n eVar;
        int i10 = this.f17901i;
        C0111h c0111h = this.f17900h;
        SparseArray sparseArray = (SparseArray) c0111h.f922d;
        n nVar = (n) sparseArray.get(i10);
        if (nVar != null) {
            return nVar;
        }
        m mVar = (m) c0111h.f923e;
        if (i10 == -1) {
            eVar = new e(mVar, 0);
        } else if (i10 == 0) {
            eVar = new e(mVar, 1);
        } else if (i10 == 1) {
            eVar = new u(mVar, c0111h.f921c);
        } else if (i10 == 2) {
            eVar = new d(mVar);
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException(j0.f.f(i10, "Invalid end icon mode: "));
            }
            eVar = new j(mVar);
        }
        sparseArray.append(i10, eVar);
        return eVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f17899g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = W.f13115a;
        return this.f17907q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.f17894b.getVisibility() == 0 && this.f17899g.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f17895c.getVisibility() == 0;
    }

    public final void f(boolean z5) {
        boolean z6;
        boolean isActivated;
        boolean z10;
        n b7 = b();
        boolean j10 = b7.j();
        CheckableImageButton checkableImageButton = this.f17899g;
        boolean z11 = true;
        if (!j10 || (z10 = checkableImageButton.f31344a) == b7.k()) {
            z6 = false;
        } else {
            checkableImageButton.setChecked(!z10);
            z6 = true;
        }
        if (!(b7 instanceof j) || (isActivated = checkableImageButton.isActivated()) == ((j) b7).f17886l) {
            z11 = z6;
        } else {
            checkableImageButton.setActivated(!isActivated);
        }
        if (z5 || z11) {
            AbstractC1046a.S(this.f17893a, checkableImageButton, this.f17903k);
        }
    }

    public final void g(int i10) {
        if (this.f17901i == i10) {
            return;
        }
        n b7 = b();
        Va.j jVar = this.u;
        AccessibilityManager accessibilityManager = this.f17910t;
        if (jVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new S1.b(jVar));
        }
        this.u = null;
        b7.r();
        this.f17901i = i10;
        Iterator it = this.f17902j.iterator();
        if (it.hasNext()) {
            throw C.h(it);
        }
        h(i10 != 0);
        n b8 = b();
        int i11 = this.f17900h.f920b;
        if (i11 == 0) {
            i11 = b8.d();
        }
        Drawable D10 = i11 != 0 ? Hf.c.D(getContext(), i11) : null;
        CheckableImageButton checkableImageButton = this.f17899g;
        checkableImageButton.setImageDrawable(D10);
        TextInputLayout textInputLayout = this.f17893a;
        if (D10 != null) {
            AbstractC1046a.j(textInputLayout, checkableImageButton, this.f17903k, this.f17904l);
            AbstractC1046a.S(textInputLayout, checkableImageButton, this.f17903k);
        }
        int c2 = b8.c();
        CharSequence text = c2 != 0 ? getResources().getText(c2) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(b8.j());
        if (!b8.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        b8.q();
        Va.j h6 = b8.h();
        this.u = h6;
        if (h6 != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = W.f13115a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new S1.b(this.u));
            }
        }
        View.OnClickListener f6 = b8.f();
        View.OnLongClickListener onLongClickListener = this.f17905o;
        checkableImageButton.setOnClickListener(f6);
        AbstractC1046a.T(checkableImageButton, onLongClickListener);
        EditText editText = this.f17909s;
        if (editText != null) {
            b8.l(editText);
            j(b8);
        }
        AbstractC1046a.j(textInputLayout, checkableImageButton, this.f17903k, this.f17904l);
        f(true);
    }

    public final void h(boolean z5) {
        if (d() != z5) {
            this.f17899g.setVisibility(z5 ? 0 : 8);
            k();
            m();
            this.f17893a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f17895c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        AbstractC1046a.j(this.f17893a, checkableImageButton, this.f17896d, this.f17897e);
    }

    public final void j(n nVar) {
        if (this.f17909s == null) {
            return;
        }
        if (nVar.e() != null) {
            this.f17909s.setOnFocusChangeListener(nVar.e());
        }
        if (nVar.g() != null) {
            this.f17899g.setOnFocusChangeListener(nVar.g());
        }
    }

    public final void k() {
        this.f17894b.setVisibility((this.f17899g.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || !((this.f17906p == null || this.f17908r) ? 8 : false)) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f17895c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f17893a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f31439j.f17938q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.f17901i != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int i10;
        TextInputLayout textInputLayout = this.f17893a;
        if (textInputLayout.f31427d == null) {
            return;
        }
        if (d() || e()) {
            i10 = 0;
        } else {
            EditText editText = textInputLayout.f31427d;
            WeakHashMap weakHashMap = W.f13115a;
            i10 = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f31427d.getPaddingTop();
        int paddingBottom = textInputLayout.f31427d.getPaddingBottom();
        WeakHashMap weakHashMap2 = W.f13115a;
        this.f17907q.setPaddingRelative(dimensionPixelSize, paddingTop, i10, paddingBottom);
    }

    public final void n() {
        AppCompatTextView appCompatTextView = this.f17907q;
        int visibility = appCompatTextView.getVisibility();
        int i10 = (this.f17906p == null || this.f17908r) ? 8 : 0;
        if (visibility != i10) {
            b().o(i10 == 0);
        }
        k();
        appCompatTextView.setVisibility(i10);
        this.f17893a.q();
    }
}

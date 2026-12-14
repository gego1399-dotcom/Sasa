package Wc;

import Na.Q;
import R1.W;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.WeakHashMap;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public final class j extends n {

    /* renamed from: e, reason: collision with root package name */
    public final int f17879e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17880f;

    /* renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f17881g;

    /* renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f17882h;

    /* renamed from: i, reason: collision with root package name */
    public final Q f17883i;

    /* renamed from: j, reason: collision with root package name */
    public final a f17884j;

    /* renamed from: k, reason: collision with root package name */
    public final Va.j f17885k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f17886l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public long f17887o;

    /* renamed from: p, reason: collision with root package name */
    public AccessibilityManager f17888p;

    /* renamed from: q, reason: collision with root package name */
    public ValueAnimator f17889q;

    /* renamed from: r, reason: collision with root package name */
    public ValueAnimator f17890r;

    public j(m mVar) {
        super(mVar);
        this.f17883i = new Q(3, this);
        this.f17884j = new a(1, this);
        this.f17885k = new Va.j(4, this);
        this.f17887o = Long.MAX_VALUE;
        this.f17880f = Ol.d.L(mVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f17879e = Ol.d.L(mVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f17881g = Ol.d.M(mVar.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC5415a.f59143a);
    }

    @Override // Wc.n
    public final void a() {
        if (this.f17888p.isTouchExplorationEnabled() && this.f17882h.getInputType() != 0 && !this.f17915d.hasFocus()) {
            this.f17882h.dismissDropDown();
        }
        this.f17882h.post(new A2.b(26, this));
    }

    @Override // Wc.n
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // Wc.n
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // Wc.n
    public final View.OnFocusChangeListener e() {
        return this.f17884j;
    }

    @Override // Wc.n
    public final View.OnClickListener f() {
        return this.f17883i;
    }

    @Override // Wc.n
    public final Va.j h() {
        return this.f17885k;
    }

    @Override // Wc.n
    public final boolean i(int i10) {
        return i10 != 0;
    }

    @Override // Wc.n
    public final boolean k() {
        return this.n;
    }

    @Override // Wc.n
    public final void l(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f17882h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new h(0, this));
        this.f17882h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: Wc.i
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                j jVar = j.this;
                jVar.m = true;
                jVar.f17887o = System.currentTimeMillis();
                jVar.s(false);
            }
        });
        this.f17882h.setThreshold(0);
        TextInputLayout textInputLayout = this.f17912a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.f17888p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = W.f13115a;
            this.f17915d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // Wc.n
    public final void m(S1.f fVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f14924a;
        if (this.f17882h.getInputType() == 0) {
            fVar.i(Spinner.class.getName());
        }
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // Wc.n
    public final void n(AccessibilityEvent accessibilityEvent) {
        if (this.f17888p.isEnabled() && this.f17882h.getInputType() == 0) {
            boolean z5 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.n && !this.f17882h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z5) {
                t();
                this.m = true;
                this.f17887o = System.currentTimeMillis();
            }
        }
    }

    @Override // Wc.n
    public final void q() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        TimeInterpolator timeInterpolator = this.f17881g;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(this.f17880f);
        int i10 = 1;
        ofFloat.addUpdateListener(new Fc.b(i10, this));
        this.f17890r = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, BitmapDescriptorFactory.HUE_RED);
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(this.f17879e);
        ofFloat2.addUpdateListener(new Fc.b(i10, this));
        this.f17889q = ofFloat2;
        ofFloat2.addListener(new Bc.a(4, this));
        this.f17888p = (AccessibilityManager) this.f17914c.getSystemService("accessibility");
    }

    @Override // Wc.n
    public final void r() {
        AutoCompleteTextView autoCompleteTextView = this.f17882h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f17882h.setOnDismissListener(null);
        }
    }

    public final void s(boolean z5) {
        if (this.n != z5) {
            this.n = z5;
            this.f17890r.cancel();
            this.f17889q.start();
        }
    }

    public final void t() {
        if (this.f17882h == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.f17887o;
        if (currentTimeMillis < 0 || currentTimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        s(!this.n);
        if (!this.n) {
            this.f17882h.dismissDropDown();
        } else {
            this.f17882h.requestFocus();
            this.f17882h.showDropDown();
        }
    }
}

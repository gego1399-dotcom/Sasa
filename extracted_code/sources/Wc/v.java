package Wc;

import R1.W;
import a.AbstractC1046a;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.talabat.R;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class v extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f17962a;

    /* renamed from: b, reason: collision with root package name */
    public final AppCompatTextView f17963b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f17964c;

    /* renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f17965d;

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f17966e;

    /* renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f17967f;

    /* renamed from: g, reason: collision with root package name */
    public int f17968g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView.ScaleType f17969h;

    /* renamed from: i, reason: collision with root package name */
    public View.OnLongClickListener f17970i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f17971j;

    public v(TextInputLayout textInputLayout, com.google.android.gms.auth.api.signin.internal.i iVar) {
        super(textInputLayout.getContext());
        CharSequence text;
        this.f17962a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f17965d = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.f17963b = appCompatTextView;
        if (kotlin.jvm.internal.j.V(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f17970i;
        checkableImageButton.setOnClickListener(null);
        AbstractC1046a.T(checkableImageButton, onLongClickListener);
        this.f17970i = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC1046a.T(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) iVar.f28678c;
        if (typedArray.hasValue(69)) {
            this.f17966e = kotlin.jvm.internal.j.H(getContext(), iVar, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f17967f = Nc.j.g(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            b(iVar.z(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f17968g) {
            this.f17968g = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType p10 = AbstractC1046a.p(typedArray.getInt(68, -1));
            this.f17969h = p10;
            checkableImageButton.setScaleType(p10);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = W.f13115a;
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            appCompatTextView.setTextColor(iVar.x(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.f17964c = TextUtils.isEmpty(text2) ? null : text2;
        appCompatTextView.setText(text2);
        e();
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    public final int a() {
        int i10;
        CheckableImageButton checkableImageButton = this.f17965d;
        if (checkableImageButton.getVisibility() == 0) {
            i10 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            i10 = 0;
        }
        WeakHashMap weakHashMap = W.f13115a;
        return this.f17963b.getPaddingStart() + getPaddingStart() + i10;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f17965d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f17966e;
            PorterDuff.Mode mode = this.f17967f;
            TextInputLayout textInputLayout = this.f17962a;
            AbstractC1046a.j(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            AbstractC1046a.S(textInputLayout, checkableImageButton, this.f17966e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f17970i;
        checkableImageButton.setOnClickListener(null);
        AbstractC1046a.T(checkableImageButton, onLongClickListener);
        this.f17970i = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC1046a.T(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z5) {
        CheckableImageButton checkableImageButton = this.f17965d;
        if ((checkableImageButton.getVisibility() == 0) != z5) {
            checkableImageButton.setVisibility(z5 ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int paddingStart;
        EditText editText = this.f17962a.f31427d;
        if (editText == null) {
            return;
        }
        if (this.f17965d.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = W.f13115a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = W.f13115a;
        this.f17963b.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i10 = (this.f17964c == null || this.f17971j) ? 8 : 0;
        setVisibility((this.f17965d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f17963b.setVisibility(i10);
        this.f17962a.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        d();
    }
}

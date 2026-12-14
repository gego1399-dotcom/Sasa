package vc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.wallet.button.ButtonOptions;
import com.talabat.R;
import o2.C4479d;
import uc.AbstractC4919b;

/* renamed from: vc.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC5050a extends FrameLayout implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public View.OnClickListener f56789a;

    /* renamed from: b, reason: collision with root package name */
    public final C4479d f56790b;

    /* renamed from: c, reason: collision with root package name */
    public View f56791c;

    public ViewOnClickListenerC5050a(Context context) {
        super(context, null, 0);
        C4479d f6 = ButtonOptions.f();
        this.f56790b = f6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, AbstractC4919b.f55460a);
        int i10 = obtainStyledAttributes.getInt(0, 1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, (int) TypedValue.applyDimension(1, 100.0f, Resources.getSystem().getDisplayMetrics()));
        ButtonOptions buttonOptions = (ButtonOptions) f6.f53358b;
        buttonOptions.f31020b = i10;
        buttonOptions.f31021c = dimensionPixelSize;
        if (obtainStyledAttributes.hasValue(1)) {
            buttonOptions.f31023e = true;
        }
        obtainStyledAttributes.recycle();
        buttonOptions.f31019a = 1;
        if (isInEditMode()) {
            b(buttonOptions);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.android.gms.wallet.button.ButtonOptions r10) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vc.ViewOnClickListenerC5050a.a(com.google.android.gms.wallet.button.ButtonOptions):void");
    }

    public final void b(ButtonOptions buttonOptions) {
        Drawable drawable;
        removeAllViews();
        C5052c c5052c = new C5052c(new ContextThemeWrapper(getContext(), buttonOptions.f31020b == 2 ? R.style.PayButtonGenericLightTheme : R.style.PayButtonGenericDarkTheme), null);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(c5052c.getContext()).inflate(R.layout.paybutton_generic, (ViewGroup) c5052c, true).findViewById(R.id.pay_button_view);
        Context context = c5052c.getContext();
        int i10 = buttonOptions.f31021c;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{R.attr.payButtonGenericBackground});
        Drawable drawable2 = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        if (drawable2 == null) {
            drawable2 = new GradientDrawable();
        }
        GradientDrawable gradientDrawable = (GradientDrawable) drawable2.mutate();
        float f6 = i10;
        gradientDrawable.setCornerRadius(f6);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(new TypedValue().data, new int[]{R.attr.payButtonGenericRippleColor});
        int color = obtainStyledAttributes2.getColor(0, 0);
        obtainStyledAttributes2.recycle();
        ColorStateList valueOf = ColorStateList.valueOf(color);
        if (PlatformVersion.isAtLeastLollipop()) {
            drawable = new RippleDrawable(valueOf, gradientDrawable, null);
        } else {
            TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(new TypedValue().data, new int[]{R.attr.payButtonGenericRippleMask});
            Drawable drawable3 = obtainStyledAttributes3.getDrawable(0);
            obtainStyledAttributes3.recycle();
            if (drawable3 == null) {
                drawable3 = new GradientDrawable();
            }
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawable3.mutate();
            gradientDrawable2.setCornerRadius(f6);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, layerDrawable);
            stateListDrawable.addState(new int[0], gradientDrawable);
            drawable = stateListDrawable;
        }
        linearLayout.setBackground(drawable);
        c5052c.setContentDescription(c5052c.getContext().getString(R.string.gpay_logo_description));
        this.f56791c = c5052c;
        addView(c5052c);
        this.f56791c.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.f56789a;
        if (onClickListener == null || view != this.f56791c) {
            return;
        }
        onClickListener.onClick(this);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f56789a = onClickListener;
    }
}

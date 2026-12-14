package androidx.appcompat.widget;

import R1.C0748b0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import l.C4111r;
import l.LayoutInflaterFactory2C4082A;

/* loaded from: classes3.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public TypedValue f20343a;

    /* renamed from: b, reason: collision with root package name */
    public TypedValue f20344b;

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f20345c;

    /* renamed from: d, reason: collision with root package name */
    public TypedValue f20346d;

    /* renamed from: e, reason: collision with root package name */
    public TypedValue f20347e;

    /* renamed from: f, reason: collision with root package name */
    public TypedValue f20348f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f20349g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC1237k0 f20350h;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f20349g = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f20347e == null) {
            this.f20347e = new TypedValue();
        }
        return this.f20347e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f20348f == null) {
            this.f20348f = new TypedValue();
        }
        return this.f20348f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f20345c == null) {
            this.f20345c = new TypedValue();
        }
        return this.f20345c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f20346d == null) {
            this.f20346d = new TypedValue();
        }
        return this.f20346d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f20343a == null) {
            this.f20343a = new TypedValue();
        }
        return this.f20343a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f20344b == null) {
            this.f20344b = new TypedValue();
        }
        return this.f20344b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC1237k0 interfaceC1237k0 = this.f20350h;
        if (interfaceC1237k0 != null) {
            interfaceC1237k0.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC1237k0 interfaceC1237k0 = this.f20350h;
        if (interfaceC1237k0 != null) {
            LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = ((C4111r) interfaceC1237k0).f51130b;
            InterfaceC1239l0 interfaceC1239l0 = layoutInflaterFactory2C4082A.f50998r;
            if (interfaceC1239l0 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1239l0;
                actionBarOverlayLayout.e();
                ((k1) actionBarOverlayLayout.f20290e).f20532a.dismissPopupMenus();
            }
            if (layoutInflaterFactory2C4082A.f51002w != null) {
                layoutInflaterFactory2C4082A.f50994l.getDecorView().removeCallbacks(layoutInflaterFactory2C4082A.f51003x);
                if (layoutInflaterFactory2C4082A.f51002w.isShowing()) {
                    try {
                        layoutInflaterFactory2C4082A.f51002w.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                layoutInflaterFactory2C4082A.f51002w = null;
            }
            C0748b0 c0748b0 = layoutInflaterFactory2C4082A.f51004y;
            if (c0748b0 != null) {
                c0748b0.b();
            }
            q.k kVar = layoutInflaterFactory2C4082A.z(0).f51150h;
            if (kVar != null) {
                kVar.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC1237k0 interfaceC1237k0) {
        this.f20350h = interfaceC1237k0;
    }
}

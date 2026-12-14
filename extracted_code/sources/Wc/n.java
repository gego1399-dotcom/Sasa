package Wc;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f17912a;

    /* renamed from: b, reason: collision with root package name */
    public final m f17913b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f17914c;

    /* renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f17915d;

    public n(m mVar) {
        this.f17912a = mVar.f17893a;
        this.f17913b = mVar;
        this.f17914c = mVar.getContext();
        this.f17915d = mVar.f17899g;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public Va.j h() {
        return null;
    }

    public boolean i(int i10) {
        return true;
    }

    public boolean j() {
        return this instanceof j;
    }

    public boolean k() {
        return false;
    }

    public void l(EditText editText) {
    }

    public void m(S1.f fVar) {
    }

    public void n(AccessibilityEvent accessibilityEvent) {
    }

    public void o(boolean z5) {
    }

    public final void p() {
        this.f17913b.f(false);
    }

    public void q() {
    }

    public void r() {
    }
}

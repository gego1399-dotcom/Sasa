package Wc;

import Na.Q;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.talabat.R;

/* loaded from: classes3.dex */
public final class u extends n {

    /* renamed from: e, reason: collision with root package name */
    public final int f17959e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f17960f;

    /* renamed from: g, reason: collision with root package name */
    public final Q f17961g;

    public u(m mVar, int i10) {
        super(mVar);
        this.f17959e = R.drawable.design_password_eye;
        this.f17961g = new Q(4, this);
        if (i10 != 0) {
            this.f17959e = i10;
        }
    }

    @Override // Wc.n
    public final void b() {
        p();
    }

    @Override // Wc.n
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // Wc.n
    public final int d() {
        return this.f17959e;
    }

    @Override // Wc.n
    public final View.OnClickListener f() {
        return this.f17961g;
    }

    @Override // Wc.n
    public final boolean j() {
        return true;
    }

    @Override // Wc.n
    public final boolean k() {
        EditText editText = this.f17960f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // Wc.n
    public final void l(EditText editText) {
        this.f17960f = editText;
        p();
    }

    @Override // Wc.n
    public final void q() {
        EditText editText = this.f17960f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f17960f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // Wc.n
    public final void r() {
        EditText editText = this.f17960f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}

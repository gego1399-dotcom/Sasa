package Wc;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f17892a;

    public l(m mVar) {
        this.f17892a = mVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        m mVar = this.f17892a;
        k kVar = mVar.f17911v;
        if (mVar.f17909s == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = mVar.f17909s;
        if (editText != null) {
            editText.removeTextChangedListener(kVar);
            if (mVar.f17909s.getOnFocusChangeListener() == mVar.b().e()) {
                mVar.f17909s.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        mVar.f17909s = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(kVar);
        }
        mVar.b().l(mVar.f17909s);
        mVar.j(mVar.b());
    }
}

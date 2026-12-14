package Wc;

import R1.W;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class w implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    public int f17972a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EditText f17973b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f17974c;

    public w(TextInputLayout textInputLayout, EditText editText) {
        this.f17974c = textInputLayout;
        this.f17973b = editText;
        this.f17972a = editText.getLineCount();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.f17974c;
        textInputLayout.u(!textInputLayout.p1, false);
        if (textInputLayout.f31441k) {
            textInputLayout.n(editable);
        }
        if (textInputLayout.f31453s) {
            textInputLayout.v(editable);
        }
        EditText editText = this.f17973b;
        int lineCount = editText.getLineCount();
        int i10 = this.f17972a;
        if (lineCount != i10) {
            if (lineCount < i10) {
                WeakHashMap weakHashMap = W.f13115a;
                int minimumHeight = editText.getMinimumHeight();
                int i11 = textInputLayout.f31438i1;
                if (minimumHeight != i11) {
                    editText.setMinimumHeight(i11);
                }
            }
            this.f17972a = lineCount;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}

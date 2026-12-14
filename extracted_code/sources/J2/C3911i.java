package j2;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* renamed from: j2.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3911i implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f49763a;

    /* renamed from: b, reason: collision with root package name */
    public RunnableC3910h f49764b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f49765c = true;

    public C3911i(EditText editText) {
        this.f49763a = editText;
    }

    public static void a(EditText editText, int i10) {
        int length;
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            h2.j a2 = h2.j.a();
            if (editableText == null) {
                length = 0;
            } else {
                a2.getClass();
                length = editableText.length();
            }
            a2.g(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        EditText editText = this.f49763a;
        if (!editText.isInEditMode() && this.f49765c && h2.j.d() && i11 <= i12 && (charSequence instanceof Spannable)) {
            int c2 = h2.j.a().c();
            if (c2 != 0) {
                if (c2 == 1) {
                    h2.j.a().g(i10, i12 + i10, 0, (Spannable) charSequence);
                    return;
                } else if (c2 != 3) {
                    return;
                }
            }
            h2.j a2 = h2.j.a();
            if (this.f49764b == null) {
                this.f49764b = new RunnableC3910h(editText);
            }
            a2.h(this.f49764b);
        }
    }
}

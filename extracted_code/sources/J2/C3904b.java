package j2;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;

/* renamed from: j2.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3904b extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f49750a;

    /* renamed from: b, reason: collision with root package name */
    public final ie.i f49751b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3904b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        ie.i iVar = new ie.i(5);
        this.f49750a = editText;
        this.f49751b = iVar;
        if (h2.j.d()) {
            h2.j.a().i(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        Editable editableText = this.f49750a.getEditableText();
        this.f49751b.getClass();
        return ie.i.n(this, editableText, i10, i11, false) || super.deleteSurroundingText(i10, i11);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        Editable editableText = this.f49750a.getEditableText();
        this.f49751b.getClass();
        return ie.i.n(this, editableText, i10, i11, true) || super.deleteSurroundingTextInCodePoints(i10, i11);
    }
}

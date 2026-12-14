package i1;

import A.P;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes3.dex */
public class n implements InputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final P f46620a;

    /* renamed from: b, reason: collision with root package name */
    public Y.o f46621b;

    public n(Y.o oVar, P p10) {
        this.f46620a = p10;
        this.f46621b = oVar;
    }

    public final void a(Y.o oVar) {
        oVar.closeConnection();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.beginBatchEdit();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.clearMetaKeyStates(i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            if (oVar != null) {
                a(oVar);
                this.f46621b = null;
            }
            this.f46620a.invoke(this);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.commitCompletion(completionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.commitContent(inputContentInfo, i10, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.commitCorrection(correctionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.commitText(charSequence, i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.deleteSurroundingText(i10, i11);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.deleteSurroundingTextInCodePoints(i10, i11);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.b();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.finishComposingText();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.getCursorCapsMode(i10);
        }
        return 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.getExtractedText(extractedTextRequest, i10);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.getSelectedText(i10);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.getTextAfterCursor(i10, i11);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.getTextBeforeCursor(i10, i11);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.performContextMenuAction(i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i10) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.performEditorAction(i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.performPrivateCommand(str, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z5) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i10) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.requestCursorUpdates(i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.sendKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i10, int i11) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.setComposingRegion(i10, i11);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i10) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.setComposingText(charSequence, i10);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        Y.o oVar = this.f46621b;
        if (oVar != null) {
            return oVar.setSelection(i10, i11);
        }
        return false;
    }
}

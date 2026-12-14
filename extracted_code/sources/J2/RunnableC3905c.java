package j2;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import h2.AbstractC3541g;
import java.lang.ref.WeakReference;

/* renamed from: j2.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC3905c extends AbstractC3541g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f49752a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f49753b;

    public RunnableC3905c(TextView textView, C3906d c3906d) {
        this.f49752a = new WeakReference(textView);
        this.f49753b = new WeakReference(c3906d);
    }

    @Override // h2.AbstractC3541g
    public final void b() {
        Handler handler;
        TextView textView = (TextView) this.f49752a.get();
        if (textView == null || (handler = textView.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f49752a.get();
        InputFilter inputFilter = (InputFilter) this.f49753b.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    h2.j a2 = h2.j.a();
                    if (text == null) {
                        length = 0;
                    } else {
                        a2.getClass();
                        length = text.length();
                    }
                    CharSequence g8 = a2.g(0, length, 0, text);
                    if (text == g8) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(g8);
                    int selectionEnd = Selection.getSelectionEnd(g8);
                    textView.setText(g8);
                    if (g8 instanceof Spannable) {
                        Spannable spannable = (Spannable) g8;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }
}

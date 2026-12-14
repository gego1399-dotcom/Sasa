package i1;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import com.google.android.gms.internal.identity.C2111q;
import d1.L;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class s implements InputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final C2111q f46623a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f46624b;

    /* renamed from: c, reason: collision with root package name */
    public int f46625c;

    /* renamed from: d, reason: collision with root package name */
    public w f46626d;

    /* renamed from: e, reason: collision with root package name */
    public int f46627e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f46628f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f46629g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public boolean f46630h = true;

    public s(w wVar, C2111q c2111q, boolean z5) {
        this.f46623a = c2111q;
        this.f46624b = z5;
        this.f46626d = wVar;
    }

    public final void a(InterfaceC3651g interfaceC3651g) {
        this.f46625c++;
        try {
            this.f46629g.add(interfaceC3651g);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i10 = this.f46625c - 1;
        this.f46625c = i10;
        if (i10 == 0) {
            ArrayList arrayList = this.f46629g;
            if (!arrayList.isEmpty()) {
                ((z) this.f46623a.f29522b).f46651e.invoke(CollectionsKt.I0(arrayList));
                arrayList.clear();
            }
        }
        return this.f46625c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z5 = this.f46630h;
        if (!z5) {
            return z5;
        }
        this.f46625c++;
        return true;
    }

    public final void c(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        boolean z5 = this.f46630h;
        if (z5) {
            return false;
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f46629g.clear();
        this.f46625c = 0;
        this.f46630h = false;
        ArrayList arrayList = ((z) this.f46623a.f29522b).f46655i;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (Intrinsics.areEqual(((WeakReference) arrayList.get(i10)).get(), this)) {
                arrayList.remove(i10);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z5 = this.f46630h;
        if (z5) {
            return false;
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z5 = this.f46630h;
        if (z5) {
            return false;
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z5 = this.f46630h;
        return z5 ? this.f46624b : z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        boolean z5 = this.f46630h;
        if (z5) {
            a(new C3645a(String.valueOf(charSequence), i10));
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        boolean z5 = this.f46630h;
        if (!z5) {
            return z5;
        }
        a(new C3649e(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z5 = this.f46630h;
        if (!z5) {
            return z5;
        }
        a(new C3650f(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z5 = this.f46630h;
        if (!z5) {
            return z5;
        }
        a(new C3653i());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        w wVar = this.f46626d;
        return TextUtils.getCapsMode(wVar.f46637a.f41673b, L.f(wVar.f46638b), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z5 = (i10 & 1) != 0;
        this.f46628f = z5;
        if (z5) {
            this.f46627e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return com.bumptech.glide.c.O(this.f46626d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        if (L.c(this.f46626d.f46638b)) {
            return null;
        }
        return com.bumptech.glide.d.B(this.f46626d).f41673b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        return com.bumptech.glide.d.C(this.f46626d, i10).f41673b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        return com.bumptech.glide.d.D(this.f46626d, i10).f41673b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        boolean z5 = this.f46630h;
        if (z5) {
            z5 = false;
            switch (i10) {
                case R.id.selectAll:
                    a(new v(0, this.f46626d.f46637a.f41673b.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i10) {
        int i11;
        boolean z5 = this.f46630h;
        if (z5) {
            z5 = true;
            if (i10 != 0) {
                switch (i10) {
                    case 2:
                        i11 = 2;
                        break;
                    case 3:
                        i11 = 3;
                        break;
                    case 4:
                        i11 = 4;
                        break;
                    case 5:
                        i11 = 6;
                        break;
                    case 6:
                        i11 = 7;
                        break;
                    case 7:
                        i11 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i10);
                        break;
                }
                ((z) this.f46623a.f29522b).f46652f.invoke(new j(i11));
            }
            i11 = 1;
            ((z) this.f46623a.f29522b).f46652f.invoke(new j(i11));
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z5 = this.f46630h;
        if (z5) {
            return true;
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z5) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean requestCursorUpdates(int r10) {
        /*
            r9 = this;
            boolean r0 = r9.f46630h
            if (r0 == 0) goto L79
            r0 = r10 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            r3 = r10 & 2
            if (r3 == 0) goto L13
            r3 = r2
            goto L14
        L13:
            r3 = r1
        L14:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r4 < r5) goto L4d
            r5 = r10 & 16
            if (r5 == 0) goto L20
            r5 = r2
            goto L21
        L20:
            r5 = r1
        L21:
            r6 = r10 & 8
            if (r6 == 0) goto L27
            r6 = r2
            goto L28
        L27:
            r6 = r1
        L28:
            r7 = r10 & 4
            if (r7 == 0) goto L2e
            r7 = r2
            goto L2f
        L2e:
            r7 = r1
        L2f:
            r8 = 34
            if (r4 < r8) goto L38
            r10 = r10 & 32
            if (r10 == 0) goto L38
            r1 = r2
        L38:
            if (r5 != 0) goto L4a
            if (r6 != 0) goto L4a
            if (r7 != 0) goto L4a
            if (r1 != 0) goto L4a
            if (r4 < r8) goto L47
            r10 = r2
            r1 = r10
        L44:
            r5 = r1
        L45:
            r6 = r5
            goto L50
        L47:
            r10 = r1
            r1 = r2
            goto L44
        L4a:
            r10 = r1
            r1 = r7
            goto L50
        L4d:
            r10 = r1
            r5 = r2
            goto L45
        L50:
            com.google.android.gms.internal.location.q r4 = r9.f46623a
            java.lang.Object r4 = r4.f29522b
            i1.z r4 = (i1.z) r4
            i1.c r4 = r4.f46658l
            java.lang.Object r7 = r4.f46590c
            monitor-enter(r7)
            r4.f46593f = r5     // Catch: java.lang.Throwable -> L6f
            r4.f46594g = r6     // Catch: java.lang.Throwable -> L6f
            r4.f46595h = r1     // Catch: java.lang.Throwable -> L6f
            r4.f46596i = r10     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L71
            r4.f46592e = r2     // Catch: java.lang.Throwable -> L6f
            i1.w r10 = r4.f46597j     // Catch: java.lang.Throwable -> L6f
            if (r10 == 0) goto L71
            r4.a()     // Catch: java.lang.Throwable -> L6f
            goto L71
        L6f:
            r10 = move-exception
            goto L77
        L71:
            r4.f46591d = r3     // Catch: java.lang.Throwable -> L6f
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r7)
            return r2
        L77:
            monitor-exit(r7)
            throw r10
        L79:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.s.requestCursorUpdates(int):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z5 = this.f46630h;
        if (!z5) {
            return z5;
        }
        ((BaseInputConnection) ((z) this.f46623a.f29522b).f46656j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i10, int i11) {
        boolean z5 = this.f46630h;
        if (z5) {
            a(new t(i10, i11));
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z5 = this.f46630h;
        if (z5) {
            a(new u(String.valueOf(charSequence), i10));
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        boolean z5 = this.f46630h;
        if (!z5) {
            return z5;
        }
        a(new v(i10, i11));
        return true;
    }
}

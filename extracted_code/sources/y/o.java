package Y;

import P.Z;
import T0.c1;
import W7.p;
import a0.C1067V;
import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import d1.L;
import i1.C3645a;
import i1.C3649e;
import i1.C3650f;
import i1.C3653i;
import i1.InterfaceC3651g;
import i1.t;
import i1.u;
import i1.v;
import i1.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class o implements InputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final W2.o f18569a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f18570b;

    /* renamed from: c, reason: collision with root package name */
    public final Z f18571c;

    /* renamed from: d, reason: collision with root package name */
    public final C1067V f18572d;

    /* renamed from: e, reason: collision with root package name */
    public final c1 f18573e;

    /* renamed from: f, reason: collision with root package name */
    public int f18574f;

    /* renamed from: g, reason: collision with root package name */
    public w f18575g;

    /* renamed from: h, reason: collision with root package name */
    public int f18576h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f18577i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f18578j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public boolean f18579k = true;

    public o(w wVar, W2.o oVar, boolean z5, Z z6, C1067V c1067v, c1 c1Var) {
        this.f18569a = oVar;
        this.f18570b = z5;
        this.f18571c = z6;
        this.f18572d = c1067v;
        this.f18573e = c1Var;
        this.f18575g = wVar;
    }

    public final void a(InterfaceC3651g interfaceC3651g) {
        this.f18574f++;
        try {
            this.f18578j.add(interfaceC3651g);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i10 = this.f18574f - 1;
        this.f18574f = i10;
        if (i10 == 0) {
            ArrayList arrayList = this.f18578j;
            if (!arrayList.isEmpty()) {
                ((n) this.f18569a.f17407b).f18559c.invoke(CollectionsKt.I0(arrayList));
                arrayList.clear();
            }
        }
        return this.f18574f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z5 = this.f18579k;
        if (!z5) {
            return z5;
        }
        this.f18574f++;
        return true;
    }

    public final void c(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        boolean z5 = this.f18579k;
        if (z5) {
            return false;
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f18578j.clear();
        this.f18574f = 0;
        this.f18579k = false;
        ArrayList arrayList = ((n) this.f18569a.f17407b).f18566j;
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
        boolean z5 = this.f18579k;
        if (z5) {
            return false;
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z5 = this.f18579k;
        if (z5) {
            return false;
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z5 = this.f18579k;
        return z5 ? this.f18570b : z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        boolean z5 = this.f18579k;
        if (z5) {
            a(new C3645a(String.valueOf(charSequence), i10));
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        boolean z5 = this.f18579k;
        if (!z5) {
            return z5;
        }
        a(new C3649e(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z5 = this.f18579k;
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
        boolean z5 = this.f18579k;
        if (!z5) {
            return z5;
        }
        a(new C3653i());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        w wVar = this.f18575g;
        return TextUtils.getCapsMode(wVar.f46637a.f41673b, L.f(wVar.f46638b), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z5 = (i10 & 1) != 0;
        this.f18577i = z5;
        if (z5) {
            this.f18576h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return Mj.a.n(this.f18575g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        if (L.c(this.f18575g.f46638b)) {
            return null;
        }
        return com.bumptech.glide.d.B(this.f18575g).f41673b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        return com.bumptech.glide.d.C(this.f18575g, i10).f41673b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        return com.bumptech.glide.d.D(this.f18575g, i10).f41673b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        boolean z5 = this.f18579k;
        if (z5) {
            z5 = false;
            switch (i10) {
                case R.id.selectAll:
                    a(new v(0, this.f18575g.f46637a.f41673b.length()));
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
        boolean z5 = this.f18579k;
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
                ((n) this.f18569a.f17407b).f18560d.invoke(new i1.j(i11));
            }
            i11 = 1;
            ((n) this.f18569a.f17407b).f18560d.invoke(new i1.j(i11));
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            p pVar = new p(1, this);
            Z z5 = this.f18571c;
            int o3 = z5 != null ? Qf.b.o(z5, handwritingGesture, this.f18572d, this.f18573e, pVar) : 3;
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new H1.j(o3, 3, intConsumer));
            } else {
                intConsumer.accept(o3);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z5 = this.f18579k;
        if (z5) {
            return true;
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        Z z5;
        if (Build.VERSION.SDK_INT < 34 || (z5 = this.f18571c) == null) {
            return false;
        }
        return Qf.b.p(z5, previewableHandwritingGesture, this.f18572d, cancellationSignal);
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
            boolean r0 = r9.f18579k
            if (r0 == 0) goto L7b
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
            W2.o r4 = r9.f18569a
            java.lang.Object r4 = r4.f17407b
            Y.n r4 = (Y.n) r4
            Y.k r4 = r4.m
            java.lang.Object r7 = r4.f18548i
            monitor-enter(r7)
            r4.f18542c = r5     // Catch: java.lang.Throwable -> L71
            r4.f18543d = r6     // Catch: java.lang.Throwable -> L71
            r4.f18544e = r1     // Catch: java.lang.Throwable -> L71
            r4.f18545f = r10     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L73
            r4.f18541b = r2     // Catch: java.lang.Throwable -> L71
            java.lang.Object r10 = r4.f18549j     // Catch: java.lang.Throwable -> L71
            i1.w r10 = (i1.w) r10     // Catch: java.lang.Throwable -> L71
            if (r10 == 0) goto L73
            r4.o()     // Catch: java.lang.Throwable -> L71
            goto L73
        L71:
            r10 = move-exception
            goto L79
        L73:
            r4.f18540a = r3     // Catch: java.lang.Throwable -> L71
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L71
            monitor-exit(r7)
            return r2
        L79:
            monitor-exit(r7)
            throw r10
        L7b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.o.requestCursorUpdates(int):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z5 = this.f18579k;
        if (!z5) {
            return z5;
        }
        ((BaseInputConnection) ((n) this.f18569a.f17407b).f18567k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i10, int i11) {
        boolean z5 = this.f18579k;
        if (z5) {
            a(new t(i10, i11));
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z5 = this.f18579k;
        if (z5) {
            a(new u(String.valueOf(charSequence), i10));
        }
        return z5;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        boolean z5 = this.f18579k;
        if (!z5) {
            return z5;
        }
        a(new v(i10, i11));
        return true;
    }
}

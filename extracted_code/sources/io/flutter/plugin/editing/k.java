package io.flutter.plugin.editing;

import B.V0;
import Rh.G;
import Rh.I;
import Rh.J;
import Rh.z;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.google.android.gms.internal.measurement.C2132b7;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;

/* loaded from: classes.dex */
public final class k implements e {

    /* renamed from: a, reason: collision with root package name */
    public final View f47390a;

    /* renamed from: b, reason: collision with root package name */
    public final InputMethodManager f47391b;

    /* renamed from: c, reason: collision with root package name */
    public final AutofillManager f47392c;

    /* renamed from: d, reason: collision with root package name */
    public final J f47393d;

    /* renamed from: e, reason: collision with root package name */
    public C2132b7 f47394e = new C2132b7(1, 0);

    /* renamed from: f, reason: collision with root package name */
    public G f47395f;

    /* renamed from: g, reason: collision with root package name */
    public SparseArray f47396g;

    /* renamed from: h, reason: collision with root package name */
    public f f47397h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f47398i;

    /* renamed from: j, reason: collision with root package name */
    public InputConnection f47399j;

    /* renamed from: k, reason: collision with root package name */
    public final r f47400k;

    /* renamed from: l, reason: collision with root package name */
    public final q f47401l;
    public Rect m;
    public final ImeSyncDeferringInsetsCallback n;

    /* renamed from: o, reason: collision with root package name */
    public I f47402o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f47403p;

    public k(View view, J j10, z zVar, r rVar, q qVar) {
        this.f47390a = view;
        this.f47397h = new f(null, view);
        this.f47391b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i10 = Build.VERSION.SDK_INT;
        this.f47392c = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (i10 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.n = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
            imeSyncDeferringInsetsCallback.setImeVisibilityListener(new j(this));
        }
        this.f47393d = j10;
        j10.f14493c = new j(this);
        ((MethodChannel) j10.f14492b).a("TextInputClient.requestExistingInputState", null, null);
        this.f47400k = rVar;
        rVar.f47467g = this;
        this.f47401l = qVar;
        qVar.f47451f = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007c, code lost:
    
        if (r5 == r14.f14489e) goto L31;
     */
    @Override // io.flutter.plugin.editing.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r14) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.editing.k.a(boolean):void");
    }

    public final void b(int i10) {
        C2132b7 c2132b7 = this.f47394e;
        int i11 = c2132b7.f30155a;
        if ((i11 == 3 || i11 == 4) && c2132b7.f30156b == i10) {
            this.f47394e = new C2132b7(1, 0);
            d();
            View view = this.f47390a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.f47391b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f47398i = false;
        }
    }

    public final void c() {
        this.f47400k.f47467g = null;
        this.f47401l.f47451f = null;
        this.f47393d.f14493c = null;
        d();
        this.f47397h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.n;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public final void d() {
        G g8;
        V0 v02;
        AutofillManager autofillManager = this.f47392c;
        if (autofillManager == null || (g8 = this.f47395f) == null || (v02 = g8.f14479j) == null || this.f47396g == null) {
            return;
        }
        autofillManager.notifyViewExited(this.f47390a, ((String) v02.f1080e).hashCode());
    }
}

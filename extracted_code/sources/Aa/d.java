package Aa;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class d implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f712e = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f715c;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f713a = new LinkedHashSet();

    /* renamed from: b, reason: collision with root package name */
    public final Handler f714b = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f716d = new AtomicBoolean(false);

    public d(Activity activity) {
        this.f715c = new WeakReference(activity);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        Handler handler = this.f714b;
        if (view != null) {
            c cVar = new c(0, view, this);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                cVar.run();
            } else {
                handler.post(cVar);
            }
        }
        if (view2 != null) {
            c cVar2 = new c(0, view2, this);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                cVar2.run();
            } else {
                handler.post(cVar2);
            }
        }
    }
}

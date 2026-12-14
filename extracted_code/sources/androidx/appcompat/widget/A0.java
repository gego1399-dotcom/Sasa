package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewConfiguration;
import q.InterfaceC4612A;

/* loaded from: classes3.dex */
public abstract class A0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final float f20245a;

    /* renamed from: b, reason: collision with root package name */
    public final int f20246b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20247c;

    /* renamed from: d, reason: collision with root package name */
    public final View f20248d;

    /* renamed from: e, reason: collision with root package name */
    public RunnableC1266z0 f20249e;

    /* renamed from: f, reason: collision with root package name */
    public RunnableC1266z0 f20250f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f20251g;

    /* renamed from: h, reason: collision with root package name */
    public int f20252h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f20253i = new int[2];

    public A0(View view) {
        this.f20248d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f20245a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f20246b = tapTimeout;
        this.f20247c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        RunnableC1266z0 runnableC1266z0 = this.f20250f;
        View view = this.f20248d;
        if (runnableC1266z0 != null) {
            view.removeCallbacks(runnableC1266z0);
        }
        RunnableC1266z0 runnableC1266z02 = this.f20249e;
        if (runnableC1266z02 != null) {
            view.removeCallbacks(runnableC1266z02);
        }
    }

    public abstract InterfaceC4612A b();

    public abstract boolean c();

    public boolean d() {
        InterfaceC4612A b7 = b();
        if (b7 == null || !b7.a()) {
            return true;
        }
        b7.dismiss();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r14 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r4 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.A0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f20251g = false;
        this.f20252h = -1;
        RunnableC1266z0 runnableC1266z0 = this.f20249e;
        if (runnableC1266z0 != null) {
            this.f20248d.removeCallbacks(runnableC1266z0);
        }
    }
}

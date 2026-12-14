package L;

import D4.AbstractC0257e;
import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: L.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnAttachStateChangeListenerC0559b implements L, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {

    /* renamed from: h, reason: collision with root package name */
    public static long f9446h;

    /* renamed from: a, reason: collision with root package name */
    public final View f9447a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9449c;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9452f;

    /* renamed from: g, reason: collision with root package name */
    public long f9453g;

    /* renamed from: b, reason: collision with root package name */
    public final PriorityQueue f9448b = new PriorityQueue(11, new I3.d(1));

    /* renamed from: d, reason: collision with root package name */
    public final Choreographer f9450d = Choreographer.getInstance();

    /* renamed from: e, reason: collision with root package name */
    public final C0558a f9451e = new C0558a();

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        if (r0 >= 30.0f) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ViewOnAttachStateChangeListenerC0559b(android.view.View r5) {
        /*
            r4 = this;
            r4.<init>()
            r4.f9447a = r5
            java.util.PriorityQueue r0 = new java.util.PriorityQueue
            I3.d r1 = new I3.d
            r2 = 1
            r1.<init>(r2)
            r2 = 11
            r0.<init>(r2, r1)
            r4.f9448b = r0
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r4.f9450d = r0
            L.a r0 = new L.a
            r0.<init>()
            r4.f9451e = r0
            long r0 = L.ViewOnAttachStateChangeListenerC0559b.f9446h
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4a
            android.view.Display r0 = r5.getDisplay()
            boolean r1 = r5.isInEditMode()
            if (r1 != 0) goto L40
            if (r0 == 0) goto L40
            float r0 = r0.getRefreshRate()
            r1 = 1106247680(0x41f00000, float:30.0)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 < 0) goto L40
            goto L42
        L40:
            r0 = 1114636288(0x42700000, float:60.0)
        L42:
            r1 = 1000000000(0x3b9aca00, float:0.0047237873)
            float r1 = (float) r1
            float r1 = r1 / r0
            long r0 = (long) r1
            L.ViewOnAttachStateChangeListenerC0559b.f9446h = r0
        L4a:
            r5.addOnAttachStateChangeListener(r4)
            boolean r5 = r5.isAttachedToWindow()
            if (r5 == 0) goto L56
            r5 = 1
            r4.f9452f = r5
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: L.ViewOnAttachStateChangeListenerC0559b.<init>(android.view.View):void");
    }

    @Override // L.L
    public void a(J j10) {
        this.f9448b.add(new O(1, j10));
        if (this.f9449c) {
            return;
        }
        this.f9449c = true;
        this.f9447a.post(this);
    }

    public final boolean b() {
        C0558a c0558a = this.f9451e;
        long a2 = c0558a.a();
        AbstractC0257e.p(a2, "compose:lazy:prefetch:available_time_nanos");
        boolean z5 = true;
        if (a2 > 0) {
            PriorityQueue priorityQueue = this.f9448b;
            Object peek = priorityQueue.peek();
            Intrinsics.checkNotNull(peek);
            if (!((O) peek).f9441b.c(c0558a)) {
                priorityQueue.poll();
                z5 = false;
            }
            c0558a.f9444a = false;
        }
        return z5;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        if (this.f9452f) {
            this.f9453g = j10;
            this.f9447a.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f9452f = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f9452f = false;
        this.f9447a.removeCallbacks(this);
        this.f9450d.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.f9448b;
        if (!priorityQueue.isEmpty() && this.f9449c && this.f9452f) {
            View view = this.f9447a;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z5 = System.nanoTime() > (((long) 2) * f9446h) + nanos;
                C0558a c0558a = this.f9451e;
                c0558a.f9444a = z5;
                c0558a.f9445b = Math.max(this.f9453g, nanos) + f9446h;
                boolean z6 = false;
                while (!priorityQueue.isEmpty() && !z6) {
                    if (c0558a.f9444a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            z6 = b();
                        } finally {
                            Trace.endSection();
                        }
                    } else {
                        z6 = b();
                    }
                }
                if (z6) {
                    this.f9450d.postFrameCallback(this);
                } else {
                    this.f9449c = false;
                }
                AbstractC0257e.p(0L, "compose:lazy:prefetch:available_time_nanos");
                return;
            }
        }
        this.f9449c = false;
    }
}

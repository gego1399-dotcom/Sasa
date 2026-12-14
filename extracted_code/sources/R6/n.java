package R6;

import androidx.media3.ui.AspectRatioFrameLayout;
import java.util.Objects;
import nc.O0;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13772a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13773b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13774c;

    public /* synthetic */ n(boolean z5, int i10, Object obj) {
        this.f13772a = i10;
        this.f13774c = obj;
        this.f13773b = z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r4 != r1) goto L21;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r9 = this;
            int r0 = r9.f13772a
            r1 = 0
            switch(r0) {
                case 0: goto L95;
                case 1: goto L89;
                case 2: goto L77;
                case 3: goto L6d;
                default: goto L6;
            }
        L6:
            java.lang.Object r0 = r9.f13774c
            nc.O0 r0 = (nc.O0) r0
            java.lang.Object r2 = r0.f50144b
            nc.i0 r2 = (nc.C4390i0) r2
            boolean r3 = r2.f()
            java.lang.Boolean r4 = r2.f52689z
            r5 = 1
            if (r4 == 0) goto L21
            java.lang.Boolean r4 = r2.f52689z
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L21
            r4 = r5
            goto L22
        L21:
            r4 = r1
        L22:
            boolean r6 = r9.f13773b
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r6)
            r2.f52689z = r7
            if (r4 != r6) goto L3c
            nc.S r4 = r2.f52673g
            nc.C4390i0.m(r4)
            Kl.b r4 = r4.f52434o
            java.lang.String r7 = "Default data collection state already set to"
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r6)
            r4.c(r8, r7)
        L3c:
            boolean r4 = r2.f()
            if (r4 == r3) goto L55
            boolean r4 = r2.f()
            java.lang.Boolean r7 = r2.f52689z
            if (r7 == 0) goto L53
            java.lang.Boolean r7 = r2.f52689z
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L53
            r1 = r5
        L53:
            if (r4 == r1) goto L69
        L55:
            nc.S r1 = r2.f52673g
            nc.C4390i0.m(r1)
            Kl.b r1 = r1.f52433l
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r6)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r4 = "Default data collection is different than actual status"
            r1.d(r2, r3, r4)
        L69:
            r0.W()
            return
        L6d:
            java.lang.Object r0 = r9.f13774c
            com.adjust.sdk.ActivityHandler r0 = (com.adjust.sdk.ActivityHandler) r0
            boolean r1 = r9.f13773b
            com.adjust.sdk.ActivityHandler.access$000(r0, r1)
            return
        L77:
            java.lang.Object r0 = r9.f13774c
            A6.c r0 = (A6.c) r0
            java.lang.Object r2 = r0.f655b
            de.p r2 = (de.p) r2
            ie.g r0 = r0.v()
            boolean r3 = r9.f13773b
            r2.k(r0, r3, r1)
            return
        L89:
            r9.f13773b = r1
            java.lang.Object r0 = r9.f13774c
            androidx.media3.ui.AspectRatioFrameLayout r0 = (androidx.media3.ui.AspectRatioFrameLayout) r0
            int r1 = androidx.media3.ui.AspectRatioFrameLayout.f21870d
            r0.getClass()
            return
        L95:
            java.lang.Object r0 = r9.f13774c
            R6.o r0 = (R6.o) r0
            boolean r1 = r9.f13773b
            Y6.m.a()
            java.lang.Object r0 = r0.f13777b
            A6.c r0 = (A6.c) r0
            boolean r2 = r0.f654a
            r0.f654a = r1
            if (r2 == r1) goto Laf
            java.lang.Object r0 = r0.f655b
            R6.m r0 = (R6.m) r0
            r0.a(r1)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.n.run():void");
    }

    public n(O0 o02, boolean z5) {
        this.f13772a = 4;
        this.f13773b = z5;
        Objects.requireNonNull(o02);
        this.f13774c = o02;
    }

    public n(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.f13772a = 1;
        this.f13774c = aspectRatioFrameLayout;
    }
}

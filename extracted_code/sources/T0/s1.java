package T0;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public abstract class s1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f15455a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final T0.r1 a(T0.AbstractC0891a r6, h0.AbstractC3510v r7, p0.C4557b r8) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = T0.C0.f15187a
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            r3 = 0
            if (r0 == 0) goto L43
            r0 = 6
            fl.i r0 = Rd.A0.a(r2, r3, r3, r0)
            kotlin.Lazy r2 = T0.X.f15326l
            java.lang.Object r2 = r2.getValue()
            Aj.k r2 = (Aj.k) r2
            il.d r2 = dl.J.b(r2)
            T0.B0 r4 = new T0.B0
            r4.<init>(r0, r3, r1)
            r5 = 3
            dl.J.x(r2, r3, r3, r4, r5)
            A.P r2 = new A.P
            r4 = 19
            r2.<init>(r4, r0)
            java.lang.Object r0 = r0.n.f54460c
            monitor-enter(r0)
            java.util.List r4 = r0.n.f54466i     // Catch: java.lang.Throwable -> L40
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L40
            java.util.List r2 = kotlin.collections.CollectionsKt.plus(r4, r2)     // Catch: java.lang.Throwable -> L40
            r0.n.f54466i = r2     // Catch: java.lang.Throwable -> L40
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L40
            monitor-exit(r0)
            r0.n.a()
            goto L43
        L40:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L43:
            int r0 = r6.getChildCount()
            if (r0 <= 0) goto L56
            android.view.View r0 = r6.getChildAt(r1)
            boolean r1 = r0 instanceof androidx.compose.ui.platform.AndroidComposeView
            if (r1 == 0) goto L54
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            goto L5a
        L54:
            r0 = r3
            goto L5a
        L56:
            r6.removeAllViews()
            goto L54
        L5a:
            if (r0 != 0) goto L72
            androidx.compose.ui.platform.AndroidComposeView r0 = new androidx.compose.ui.platform.AndroidComposeView
            android.content.Context r1 = r6.getContext()
            Aj.k r2 = r7.j()
            r0.<init>(r1, r2)
            android.view.View r1 = r0.getView()
            android.view.ViewGroup$LayoutParams r2 = T0.s1.f15455a
            r6.addView(r1, r2)
        L72:
            T0.o r6 = T0.G0.f15252a
            android.view.View r6 = r0.getView()
            r1 = 2131362839(0x7f0a0417, float:1.834547E38)
            java.lang.Object r6 = r6.getTag(r1)
            boolean r2 = r6 instanceof T0.r1
            if (r2 == 0) goto L86
            r3 = r6
            T0.r1 r3 = (T0.r1) r3
        L86:
            if (r3 != 0) goto La2
            T0.r1 r3 = new T0.r1
            com.google.android.gms.auth.api.signin.internal.i r6 = new com.google.android.gms.auth.api.signin.internal.i
            androidx.compose.ui.node.LayoutNode r2 = r0.getRoot()
            r6.<init>(r2)
            h0.y r2 = new h0.y
            r2.<init>(r7, r6)
            r3.<init>(r0, r2)
            android.view.View r6 = r0.getView()
            r6.setTag(r1, r3)
        La2:
            r3.c(r8)
            Aj.k r6 = r0.getCoroutineContext()
            Aj.k r8 = r7.j()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r6 != 0) goto Lba
            Aj.k r6 = r7.j()
            r0.setCoroutineContext(r6)
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.s1.a(T0.a, h0.v, p0.b):T0.r1");
    }
}

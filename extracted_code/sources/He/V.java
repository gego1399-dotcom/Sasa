package He;

import com.google.firebase.FirebaseApp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class V implements S {

    /* renamed from: f, reason: collision with root package name */
    public static final double f6363f = Math.random();

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f6364g = 0;

    /* renamed from: a, reason: collision with root package name */
    public final FirebaseApp f6365a;

    /* renamed from: b, reason: collision with root package name */
    public final ze.d f6366b;

    /* renamed from: c, reason: collision with root package name */
    public final Ke.l f6367c;

    /* renamed from: d, reason: collision with root package name */
    public final C0431l f6368d;

    /* renamed from: e, reason: collision with root package name */
    public final Aj.k f6369e;

    public V(FirebaseApp firebaseApp, ze.d firebaseInstallations, Ke.l sessionSettings, C0431l eventGDTLogger, Aj.k backgroundDispatcher) {
        Intrinsics.d(firebaseApp, "firebaseApp");
        Intrinsics.d(firebaseInstallations, "firebaseInstallations");
        Intrinsics.d(sessionSettings, "sessionSettings");
        Intrinsics.d(eventGDTLogger, "eventGDTLogger");
        Intrinsics.d(backgroundDispatcher, "backgroundDispatcher");
        this.f6365a = firebaseApp;
        this.f6366b = firebaseInstallations;
        this.f6367c = sessionSettings;
        this.f6368d = eventGDTLogger;
        this.f6369e = backgroundDispatcher;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0084, code lost:
    
        if (r6.b(r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0086, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0049, code lost:
    
        if (r6 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(He.V r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof He.U
            if (r0 == 0) goto L13
            r0 = r6
            He.U r0 = (He.U) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            He.U r0 = new He.U
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f6361k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            He.V r5 = r0.f6360j
            kotlin.ResultKt.a(r6)
            goto L87
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            He.V r5 = r0.f6360j
            kotlin.ResultKt.a(r6)
            goto L4c
        L3c:
            kotlin.ResultKt.a(r6)
            Ie.c r6 = Ie.c.f7934a
            r0.f6360j = r5
            r0.m = r4
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L4c
            goto L86
        L4c:
            java.util.Map r6 = (java.util.Map) r6
            java.util.Collection r6 = r6.values()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r2 = r6 instanceof java.util.Collection
            if (r2 == 0) goto L62
            r2 = r6
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L62
            goto Lb9
        L62:
            java.util.Iterator r6 = r6.iterator()
        L66:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto Lb9
            java.lang.Object r2 = r6.next()
            Od.i r2 = (Od.i) r2
            Ih.d r2 = r2.f11313a
            boolean r2 = r2.h()
            if (r2 == 0) goto L66
            Ke.l r6 = r5.f6367c
            r0.f6360j = r5
            r0.m = r3
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L87
        L86:
            return r1
        L87:
            Ke.l r6 = r5.f6367c
            Ke.r r0 = r6.f9165a
            java.lang.Boolean r0 = r0.a()
            if (r0 == 0) goto L96
            boolean r4 = r0.booleanValue()
            goto La2
        L96:
            Ke.r r6 = r6.f9166b
            java.lang.Boolean r6 = r6.a()
            if (r6 == 0) goto La2
            boolean r4 = r6.booleanValue()
        La2:
            if (r4 != 0) goto La7
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        La7:
            Ke.l r5 = r5.f6367c
            double r5 = r5.a()
            double r0 = He.V.f6363f
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto Lb6
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        Lb6:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        Lb9:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: He.V.a(He.V, Cj.c):java.lang.Object");
    }
}

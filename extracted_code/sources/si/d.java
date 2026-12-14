package si;

import Gl.C;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class d implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f54903a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f54904b;

    public d(boolean z5, C c2) {
        this.f54903a = z5;
        this.f54904b = c2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, "Content-Length") != false) goto L8;
     */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
        /*
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.d(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            boolean r0 = r1.f54903a
            if (r0 == 0) goto L1d
            java.util.List r0 = Fi.t.f5242a
            java.lang.String r0 = "Content-Length"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L1d
            goto L22
        L1d:
            Gl.C r0 = r1.f54904b
            r0.a(r2, r3)
        L22:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: si.d.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}

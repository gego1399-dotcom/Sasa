package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Lcom/fingerprintjs/android/fpjs_pro_internal/Q0;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Lcom/fingerprintjs/android/fpjs_pro_internal/Q0;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class J0 extends Lambda implements Function1<SafeWithTimeoutProContext, Q0> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27205d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27206e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ W2.o f27207c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(W2.o oVar) {
        super(1);
        this.f27207c = oVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        r2 = java.lang.Boolean.valueOf(W2.o.m(r1).isManagedProfile());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 30) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0027, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 64) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x004c, code lost:
    
        r2 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.fingerprintjs.android.fpjs_pro_internal.Q0 a(com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext r6) {
        /*
            r5 = this;
            int r6 = com.fingerprintjs.android.fpjs_pro_internal.J0.f27206e
            r0 = r6 ^ 27
            r6 = r6 & 27
            int r6 = r6 << 1
            int r0 = r0 + r6
            int r6 = r0 % 128
            com.fingerprintjs.android.fpjs_pro_internal.J0.f27205d = r6
            int r0 = r0 % 2
            r6 = 0
            W2.o r1 = r5.f27207c
            if (r0 == 0) goto L2a
            android.os.UserManager r0 = W2.o.m(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getUserProfiles()
            int r0 = r0.size()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 64
            if (r2 < r3) goto L4c
            goto L3f
        L2a:
            android.os.UserManager r0 = W2.o.m(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getUserProfiles()
            int r0 = r0.size()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 < r3) goto L4c
        L3f:
            android.os.UserManager r2 = W2.o.m(r1)
            boolean r2 = r2.isManagedProfile()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L4d
        L4c:
            r2 = r6
        L4d:
            int r3 = com.fingerprintjs.android.fpjs_pro_internal.J0.f27205d
            int r3 = r3 + 3
            int r3 = r3 % 128
            com.fingerprintjs.android.fpjs_pro_internal.J0.f27206e = r3
            android.os.UserManager r1 = W2.o.m(r1)
            boolean r1 = r1.isSystemUser()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            int r3 = com.fingerprintjs.android.fpjs_pro_internal.J0.f27206e
            r4 = r3 ^ 19
            r3 = r3 & 19
            int r3 = r3 << 1
            int r4 = r4 + r3
            int r4 = r4 % 128
            com.fingerprintjs.android.fpjs_pro_internal.J0.f27205d = r4
            com.fingerprintjs.android.fpjs_pro_internal.Q0 r3 = new com.fingerprintjs.android.fpjs_pro_internal.Q0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.<init>(r0, r2, r1)
            int r0 = com.fingerprintjs.android.fpjs_pro_internal.J0.f27206e
            r1 = r0 & 1
            r0 = r0 | 1
            int r1 = r1 + r0
            int r0 = r1 % 128
            com.fingerprintjs.android.fpjs_pro_internal.J0.f27205d = r0
            int r1 = r1 % 2
            if (r1 != 0) goto L87
            return r3
        L87:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.J0.a(com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext):com.fingerprintjs.android.fpjs_pro_internal.Q0");
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Q0 invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f27206e;
        int i11 = (i10 & 91) + (i10 | 91);
        f27205d = i11 % 128;
        SafeWithTimeoutProContext safeWithTimeoutProContext2 = safeWithTimeoutProContext;
        if (i11 % 2 != 0) {
            a(safeWithTimeoutProContext2);
            throw null;
        }
        Q0 a2 = a(safeWithTimeoutProContext2);
        f27206e = (f27205d + 115) % 128;
        return a2;
    }
}

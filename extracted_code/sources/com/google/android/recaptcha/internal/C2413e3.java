package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: com.google.android.recaptcha.internal.e3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2413e3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f32281j;

    /* renamed from: k, reason: collision with root package name */
    public int f32282k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2449i3 f32283l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2413e3(C2449i3 c2449i3, Continuation continuation) {
        super(2, continuation);
        this.f32283l = c2449i3;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2413e3(this.f32283l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2413e3) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32761b
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r8.f32282k
            r3 = 0
            com.google.android.recaptcha.internal.i3 r4 = r8.f32283l
            if (r2 == 0) goto L15
            kotlin.jvm.internal.Ref$ObjectRef r1 = r8.f32281j
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L13
            goto L31
        L13:
            r9 = move-exception
            goto L38
        L15:
            kotlin.ResultKt.a(r9)
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            com.google.android.recaptcha.internal.d3 r2 = new com.google.android.recaptcha.internal.d3     // Catch: java.lang.Exception -> L34
            r2.<init>(r4, r9, r3)     // Catch: java.lang.Exception -> L34
            r8.f32281j = r9     // Catch: java.lang.Exception -> L34
            r5 = 1
            r8.f32282k = r5     // Catch: java.lang.Exception -> L34
            r5 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r9 = dl.N0.b(r5, r2, r8)     // Catch: java.lang.Exception -> L34
            if (r9 != r1) goto L31
            return r1
        L31:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L34:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L38:
            dl.t r2 = r4.f32383f
            if (r2 == 0) goto L3d
            r3 = r2
        L3d:
            java.lang.Object r2 = r1.f50892a
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            if (r2 != 0) goto L44
            r2 = r9
        L44:
            r3.h0(r2)
            com.google.android.recaptcha.internal.P r2 = com.google.android.recaptcha.internal.P.f31897c
            r4.f32379b = r2
            com.google.android.recaptcha.internal.y3 r2 = new com.google.android.recaptcha.internal.y3
            com.google.android.recaptcha.internal.x3 r3 = com.google.android.recaptcha.internal.C2583x3.f32727B0
            java.lang.Object r1 = r1.f50892a
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            if (r1 != 0) goto L56
            r1 = r9
        L56:
            boolean r4 = r1 instanceof Zc.b
            if (r4 == 0) goto La7
            Zc.b r1 = (Zc.b) r1
            com.google.android.gms.common.api.Status r1 = r1.f5104a
            int r1 = r1.f28743a
            r4 = -100
            if (r1 == r4) goto La5
            r4 = -12
            if (r1 == r4) goto La2
            r4 = -3
            if (r1 == r4) goto L9f
            r4 = -2
            if (r1 == r4) goto L9c
            r4 = -1
            if (r1 == r4) goto L99
            switch(r1) {
                case -19: goto L96;
                case -18: goto L93;
                case -17: goto L90;
                case -16: goto L8d;
                case -15: goto L8a;
                case -14: goto L87;
                default: goto L74;
            }
        L74:
            switch(r1) {
                case -9: goto L84;
                case -8: goto L81;
                case -7: goto L7e;
                case -6: goto L7b;
                case -5: goto L78;
                default: goto L77;
            }
        L77:
            goto La7
        L78:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32752S
            goto La7
        L7b:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32753T
            goto La7
        L7e:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32754U
            goto La7
        L81:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32755V
            goto La7
        L84:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32756W
            goto La7
        L87:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32758Y
            goto La7
        L8a:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32759Z
            goto La7
        L8d:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32760a0
            goto La7
        L90:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.b0
            goto La7
        L93:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.c0
            goto La7
        L96:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32764d0
            goto La7
        L99:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32749P
            goto La7
        L9c:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32750Q
            goto La7
        L9f:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32751R
            goto La7
        La2:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32757X
            goto La7
        La5:
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32766e0
        La7:
            java.lang.String r9 = r9.getMessage()
            r1 = 8
            r2.<init>(r3, r0, r9, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2413e3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package I2;

import android.os.Bundle;
import c3.C1550C;
import java.io.IOException;

/* renamed from: I2.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0493k extends z2.G {

    /* renamed from: c, reason: collision with root package name */
    public final int f7255c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7256d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7257e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.media3.common.b f7258f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7259g;

    /* renamed from: h, reason: collision with root package name */
    public final C1550C f7260h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f7261i;

    public C0493k(int i10, Exception exc, int i11) {
        this(i10, exc, i11, null, -1, null, 4, null, false);
    }

    public static C0493k b(Exception exc, String str, int i10, androidx.media3.common.b bVar, int i11, C1550C c1550c, boolean z5, int i12) {
        if (bVar == null) {
            i11 = 4;
        }
        return new C0493k(1, exc, i12, str, i10, bVar, i11, c1550c, z5);
    }

    public static C0493k c(IOException iOException, int i10) {
        return new C0493k(0, iOException, i10);
    }

    public static C0493k d(RuntimeException runtimeException, int i10) {
        return new C0493k(2, runtimeException, i10);
    }

    public final C0493k a(C1550C c1550c) {
        String message = getMessage();
        String str = C2.P.f2293a;
        return new C0493k(message, getCause(), this.f58766a, this.f7255c, this.f7256d, this.f7257e, this.f7258f, this.f7259g, c1550c, this.f58767b, this.f7261i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0493k(String str, Throwable th2, int i10, int i11, String str2, int i12, androidx.media3.common.b bVar, int i13, C1550C c1550c, long j10, boolean z5) {
        super(str, th2, i10, j10);
        Bundle bundle = Bundle.EMPTY;
        P4.y.k(!z5 || i11 == 1);
        P4.y.k(th2 != null || i11 == 3);
        this.f7255c = i11;
        this.f7256d = str2;
        this.f7257e = i12;
        this.f7258f = bVar;
        this.f7259g = i13;
        this.f7260h = c1550c;
        this.f7261i = z5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0493k(int r14, java.lang.Exception r15, int r16, java.lang.String r17, int r18, androidx.media3.common.b r19, int r20, c3.C1550C r21, boolean r22) {
        /*
            r13 = this;
            if (r14 == 0) goto L43
            r0 = 1
            if (r14 == r0) goto L14
            r0 = 3
            if (r14 == r0) goto L11
            java.lang.String r0 = "Unexpected runtime error"
        La:
            r5 = r17
            r6 = r18
            r7 = r19
            goto L4b
        L11:
            java.lang.String r0 = "Remote error"
            goto La
        L14:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r5 = r17
            r0.append(r5)
            java.lang.String r1 = " error, index="
            r0.append(r1)
            r6 = r18
            r0.append(r6)
            java.lang.String r1 = ", format="
            r0.append(r1)
            r7 = r19
            r0.append(r7)
            java.lang.String r1 = ", format_supported="
            r0.append(r1)
            java.lang.String r1 = C2.P.B(r20)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L4b
        L43:
            r5 = r17
            r6 = r18
            r7 = r19
            java.lang.String r0 = "Source error"
        L4b:
            r1 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L58
            java.lang.String r1 = ": null"
            java.lang.String r0 = j0.f.h(r0, r1)
        L58:
            r1 = r0
            long r10 = android.os.SystemClock.elapsedRealtime()
            r0 = r13
            r4 = r14
            r2 = r15
            r3 = r16
            r8 = r20
            r9 = r21
            r12 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.C0493k.<init>(int, java.lang.Exception, int, java.lang.String, int, androidx.media3.common.b, int, c3.C, boolean):void");
    }
}

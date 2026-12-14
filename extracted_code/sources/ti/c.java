package Ti;

import Aj.k;
import dl.C3029F;
import dl.C3059o0;
import dl.C3064r0;
import dl.InterfaceC3061p0;
import io.ktor.utils.io.InterfaceC3796t;
import io.ktor.utils.io.K;
import io.ktor.utils.io.L;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import pl.C4601a;
import pl.C4602b;

/* loaded from: classes4.dex */
public final class c implements InterfaceC3796t {

    /* renamed from: b, reason: collision with root package name */
    public final C4602b f15832b;

    /* renamed from: c, reason: collision with root package name */
    public L f15833c;

    /* renamed from: d, reason: collision with root package name */
    public final C4601a f15834d;

    /* renamed from: e, reason: collision with root package name */
    public final C3064r0 f15835e;

    /* renamed from: f, reason: collision with root package name */
    public final k f15836f;

    public c(C4602b c4602b, k parent) {
        Intrinsics.d(parent, "parent");
        this.f15832b = c4602b;
        this.f15834d = new C4601a();
        C3064r0 c3064r0 = new C3064r0((InterfaceC3061p0) parent.get(C3059o0.f43021a));
        this.f15835e = c3064r0;
        this.f15836f = parent.plus(c3064r0).plus(new C3029F("RawSourceChannel"));
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final void a(Throwable th2) {
        if (this.f15833c != null) {
            return;
        }
        String message = th2.getMessage();
        if (message == null) {
            message = "Channel was cancelled";
        }
        this.f15835e.b(kotlin.jvm.internal.k.a(message, th2));
        this.f15832b.close();
        String message2 = th2.getMessage();
        this.f15833c = new L(new IOException(message2 != null ? message2 : "Channel was cancelled", th2));
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final Throwable b() {
        L l10 = this.f15833c;
        if (l10 != null) {
            return l10.a(K.f47651a);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // io.ktor.utils.io.InterfaceC3796t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(int r6, Cj.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof Ti.b
            if (r0 == 0) goto L13
            r0 = r7
            Ti.b r0 = (Ti.b) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            Ti.b r0 = new Ti.b
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f15830k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            int r6 = r0.f15829j
            kotlin.ResultKt.a(r7)
            goto L52
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.a(r7)
            io.ktor.utils.io.L r7 = r5.f15833c
            if (r7 == 0) goto L3d
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L3d:
            B.e0 r7 = new B.e0
            r2 = 0
            r4 = 12
            r7.<init>(r5, r6, r2, r4)
            r0.f15829j = r6
            r0.m = r3
            Aj.k r2 = r5.f15836f
            java.lang.Object r7 = dl.J.C(r2, r7, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            pl.a r7 = r5.f15834d
            long r0 = kotlin.jvm.internal.k.G(r7)
            long r6 = (long) r6
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L5e
            goto L5f
        L5e:
            r3 = 0
        L5f:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Ti.c.c(int, Cj.c):java.lang.Object");
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final C4601a d() {
        return this.f15834d;
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final boolean e() {
        return this.f15833c != null && this.f15834d.n1();
    }
}

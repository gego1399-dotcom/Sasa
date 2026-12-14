package i4;

import bl.C1543a;
import de.C2960k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;

/* renamed from: i4.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3687f implements InterfaceC3683b {

    /* renamed from: a, reason: collision with root package name */
    public final w f46875a;

    /* renamed from: b, reason: collision with root package name */
    public final w f46876b;

    /* renamed from: c, reason: collision with root package name */
    public final C2960k f46877c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadLocal f46878d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f46879e;

    /* renamed from: f, reason: collision with root package name */
    public final long f46880f;

    /* renamed from: g, reason: collision with root package name */
    public final int f46881g;

    public C3687f(V2.r rVar) {
        this.f46877c = new C2960k(28);
        this.f46878d = new ThreadLocal();
        io.sentry.util.g gVar = C1543a.f23213b;
        this.f46880f = za.f.A0(30, bl.c.f23222e);
        this.f46881g = 2;
        w wVar = new w(1, new com.deliveryhero.perseus.e(9, rVar));
        this.f46875a = wVar;
        this.f46876b = wVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014e A[Catch: all -> 0x01aa, TRY_LEAVE, TryCatch #3 {all -> 0x01aa, blocks: (B:55:0x0125, B:59:0x0143, B:61:0x014e, B:65:0x01ae, B:66:0x01b5), top: B:54:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ae A[Catch: all -> 0x01aa, TRY_ENTER, TryCatch #3 {all -> 0x01aa, blocks: (B:55:0x0125, B:59:0x0143, B:61:0x014e, B:65:0x01ae, B:66:0x01b5), top: B:54:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    @Override // i4.InterfaceC3683b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(boolean r17, kotlin.jvm.functions.Function2 r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.C3687f.V(boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f46879e) {
            return;
        }
        this.f46879e = true;
        this.f46875a.c();
        this.f46876b.c();
    }

    public C3687f(final V2.r rVar, final String fileName, int i10) {
        Intrinsics.d(fileName, "fileName");
        this.f46877c = new C2960k(28);
        this.f46878d = new ThreadLocal();
        io.sentry.util.g gVar = C1543a.f23213b;
        this.f46880f = za.f.A0(30, bl.c.f23222e);
        this.f46881g = 2;
        if (i10 > 0) {
            final int i11 = 0;
            this.f46875a = new w(i10, new Function0() { // from class: i4.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i11) {
                        case 0:
                            InterfaceC4643a d7 = rVar.d(fileName);
                            P4.y.S("PRAGMA query_only = 1", d7);
                            return d7;
                        default:
                            return rVar.d(fileName);
                    }
                }
            });
            final int i12 = 1;
            this.f46876b = new w(1, new Function0() { // from class: i4.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i12) {
                        case 0:
                            InterfaceC4643a d7 = rVar.d(fileName);
                            P4.y.S("PRAGMA query_only = 1", d7);
                            return d7;
                        default:
                            return rVar.d(fileName);
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
    }
}

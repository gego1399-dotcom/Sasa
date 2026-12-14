package v8;

import Rd.A0;
import Rh.C;
import dc.C2912h0;
import de.C2959j;
import dl.G;
import dl.J;
import fl.EnumC3320a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final C2912h0 f56670a;

    /* renamed from: b, reason: collision with root package name */
    public final int f56671b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC5029a f56672c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC5029a f56673d;

    /* renamed from: e, reason: collision with root package name */
    public final int f56674e;

    /* renamed from: f, reason: collision with root package name */
    public final A1.f f56675f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f56676g;

    /* renamed from: h, reason: collision with root package name */
    public final fl.i f56677h;

    public e(G scope, C2912h0 c2912h0) {
        Set flushEvents = f.f56678a;
        C2959j c2959j = new C2959j(scope);
        A8.a aVar = new A8.a(scope);
        A1.f fVar = new A1.f(3);
        Intrinsics.d(scope, "scope");
        Intrinsics.d(flushEvents, "flushEvents");
        this.f56670a = c2912h0;
        this.f56671b = 20;
        this.f56672c = c2959j;
        this.f56673d = aVar;
        this.f56674e = 3;
        this.f56675f = fVar;
        HashSet hashSet = new HashSet();
        Iterator it = flushEvents.iterator();
        while (it.hasNext()) {
            hashSet.add(((K8.e) it.next()).f9110a);
        }
        this.f56676g = hashSet;
        Continuation continuation = null;
        this.f56677h = A0.a(this.f56671b * 2, EnumC3320a.f44790b, null, 4);
        int i10 = this.f56671b;
        this.f56675f.getClass();
        if (i10 > 40) {
            throw new IllegalArgumentException(C.j(i10, "batchSize (", ") must be <= buffer capacity (40)").toString());
        }
        J.x(scope, null, null, new u8.g(this, continuation, 0), 3);
        J.x(scope, null, null, new u8.g(this, continuation, 1), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if (r11 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        if (r11 == r2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d4, code lost:
    
        if (r10.a(r1) == r2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d6, code lost:
    
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b9 -> B:15:0x004f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ca -> B:15:0x004f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00d4 -> B:15:0x004f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(v8.e r10, Cj.c r11) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.e.b(v8.e, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Cj.c r9) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.e.a(Cj.c):java.lang.Object");
    }
}

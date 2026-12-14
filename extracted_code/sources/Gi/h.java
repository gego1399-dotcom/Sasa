package Gi;

import F.Z;
import io.ktor.utils.io.U;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f5758a = ArraysKt.o0(new Character[]{'/', '?', '#', '@'});

    /* renamed from: b, reason: collision with root package name */
    public static final int f5759b;

    static {
        List list = U.f47662b;
        f5759b = 6;
        List from = CollectionsKt.listOf("HTTP/1.0", "HTTP/1.1");
        Intrinsics.d(from, "from");
        io.sentry.config.a.r(from, new Z(6), new Aj.c(2, (byte) 0));
    }

    public static final void a(Hi.c cVar, char c2) {
        throw new o("Character with code " + (c2 & 255) + " is not allowed in header names, \n" + ((Object) cVar));
    }

    public static final int b(Hi.c cVar, Hi.g gVar) {
        int i10 = gVar.f6664c;
        for (int i11 = gVar.f6663b; i11 < i10; i11++) {
            char charAt = cVar.charAt(i11);
            if (charAt == ':' && i11 != gVar.f6663b) {
                gVar.f6663b = i11 + 1;
                return i11;
            }
            if (Intrinsics.e(charAt, 32) <= 0 || StringsKt.x1("\"(),/:;<=>?@[\\]{}", charAt)) {
                int i12 = gVar.f6663b;
                if (charAt == ':') {
                    throw new o("Empty header names are not allowed as per RFC7230.");
                }
                if (i11 == i12) {
                    throw new o("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.");
                }
                a(cVar, charAt);
                throw null;
            }
        }
        throw new o("No colon in HTTP header in " + cVar.subSequence(gVar.f6663b, gVar.f6664c).toString() + " in builder: \n" + ((Object) cVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c6, code lost:
    
        a(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c9, code lost:
    
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b A[Catch: all -> 0x007f, TryCatch #0 {all -> 0x007f, blocks: (B:14:0x0072, B:16:0x007b, B:19:0x0083, B:22:0x008e, B:25:0x009a, B:58:0x00a6, B:30:0x00ab, B:31:0x00d6, B:32:0x005a, B:38:0x00b2, B:51:0x00c6, B:52:0x00c9, B:48:0x00ca, B:56:0x00d0, B:61:0x00e5, B:62:0x00ec, B:63:0x00ed, B:65:0x00f7), top: B:13:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083 A[Catch: all -> 0x007f, TryCatch #0 {all -> 0x007f, blocks: (B:14:0x0072, B:16:0x007b, B:19:0x0083, B:22:0x008e, B:25:0x009a, B:58:0x00a6, B:30:0x00ab, B:31:0x00d6, B:32:0x005a, B:38:0x00b2, B:51:0x00c6, B:52:0x00c9, B:48:0x00ca, B:56:0x00d0, B:61:0x00e5, B:62:0x00ec, B:63:0x00ed, B:65:0x00f7), top: B:13:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x006d -> B:13:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(io.ktor.utils.io.InterfaceC3796t r17, Hi.c r18, Hi.g r19, Cj.c r20) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Gi.h.c(io.ktor.utils.io.t, Hi.c, Hi.g, Cj.c):java.lang.Object");
    }

    public static final void d(Hi.b bVar) {
        if (StringsKt.z1(bVar, ":")) {
            throw new o("Host header with ':' should contains port: " + ((Object) bVar));
        }
        for (int i10 = 0; i10 < bVar.length(); i10++) {
            Character valueOf = Character.valueOf(bVar.charAt(i10));
            Set set = f5758a;
            if (set.contains(valueOf)) {
                throw new o("Host cannot contain any of the following symbols: " + set);
            }
        }
    }
}

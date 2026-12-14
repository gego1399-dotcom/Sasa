package si;

import Gl.G;
import Gl.w;
import Vl.AbstractC1011b;
import Vl.C1014e;
import Vl.InterfaceC1020k;
import io.ktor.utils.io.InterfaceC3796t;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;

/* loaded from: classes4.dex */
public final class g extends G {

    /* renamed from: a, reason: collision with root package name */
    public final Long f54906a;

    /* renamed from: b, reason: collision with root package name */
    public final Function0 f54907b;

    public g(Long l10, Function0 function0) {
        this.f54906a = l10;
        this.f54907b = function0;
    }

    @Override // Gl.G
    public final long a() {
        Long l10 = this.f54906a;
        if (l10 != null) {
            return l10.longValue();
        }
        return -1L;
    }

    @Override // Gl.G
    public final w b() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // Gl.G
    public final void c(InterfaceC1020k interfaceC1020k) {
        ?? r6;
        try {
            InterfaceC3796t interfaceC3796t = (InterfaceC3796t) this.f54907b.invoke();
            Intrinsics.d(interfaceC3796t, "<this>");
            C1014e i10 = AbstractC1011b.i(new Ti.a(0, interfaceC3796t));
            Long th2 = null;
            try {
                Long valueOf = Long.valueOf(interfaceC1020k.S(i10));
                try {
                    i10.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
                Long l10 = th2;
                th2 = valueOf;
                r6 = l10;
            } catch (Throwable th4) {
                try {
                    i10.close();
                    r6 = th4;
                } catch (Throwable th5) {
                    k.i(th4, th5);
                    r6 = th4;
                }
            }
            if (r6 != 0) {
                throw r6;
            }
            th2.getClass();
        } catch (IOException e10) {
            throw e10;
        } catch (Throwable th6) {
            throw new f(th6);
        }
    }
}

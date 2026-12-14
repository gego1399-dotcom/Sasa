package ui;

import dl.InterfaceC3073z;
import java.io.IOException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003¨\u0006\u0004"}, d2 = {"Lui/F;", "Ljava/io/IOException;", "Lkotlinx/io/IOException;", "Ldl/z;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class F extends IOException implements InterfaceC3073z {

    /* renamed from: a, reason: collision with root package name */
    public final String f55857a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f55858b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public F(java.lang.String r3, java.lang.Long r4, java.lang.Throwable r5) {
        /*
            r2 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Request timeout has expired [url="
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r1 = ", request_timeout="
            r0.append(r1)
            if (r4 != 0) goto L19
            java.lang.String r1 = "unknown"
            goto L1a
        L19:
            r1 = r4
        L1a:
            r0.append(r1)
            java.lang.String r1 = " ms]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.<init>(r0, r5)
            r2.f55857a = r3
            r2.f55858b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ui.F.<init>(java.lang.String, java.lang.Long, java.lang.Throwable):void");
    }

    @Override // dl.InterfaceC3073z
    public final Throwable a() {
        return new F(this.f55857a, this.f55858b, getCause());
    }
}

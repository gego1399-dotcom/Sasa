package com.incognia.internal;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Dv {
    public static final long sVU = TimeUnit.MINUTES.toMillis(5);

    /* renamed from: W, reason: collision with root package name */
    public final XMI f35359W;

    /* renamed from: b, reason: collision with root package name */
    public final Ssq f35360b;

    /* renamed from: f9, reason: collision with root package name */
    public final Nkf f35361f9;

    public Dv(Ssq ssq, XMI xmi, W6 w6) {
        this.f35360b = ssq;
        this.f35359W = xmi;
        this.f35361f9 = new Nkf(w6, sVU);
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0243, code lost:
    
        if (20 > (((r3 == null || (r3 = r3.f36487b) == null) ? 0 : r3.size()) - r6.size())) goto L139;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.incognia.internal.Ox r32) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Dv.W(com.incognia.internal.Ox):void");
    }

    public final synchronized U6T b(Ox ox) {
        U6T u6t;
        try {
            if (!this.f35361f9.b() && (u6t = (U6T) this.f35361f9.sVU) != null) {
                int b7 = ox.b();
                if ((u6t.f36486W.isEmpty() || b7 != (u6t.b() & b7)) ? false : u6t.b(ox)) {
                }
            }
            W(ox);
        } catch (Throwable unused) {
            return null;
        }
        return (U6T) this.f35361f9.sVU;
    }
}

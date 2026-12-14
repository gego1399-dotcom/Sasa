package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import java.util.UUID;
import tc.InterfaceC4867c;

/* loaded from: classes3.dex */
public final class L7 implements RemoteCall, InterfaceC4867c {

    /* renamed from: a, reason: collision with root package name */
    public static final L7 f29813a = new L7();

    /* renamed from: b, reason: collision with root package name */
    public static final L7 f29814b = new L7();

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ L7 f29815c = new L7();

    public static RunnableC2243m8 a(String str) {
        boolean z5;
        InterfaceC2312t8 g22;
        AbstractC2273p8 abstractC2273p8 = C2263o8.f30343e;
        C2302s8 c2 = AbstractC2173f8.c();
        InterfaceC2312t8 interfaceC2312t8 = c2.f30425b;
        if (interfaceC2312t8 == C2233l8.f30304g) {
            interfaceC2312t8 = null;
            AbstractC2173f8.b(c2, null);
            z5 = true;
        } else {
            z5 = false;
        }
        if (interfaceC2312t8 == null) {
            UUID b7 = C2183g8.f30215c.b();
            String a2 = W7.a(b7);
            Z7 z72 = C2213j8.f30281g;
            hd.S s6 = (hd.S) AbstractC2173f8.f30202a.get();
            if (!s6.isEmpty()) {
                s6.forEach(new C2203i8(1));
            }
            g22 = new C2223k8(b7, a2, str, abstractC2273p8, z72, c2);
        } else {
            g22 = interfaceC2312t8 instanceof InterfaceC2123a8 ? ((InterfaceC2123a8) interfaceC2312t8).g2(str, abstractC2273p8, false, c2) : interfaceC2312t8.T0(str, abstractC2273p8, c2);
        }
        AbstractC2173f8.b(c2, g22);
        return new RunnableC2243m8(g22, z5);
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public /* synthetic */ void accept(Object obj, Object obj2) {
        int i10 = C2230l5.m;
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        AbstractC2245n0 f6;
        zzjh zzjhVar = (zzjh) task.j();
        O5 y6 = P5.y();
        String str = zzjhVar.f30547a;
        y6.c();
        ((P5) y6.f30299b).z(str);
        String str2 = zzjhVar.f30549c;
        y6.c();
        ((P5) y6.f30299b).B(str2);
        boolean z5 = zzjhVar.f30552f;
        y6.c();
        ((P5) y6.f30299b).E(z5);
        long j10 = zzjhVar.f30553g;
        y6.c();
        ((P5) y6.f30299b).F(j10);
        byte[] bArr = zzjhVar.f30548b;
        if (bArr != null) {
            U y10 = V.y(0, bArr.length, bArr);
            y6.c();
            ((P5) y6.f30299b).A(y10);
        }
        for (zzjf zzjfVar : zzjhVar.f30550d) {
            for (zzjo zzjoVar : zzjfVar.f30544b) {
                int i10 = zzjoVar.f30571g;
                String str3 = zzjoVar.f30565a;
                if (i10 == 1) {
                    Q5 y11 = R5.y();
                    y11.i(str3);
                    if (i10 != 1) {
                        throw new IllegalArgumentException("Not a long type");
                    }
                    long j11 = zzjoVar.f30566b;
                    y11.c();
                    ((R5) y11.f30299b).B(j11);
                    f6 = y11.f();
                } else if (i10 == 2) {
                    Q5 y12 = R5.y();
                    y12.i(str3);
                    if (i10 != 2) {
                        throw new IllegalArgumentException("Not a boolean type");
                    }
                    boolean z6 = zzjoVar.f30567c;
                    y12.c();
                    ((R5) y12.f30299b).C(z6);
                    f6 = y12.f();
                } else if (i10 == 3) {
                    Q5 y13 = R5.y();
                    y13.i(str3);
                    if (i10 != 3) {
                        throw new IllegalArgumentException("Not a double type");
                    }
                    double d7 = zzjoVar.f30568d;
                    y13.c();
                    ((R5) y13.f30299b).D(d7);
                    f6 = y13.f();
                } else if (i10 == 4) {
                    Q5 y14 = R5.y();
                    y14.i(str3);
                    if (i10 != 4) {
                        throw new IllegalArgumentException("Not a String type");
                    }
                    String str4 = (String) Preconditions.checkNotNull(zzjoVar.f30569e);
                    y14.c();
                    ((R5) y14.f30299b).E(str4);
                    f6 = y14.f();
                } else {
                    if (i10 != 5) {
                        throw new IllegalArgumentException(A.B.j(i10, "Unrecognized flag type: ", new StringBuilder(String.valueOf(i10).length() + 24)));
                    }
                    Q5 y15 = R5.y();
                    y15.i(str3);
                    if (i10 != 5) {
                        throw new IllegalArgumentException("Not a bytes type");
                    }
                    byte[] bArr2 = (byte[]) Preconditions.checkNotNull(zzjoVar.f30570f);
                    U u = V.f30011b;
                    U y16 = V.y(0, bArr2.length, bArr2);
                    y15.c();
                    ((R5) y15.f30299b).F(y16);
                    f6 = y15.f();
                }
                y6.c();
                ((P5) y6.f30299b).C((R5) f6);
            }
            String[] strArr = zzjfVar.f30545c;
            if (strArr != null) {
                for (String str5 : strArr) {
                    y6.c();
                    ((P5) y6.f30299b).D(str5);
                }
            }
        }
        return (P5) y6.f();
    }
}

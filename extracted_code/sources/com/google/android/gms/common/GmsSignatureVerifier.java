package com.google.android.gms.common;

import P4.y;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class GmsSignatureVerifier {
    static {
        cc.d dVar = cc.g.f23678b;
        cc.h hVar = cc.h.f23679e;
        j jVar = o.f29152f;
        Object[] objArr = {jVar.G0(), o.f29150d.G0(), o.f29148b.G0()};
        y.N0(3, objArr);
        cc.h A9 = cc.g.A(3, objArr);
        Preconditions.checkNotNull(A9);
        cc.g z5 = cc.g.z(A9);
        j jVar2 = o.f29151e;
        byte[] G02 = jVar2.G0();
        j jVar3 = o.f29149c;
        Object[] objArr2 = {G02, jVar3.G0(), o.f29147a.G0()};
        y.N0(3, objArr2);
        cc.h A10 = cc.g.A(3, objArr2);
        Preconditions.checkNotNull(A10);
        cc.g z6 = cc.g.z(A10);
        if (z5.isEmpty() && z6.isEmpty()) {
            throw new IllegalStateException("Either orderedTestCerts or orderedProdCerts must have at least one cert");
        }
        Object[] objArr3 = {jVar.G0()};
        y.N0(1, objArr3);
        cc.h A11 = cc.g.A(1, objArr3);
        Preconditions.checkNotNull(A11);
        cc.g z10 = cc.g.z(A11);
        Object[] objArr4 = {jVar2.G0(), jVar3.G0()};
        y.N0(2, objArr4);
        cc.h A12 = cc.g.A(2, objArr4);
        Preconditions.checkNotNull(A12);
        cc.g z11 = cc.g.z(A12);
        if (z10.isEmpty() && z11.isEmpty()) {
            throw new IllegalStateException("Either orderedTestCerts or orderedProdCerts must have at least one cert");
        }
        new HashMap();
    }
}

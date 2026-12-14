package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.b6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2131b6 extends U1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f30154c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2131b6(String str, int i10) {
        super(str);
        this.f30154c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.U1
    public final G2 b(B.V0 v02, List list) {
        switch (this.f30154c) {
            case 0:
                return G2.f29674n0;
            case 1:
            case 2:
                return this;
            case 3:
                return new C2305t1(Double.valueOf(0.0d));
            default:
                return G2.f29674n0;
        }
    }
}

package yl;

import Hh.H;
import ci.C1636m;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class i extends C1636m {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f58616e;

    public i(H h6, boolean z5) {
        super(h6);
        this.f58616e = z5;
    }

    @Override // ci.C1636m
    public final void k(String value) {
        Intrinsics.d(value, "value");
        if (this.f58616e) {
            super.k(value);
        } else {
            i(value);
        }
    }
}

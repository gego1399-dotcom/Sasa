package yl;

import Hh.H;
import ci.C1636m;
import kotlin.UByte;
import kotlin.UInt;

/* loaded from: classes4.dex */
public final class j extends C1636m {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f58617e;

    public j(H h6, boolean z5) {
        super(h6);
        this.f58617e = z5;
    }

    @Override // ci.C1636m
    public final void e(byte b7) {
        boolean z5 = this.f58617e;
        byte m77constructorimpl = UByte.m77constructorimpl(b7);
        if (z5) {
            k(String.valueOf(m77constructorimpl & 255));
        } else {
            i(String.valueOf(m77constructorimpl & 255));
        }
    }

    @Override // ci.C1636m
    public final void g(int i10) {
        boolean z5 = this.f58617e;
        String unsignedString = Integer.toUnsignedString(UInt.m78constructorimpl(i10));
        if (z5) {
            k(unsignedString);
        } else {
            i(unsignedString);
        }
    }

    @Override // ci.C1636m
    public final void h(long j10) {
        boolean z5 = this.f58617e;
        String unsignedString = Long.toUnsignedString(j10);
        if (z5) {
            k(unsignedString);
        } else {
            i(unsignedString);
        }
    }

    @Override // ci.C1636m
    public final void j(short s6) {
        if (this.f58617e) {
            k(String.valueOf(s6 & 65535));
        } else {
            i(String.valueOf(s6 & 65535));
        }
    }
}

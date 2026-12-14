package yl;

import androidx.room.I;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import nc.C4417u;
import xl.AbstractC5236d;

/* loaded from: classes4.dex */
public final class l extends I {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC5355a f58619b;

    /* renamed from: c, reason: collision with root package name */
    public final C4417u f58620c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AbstractC5355a abstractC5355a, AbstractC5236d json) {
        super(27);
        Intrinsics.d(json, "json");
        this.f58619b = abstractC5355a;
        this.f58620c = json.f57787b;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030 A[Catch: IllegalArgumentException -> 0x0037, TryCatch #0 {IllegalArgumentException -> 0x0037, blocks: (B:3:0x0007, B:5:0x0014, B:8:0x0023, B:10:0x0030, B:13:0x0033, B:14:0x0036), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033 A[Catch: IllegalArgumentException -> 0x0037, TryCatch #0 {IllegalArgumentException -> 0x0037, blocks: (B:3:0x0007, B:5:0x0014, B:8:0x0023, B:10:0x0030, B:13:0x0033, B:14:0x0036), top: B:2:0x0007 }] */
    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte H() {
        /*
            r5 = this;
            yl.a r0 = r5.f58619b
            java.lang.String r1 = r0.l()
            r2 = 0
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L37
            r3 = 10
            kotlin.UInt r3 = Mj.a.W(r3, r1)     // Catch: java.lang.IllegalArgumentException -> L37
            if (r3 == 0) goto L2d
            int r3 = r3.f50805a     // Catch: java.lang.IllegalArgumentException -> L37
            r4 = 255(0xff, float:3.57E-43)
            int r4 = kotlin.UInt.m78constructorimpl(r4)     // Catch: java.lang.IllegalArgumentException -> L37
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L37
            if (r4 <= 0) goto L23
            goto L2d
        L23:
            byte r3 = (byte) r3     // Catch: java.lang.IllegalArgumentException -> L37
            byte r3 = kotlin.UByte.m77constructorimpl(r3)     // Catch: java.lang.IllegalArgumentException -> L37
            kotlin.UByte r3 = kotlin.UByte.m76boximpl(r3)     // Catch: java.lang.IllegalArgumentException -> L37
            goto L2e
        L2d:
            r3 = r2
        L2e:
            if (r3 == 0) goto L33
            byte r0 = r3.f50804a     // Catch: java.lang.IllegalArgumentException -> L37
            return r0
        L33:
            kotlin.text.p.g1(r1)     // Catch: java.lang.IllegalArgumentException -> L37
            throw r2     // Catch: java.lang.IllegalArgumentException -> L37
        L37:
            java.lang.String r3 = "Failed to parse type 'UByte' for input '"
            r4 = 39
            java.lang.String r1 = Rh.C.i(r4, r3, r1)
            r3 = 0
            r4 = 6
            yl.AbstractC5355a.r(r0, r1, r3, r2, r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: yl.l.H():byte");
    }

    @Override // vl.InterfaceC5072a
    public final C4417u d() {
        return this.f58620c;
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final int h() {
        AbstractC5355a abstractC5355a = this.f58619b;
        String l10 = abstractC5355a.l();
        try {
            Intrinsics.d(l10, "<this>");
            UInt W5 = Mj.a.W(10, l10);
            if (W5 != null) {
                return W5.f50805a;
            }
            kotlin.text.p.g1(l10);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5355a.r(abstractC5355a, Rh.C.i('\'', "Failed to parse type 'UInt' for input '", l10), 0, null, 6);
            throw null;
        }
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final long j() {
        AbstractC5355a abstractC5355a = this.f58619b;
        String l10 = abstractC5355a.l();
        try {
            Intrinsics.d(l10, "<this>");
            kotlin.p X10 = Mj.a.X(l10);
            if (X10 != null) {
                return X10.f50912a;
            }
            kotlin.text.p.g1(l10);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5355a.r(abstractC5355a, Rh.C.i('\'', "Failed to parse type 'ULong' for input '", l10), 0, null, 6);
            throw null;
        }
    }

    @Override // vl.InterfaceC5072a
    public final int l(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[Catch: IllegalArgumentException -> 0x0035, TryCatch #0 {IllegalArgumentException -> 0x0035, blocks: (B:3:0x0007, B:5:0x0014, B:8:0x0024, B:10:0x002e, B:13:0x0031, B:14:0x0034), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031 A[Catch: IllegalArgumentException -> 0x0035, TryCatch #0 {IllegalArgumentException -> 0x0035, blocks: (B:3:0x0007, B:5:0x0014, B:8:0x0024, B:10:0x002e, B:13:0x0031, B:14:0x0034), top: B:2:0x0007 }] */
    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final short p() {
        /*
            r5 = this;
            yl.a r0 = r5.f58619b
            java.lang.String r1 = r0.l()
            r2 = 0
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L35
            r3 = 10
            kotlin.UInt r3 = Mj.a.W(r3, r1)     // Catch: java.lang.IllegalArgumentException -> L35
            if (r3 == 0) goto L2b
            int r3 = r3.f50805a     // Catch: java.lang.IllegalArgumentException -> L35
            r4 = 65535(0xffff, float:9.1834E-41)
            int r4 = kotlin.UInt.m78constructorimpl(r4)     // Catch: java.lang.IllegalArgumentException -> L35
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L35
            if (r4 <= 0) goto L24
            goto L2b
        L24:
            short r3 = (short) r3     // Catch: java.lang.IllegalArgumentException -> L35
            kotlin.s r4 = new kotlin.s     // Catch: java.lang.IllegalArgumentException -> L35
            r4.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L35
            goto L2c
        L2b:
            r4 = r2
        L2c:
            if (r4 == 0) goto L31
            short r0 = r4.f50915a     // Catch: java.lang.IllegalArgumentException -> L35
            return r0
        L31:
            kotlin.text.p.g1(r1)     // Catch: java.lang.IllegalArgumentException -> L35
            throw r2     // Catch: java.lang.IllegalArgumentException -> L35
        L35:
            java.lang.String r3 = "Failed to parse type 'UShort' for input '"
            r4 = 39
            java.lang.String r1 = Rh.C.i(r4, r3, r1)
            r3 = 0
            r4 = 6
            yl.AbstractC5355a.r(r0, r1, r3, r2, r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: yl.l.p():short");
    }
}

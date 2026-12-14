package wd;

import A.s0;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import od.AbstractC4497b;

/* renamed from: wd.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5100a extends AbstractC4497b {

    /* renamed from: b, reason: collision with root package name */
    public final C5102c f57013b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f57014c;

    public C5100a(C5102c c5102c, Integer num) {
        this.f57013b = c5102c;
        this.f57014c = num;
    }

    public static C5100a c(C5102c c5102c, s0 s0Var, Integer num) {
        if (s0Var.K() != 32) {
            throw new GeneralSecurityException("Invalid key size");
        }
        C5101b c5101b = c5102c.f57021c;
        C5101b c5101b2 = C5101b.f57018e;
        if (c5101b != c5101b2 && num == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with format with ID requirement");
        }
        if (c5101b == c5101b2 && num != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with format without ID requirement");
        }
        return new C5100a(c5102c, num);
    }

    @Override // od.AbstractC4497b
    public final AbstractC4497b b() {
        return this.f57013b;
    }

    public final Cd.a d() {
        C5102c c5102c = this.f57013b;
        C5101b c5101b = c5102c.f57021c;
        if (c5101b == C5101b.f57018e) {
            return Cd.a.a(new byte[0]);
        }
        C5101b c5101b2 = C5101b.f57017d;
        Integer num = this.f57014c;
        if (c5101b == c5101b2 || c5101b == C5101b.f57016c) {
            return Cd.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (c5101b == C5101b.f57015b) {
            return Cd.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown AesCmacParameters.Variant: " + c5102c.f57021c);
    }
}

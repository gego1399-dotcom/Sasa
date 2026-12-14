package m3;

import C2.AbstractC0209b;
import C2.P;
import java.math.RoundingMode;

/* loaded from: classes3.dex */
public final class d implements InterfaceC4208a {

    /* renamed from: a, reason: collision with root package name */
    public final int f51615a;

    /* renamed from: b, reason: collision with root package name */
    public final int f51616b;

    /* renamed from: c, reason: collision with root package name */
    public final int f51617c;

    /* renamed from: d, reason: collision with root package name */
    public final int f51618d;

    /* renamed from: e, reason: collision with root package name */
    public final int f51619e;

    /* renamed from: f, reason: collision with root package name */
    public final int f51620f;

    public d(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f51615a = i10;
        this.f51616b = i11;
        this.f51617c = i12;
        this.f51618d = i13;
        this.f51619e = i14;
        this.f51620f = i15;
    }

    public final long a() {
        long j10 = this.f51618d;
        long j11 = this.f51616b * 1000000;
        long j12 = this.f51617c;
        String str = P.f2293a;
        return P.Z(j10, j11, j12, RoundingMode.DOWN);
    }

    public final int b() {
        int i10 = this.f51615a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        AbstractC0209b.g("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(i10));
        return -1;
    }

    @Override // m3.InterfaceC4208a
    public final int getType() {
        return 1752331379;
    }
}

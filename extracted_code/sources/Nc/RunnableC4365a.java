package nc;

import com.google.android.gms.common.internal.Preconditions;
import y.C5263f;

/* renamed from: nc.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC4365a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f52564b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f52565c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f52566d;

    public /* synthetic */ RunnableC4365a(r rVar, String str, long j10, int i10) {
        this.f52563a = i10;
        this.f52564b = str;
        this.f52565c = j10;
        this.f52566d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52563a) {
            case 0:
                r rVar = this.f52566d;
                rVar.B();
                String str = this.f52564b;
                Preconditions.checkNotEmpty(str);
                C5263f c5263f = rVar.f52797d;
                boolean isEmpty = c5263f.isEmpty();
                long j10 = this.f52565c;
                if (isEmpty) {
                    rVar.f52798e = j10;
                }
                Integer num = (Integer) c5263f.get(str);
                if (num == null) {
                    if (c5263f.f57902c < 100) {
                        c5263f.put(str, 1);
                        rVar.f52796c.put(str, Long.valueOf(j10));
                        break;
                    } else {
                        S s6 = ((C4390i0) rVar.f50144b).f52673g;
                        C4390i0.m(s6);
                        s6.f52431j.b("Too many ads visible");
                        break;
                    }
                } else {
                    c5263f.put(str, Integer.valueOf(num.intValue() + 1));
                    break;
                }
            default:
                r rVar2 = this.f52566d;
                C4390i0 c4390i0 = (C4390i0) rVar2.f50144b;
                rVar2.B();
                String str2 = this.f52564b;
                Preconditions.checkNotEmpty(str2);
                C5263f c5263f2 = rVar2.f52797d;
                Integer num2 = (Integer) c5263f2.get(str2);
                if (num2 == null) {
                    S s10 = c4390i0.f52673g;
                    C4390i0.m(s10);
                    s10.f52428g.c(str2, "Call to endAdUnitExposure for unknown ad unit id");
                    break;
                } else {
                    Y0 y02 = c4390i0.m;
                    S s11 = c4390i0.f52673g;
                    C4390i0.l(y02);
                    V0 F5 = y02.F(false);
                    int intValue = num2.intValue() - 1;
                    if (intValue != 0) {
                        c5263f2.put(str2, Integer.valueOf(intValue));
                        break;
                    } else {
                        c5263f2.remove(str2);
                        C5263f c5263f3 = rVar2.f52796c;
                        Long l10 = (Long) c5263f3.get(str2);
                        long j11 = this.f52565c;
                        if (l10 == null) {
                            C4390i0.m(s11);
                            s11.f52428g.b("First ad unit exposure time was never set");
                        } else {
                            long longValue = j11 - l10.longValue();
                            c5263f3.remove(str2);
                            rVar2.G(str2, longValue, F5);
                        }
                        if (c5263f2.isEmpty()) {
                            long j12 = rVar2.f52798e;
                            if (j12 != 0) {
                                rVar2.F(j11 - j12, F5);
                                rVar2.f52798e = 0L;
                                break;
                            } else {
                                C4390i0.m(s11);
                                s11.f52428g.b("First ad exposure time was never set");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}

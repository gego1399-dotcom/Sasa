package M5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class y implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f10202b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f10203c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f10204d;

    public /* synthetic */ y(int i10, long j10, long j11, long j12) {
        this.f10201a = i10;
        this.f10202b = j10;
        this.f10203c = j11;
        this.f10204d = j12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f10201a;
        long j10 = this.f10203c;
        long j11 = this.f10204d;
        long j12 = this.f10202b;
        switch (i10) {
            case 0:
                return com.braze.managers.s.a(j12, j10, j11);
            default:
                return com.braze.triggers.managers.c.a(j12, j10, j11);
        }
    }
}

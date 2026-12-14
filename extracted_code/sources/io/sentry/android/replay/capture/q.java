package io.sentry.android.replay.capture;

import io.sentry.Hint;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class q extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48813c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f48814d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(r rVar, int i10) {
        super(1);
        this.f48813c = i10;
        this.f48814d = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48813c) {
            case 0:
                o segment = (o) obj;
                Intrinsics.d(segment, "segment");
                if (segment instanceof m) {
                    m mVar = (m) segment;
                    r rVar = this.f48814d;
                    mVar.a(rVar.f48816x, new Hint());
                    rVar.c(rVar.e() + 1);
                    rVar.i(mVar.f48805a.getTimestamp());
                    rVar.f();
                }
                break;
            case 1:
                o segment2 = (o) obj;
                Intrinsics.d(segment2, "segment");
                if (segment2 instanceof m) {
                    m mVar2 = (m) segment2;
                    r rVar2 = this.f48814d;
                    mVar2.a(rVar2.f48816x, new Hint());
                    rVar2.c(rVar2.e() + 1);
                    rVar2.i(mVar2.f48805a.getTimestamp());
                }
                break;
            default:
                o segment3 = (o) obj;
                Intrinsics.d(segment3, "segment");
                if (segment3 instanceof m) {
                    r rVar3 = this.f48814d;
                    ((m) segment3).a(rVar3.f48816x, new Hint());
                    rVar3.c(rVar3.e() + 1);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

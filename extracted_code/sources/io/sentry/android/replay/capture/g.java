package io.sentry.android.replay.capture;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class g extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48795c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f48796d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(h hVar, int i10) {
        super(1);
        this.f48795c = i10;
        this.f48796d = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48795c) {
            case 0:
                o segment = (o) obj;
                Intrinsics.d(segment, "segment");
                if (segment instanceof m) {
                    h hVar = this.f48796d;
                    hVar.f48800z.add(segment);
                    hVar.c(hVar.e() + 1);
                }
                break;
            default:
                o segment2 = (o) obj;
                Intrinsics.d(segment2, "segment");
                if (segment2 instanceof m) {
                    h hVar2 = this.f48796d;
                    hVar2.f48800z.add(segment2);
                    hVar2.c(hVar2.e() + 1);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

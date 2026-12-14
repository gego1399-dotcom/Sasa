package io.sentry.android.replay.capture;

import io.sentry.rrweb.RRWebEvent;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class j extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Date f48803c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f48804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Date date, ArrayList arrayList) {
        super(1);
        this.f48803c = date;
        this.f48804d = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RRWebEvent event = (RRWebEvent) obj;
        Intrinsics.d(event, "event");
        if (event.getTimestamp() >= this.f48803c.getTime()) {
            this.f48804d.add(event);
        }
        return Unit.INSTANCE;
    }
}

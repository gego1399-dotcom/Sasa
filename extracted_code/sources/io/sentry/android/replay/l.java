package io.sentry.android.replay;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class l extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f48848c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReplayCache f48849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f48850e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(long j10, ReplayCache replayCache, Ref.ObjectRef objectRef) {
        super(1);
        this.f48848c = j10;
        this.f48849d = replayCache;
        this.f48850e = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        m it = (m) obj;
        Intrinsics.d(it, "it");
        if (it.f48852b < this.f48848c) {
            this.f48849d.b(it.f48851a);
            return Boolean.TRUE;
        }
        Ref.ObjectRef objectRef = this.f48850e;
        if (objectRef.f50892a == null) {
            objectRef.f50892a = it.f48853c;
        }
        return Boolean.FALSE;
    }
}

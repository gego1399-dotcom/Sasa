package io.sentry.android.replay.capture;

import Rj.x;
import io.sentry.protocol.SentryId;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b implements Nj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48758a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f48759b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f48760c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f48761d;

    public b(d dVar, d dVar2, int i10) {
        this.f48758a = i10;
        switch (i10) {
            case 2:
                this.f48760c = dVar;
                this.f48761d = dVar2;
                this.f48759b = new AtomicReference(null);
                break;
            case 3:
                this.f48760c = dVar;
                this.f48761d = dVar2;
                this.f48759b = new AtomicReference(null);
                break;
            default:
                this.f48760c = dVar;
                this.f48761d = dVar2;
                this.f48759b = new AtomicReference(null);
                break;
        }
    }

    @Override // Nj.a
    public final Object getValue(Object obj, x property) {
        switch (this.f48758a) {
            case 0:
                Intrinsics.d(property, "property");
                break;
            case 1:
                Intrinsics.d(property, "property");
                break;
            case 2:
                Intrinsics.d(property, "property");
                break;
            default:
                Intrinsics.d(property, "property");
                break;
        }
        return this.f48759b.get();
    }

    public b(SentryId sentryId, d dVar, d dVar2) {
        this.f48758a = 0;
        this.f48760c = dVar;
        this.f48761d = dVar2;
        this.f48759b = new AtomicReference(sentryId);
    }
}

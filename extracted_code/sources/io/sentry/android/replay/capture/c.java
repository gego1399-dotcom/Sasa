package io.sentry.android.replay.capture;

import Rj.x;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements Nj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48762a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f48763b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f48764c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f48765d;

    public c(d dVar, d dVar2, int i10) {
        this.f48762a = i10;
        switch (i10) {
            case 1:
                Boolean bool = Boolean.FALSE;
                this.f48764c = dVar;
                this.f48765d = dVar2;
                this.f48763b = new AtomicReference(bool);
                break;
            case 2:
                this.f48764c = dVar;
                this.f48765d = dVar2;
                this.f48763b = new AtomicReference(null);
                break;
            default:
                this.f48764c = dVar;
                this.f48765d = dVar2;
                this.f48763b = new AtomicReference(-1);
                break;
        }
    }

    @Override // Nj.a
    public final Object getValue(Object obj, x property) {
        switch (this.f48762a) {
            case 0:
                Intrinsics.d(property, "property");
                break;
            case 1:
                Intrinsics.d(property, "property");
                break;
            default:
                Intrinsics.d(property, "property");
                break;
        }
        return this.f48763b.get();
    }
}

package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class R8 extends T8 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T8 f29950c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T8 f29951d;

    public R8(T8 t82, T8 t83) {
        this.f29950c = t82;
        this.f29951d = t83;
    }

    @Override // com.google.android.gms.internal.measurement.T8
    public final void a() {
        T8 t82 = this.f29951d;
        try {
            this.f29950c.a();
        } finally {
            t82.a();
        }
    }
}

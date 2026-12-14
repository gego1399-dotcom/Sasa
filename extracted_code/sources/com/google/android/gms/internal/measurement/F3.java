package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class F3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f29657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f29658f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f29659g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f29660h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Bundle f29661i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f29662j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f29663k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ M3 f29664l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F3(M3 m32, Long l10, Long l11, String str, String str2, Bundle bundle, boolean z5, boolean z6) {
        super(m32, true);
        this.f29657e = l10;
        this.f29658f = l11;
        this.f29659g = str;
        this.f29660h = str2;
        this.f29661i = bundle;
        this.f29662j = z5;
        this.f29663k = z6;
        this.f29664l = m32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        Long l10 = this.f29657e;
        ((InterfaceC2148d3) Preconditions.checkNotNull(this.f29664l.f29830h)).logEventWithElapsedTime(this.f29659g, this.f29660h, this.f29661i, this.f29662j, this.f29663k, l10 == null ? this.f29682a : l10.longValue(), this.f29658f == null ? this.f29683b : 0L);
    }
}

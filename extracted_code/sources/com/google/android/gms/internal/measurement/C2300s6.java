package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.s6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2300s6 extends AbstractC2320u6 {

    /* renamed from: e, reason: collision with root package name */
    public volatile long f30418e;

    /* renamed from: f, reason: collision with root package name */
    public final long f30419f;

    public C2300s6(String str, H6 h6, long j10) {
        super(str, h6);
        this.f30419f = j10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object a() {
        return Long.valueOf(this.f30419f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object b(String str) {
        return Long.valueOf(Long.parseLong(str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object c(Object obj) {
        return (Long) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object d() {
        return Long.valueOf(this.f30418e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ void e(Object obj) {
        this.f30418e = ((Long) obj).longValue();
    }
}

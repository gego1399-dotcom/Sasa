package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.p3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2268p3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30350e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f30351f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f30352g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f30353h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ M3 f30354i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f30355j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2268p3(M3 m32, String str, String str2, Object obj, boolean z5) {
        super(m32, true);
        this.f30351f = str;
        this.f30352g = str2;
        this.f30355j = obj;
        this.f30353h = z5;
        Objects.requireNonNull(m32);
        this.f30354i = m32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f30350e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30354i.f29830h)).setUserProperty(this.f30351f, this.f30352g, ObjectWrapper.wrap(this.f30355j), this.f30353h, this.f29682a);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30354i.f29830h)).getUserProperties(this.f30351f, this.f30352g, this.f30353h, (BinderC2118a3) this.f30355j);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public void b() {
        switch (this.f30350e) {
            case 1:
                ((BinderC2118a3) this.f30355j).p0(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2268p3(M3 m32, String str, String str2, boolean z5, BinderC2118a3 binderC2118a3) {
        super(m32, true);
        this.f30351f = str;
        this.f30352g = str2;
        this.f30353h = z5;
        this.f30355j = binderC2118a3;
        Objects.requireNonNull(m32);
        this.f30354i = m32;
    }
}

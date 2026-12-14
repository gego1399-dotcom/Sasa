package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.r3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2287r3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30398e = 2;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f30399f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f30400g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ M3 f30401h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f30402i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2287r3(M3 m32, zzdd zzddVar, String str, String str2) {
        super(m32, true);
        this.f30402i = zzddVar;
        this.f30399f = str;
        this.f30400g = str2;
        Objects.requireNonNull(m32);
        this.f30401h = m32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f30398e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30401h.f29830h)).clearConditionalUserProperty(this.f30399f, this.f30400g, (Bundle) this.f30402i);
                break;
            case 1:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30401h.f29830h)).getConditionalUserProperties(this.f30399f, this.f30400g, (BinderC2118a3) this.f30402i);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30401h.f29830h)).setCurrentScreenByScionActivityInfo((zzdd) this.f30402i, this.f30399f, this.f30400g, this.f29682a);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public void b() {
        switch (this.f30398e) {
            case 1:
                ((BinderC2118a3) this.f30402i).p0(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2287r3(M3 m32, String str, String str2, Bundle bundle) {
        super(m32, true);
        this.f30399f = str;
        this.f30400g = str2;
        this.f30402i = bundle;
        Objects.requireNonNull(m32);
        this.f30401h = m32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2287r3(M3 m32, String str, String str2, BinderC2118a3 binderC2118a3) {
        super(m32, true);
        this.f30399f = str;
        this.f30400g = str2;
        this.f30402i = binderC2118a3;
        Objects.requireNonNull(m32);
        this.f30401h = m32;
    }
}

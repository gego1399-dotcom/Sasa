package com.deliveryhero.adtechsdk.presentation;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26658a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f26659b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f26660c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f26661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f26662e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26663f;

    public /* synthetic */ a(k9.b bVar, Function2 function2, boolean z5, int i10, int i11) {
        this.f26663f = bVar;
        this.f26659b = function2;
        this.f26660c = z5;
        this.f26661d = i10;
        this.f26662e = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit AdObstructionView$lambda$9;
        switch (this.f26658a) {
            case 0:
                int intValue = ((Integer) obj2).intValue();
                AdObstructionView$lambda$9 = AdObstructionViewKt.AdObstructionView$lambda$9((InterfaceC4837r) this.f26663f, this.f26660c, this.f26659b, this.f26661d, this.f26662e, (InterfaceC3500o) obj, intValue);
                return AdObstructionView$lambda$9;
            default:
                ((Integer) obj2).getClass();
                ((k9.b) this.f26663f).a(C3474b.t(this.f26661d | 1), this.f26662e, (InterfaceC3500o) obj, this.f26659b, this.f26660c);
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ a(InterfaceC4837r interfaceC4837r, boolean z5, Function2 function2, int i10, int i11) {
        this.f26663f = interfaceC4837r;
        this.f26660c = z5;
        this.f26659b = function2;
        this.f26661d = i10;
        this.f26662e = i11;
    }
}

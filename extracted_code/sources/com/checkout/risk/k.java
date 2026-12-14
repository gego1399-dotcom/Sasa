package com.checkout.risk;

import com.fingerprintjs.android.fpjs_pro.Error;
import com.fingerprintjs.android.fpjs_pro.FingerprintJSProResponse;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class k extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26612c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Aj.m f26613d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Aj.m mVar, int i10) {
        super(1);
        this.f26612c = i10;
        this.f26613d = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = this.f26612c;
        Aj.m mVar = this.f26613d;
        switch (i10) {
            case 0:
                FingerprintJSProResponse it = (FingerprintJSProResponse) obj;
                Intrinsics.d(it, "it");
                Result.Companion companion = Result.INSTANCE;
                mVar.resumeWith(Result.m66constructorimpl(new i(it.f26878a)));
                break;
            default:
                Error it2 = (Error) obj;
                Intrinsics.d(it2, "it");
                String str = it2.f26870b;
                if (str == null) {
                    str = "Unknown error";
                }
                mVar.resumeWith(Result.m66constructorimpl(new h(str)));
                break;
        }
        return Unit.INSTANCE;
    }
}

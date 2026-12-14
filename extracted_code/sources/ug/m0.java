package ug;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class m0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55714a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f55715b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55716c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f55717d;

    public /* synthetic */ m0(String str, int i10, int i11, int i12) {
        this.f55714a = i12;
        this.f55715b = str;
        this.f55716c = i10;
        this.f55717d = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = this.f55714a;
        boolean z5 = false;
        int i11 = this.f55717d;
        int i12 = this.f55716c;
        String str = this.f55715b;
        switch (i10) {
            case 0:
                I it = (I) obj;
                int i13 = v0.f55782F;
                Intrinsics.d(it, "it");
                ai.i iVar = it.f55546b;
                if (Intrinsics.areEqual(it.f55545a, str)) {
                    if (i12 == 0) {
                        Result.Companion companion = Result.INSTANCE;
                        iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Long.valueOf(i11))));
                    } else {
                        Result.Companion companion2 = Result.INSTANCE;
                        iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55573d, "Failed to read RSSI", null)))));
                    }
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            default:
                C4948u it2 = (C4948u) obj;
                int i14 = v0.f55782F;
                Intrinsics.d(it2, "it");
                ai.i iVar2 = it2.f55772b;
                if (Intrinsics.areEqual(it2.f55771a, str)) {
                    if (i12 == 0) {
                        Result.Companion companion3 = Result.INSTANCE;
                        iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Long.valueOf(i11))));
                    } else {
                        Result.Companion companion4 = Result.INSTANCE;
                        iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55573d, "Failed to change MTU", null)))));
                    }
                    z5 = true;
                }
                return Boolean.valueOf(z5);
        }
    }
}

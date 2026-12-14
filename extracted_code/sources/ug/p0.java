package ug;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final /* synthetic */ class p0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55740a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f55741b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f55742c;

    public /* synthetic */ p0(int i10, Ref.ObjectRef objectRef, int i11) {
        this.f55740a = i11;
        this.f55741b = i10;
        this.f55742c = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f55740a;
        Ref.ObjectRef objectRef = this.f55742c;
        int i11 = this.f55741b;
        switch (i10) {
            case 0:
                int i12 = v0.f55782F;
                if (i11 == 0) {
                    ai.i iVar = ((B0) objectRef.f50892a).f55512e;
                    Result.Companion companion = Result.INSTANCE;
                    iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                } else {
                    ai.i iVar2 = ((B0) objectRef.f50892a).f55512e;
                    Result.Companion companion2 = Result.INSTANCE;
                    iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(S.c(i11), "Failed to write descriptor", String.valueOf(i11))))));
                }
                break;
            default:
                int i13 = v0.f55782F;
                try {
                    if (i11 == 0) {
                        ai.i iVar3 = ((C0) objectRef.f50892a).f55523d;
                        Result.Companion companion3 = Result.INSTANCE;
                        iVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                    } else {
                        ai.i iVar4 = ((C0) objectRef.f50892a).f55523d;
                        Result.Companion companion4 = Result.INSTANCE;
                        iVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(S.c(i11), "Failed to write", String.valueOf(i11))))));
                    }
                } catch (Exception e10) {
                    EnumC4941m enumC4941m = T.f55596a;
                    T.c("Write completion delivery failed: " + e10);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

package ug;

import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.descriptors.SerialDescriptor;
import q1.AbstractC4630b;
import wl.C5128A;

/* loaded from: classes4.dex */
public final /* synthetic */ class q0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55745a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f55746b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f55747c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f55748d;

    public /* synthetic */ q0(int i10, Serializable serializable, Object obj, int i11) {
        this.f55745a = i11;
        this.f55746b = i10;
        this.f55747c = serializable;
        this.f55748d = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f55745a;
        Object obj = this.f55748d;
        Serializable serializable = this.f55747c;
        int i11 = this.f55746b;
        switch (i10) {
            case 0:
                Ref.ObjectRef objectRef = (Ref.ObjectRef) serializable;
                byte[] bArr = (byte[]) obj;
                int i12 = v0.f55782F;
                if (i11 == 0) {
                    ((G) objectRef.f50892a).f55540e.invoke(Result.m65boximpl(Result.m66constructorimpl(bArr)));
                } else {
                    ai.i iVar = ((G) objectRef.f50892a).f55540e;
                    Result.Companion companion = Result.INSTANCE;
                    iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(S.c(i11), "Failed to read descriptor", String.valueOf(i11))))));
                }
                return Unit.INSTANCE;
            default:
                String str = (String) serializable;
                C5128A c5128a = (C5128A) obj;
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i11];
                for (int i13 = 0; i13 < i11; i13++) {
                    serialDescriptorArr[i13] = AbstractC4630b.g(str + '.' + c5128a.f57221e[i13], ul.l.f56475k, new SerialDescriptor[0]);
                }
                return serialDescriptorArr;
        }
    }
}

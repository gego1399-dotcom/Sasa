package Rg;

import M0.A;
import android.os.Debug;
import com.google.android.recaptcha.internal.C2584x4;
import dl.G;
import gl.InterfaceC3447i;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class f extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f14450j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i10, Continuation continuation, int i11) {
        super(i10, continuation);
        this.f14450j = i11;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f14450j) {
            case 0:
                return new f(2, continuation, 0);
            case 1:
                return new f(2, continuation, 1);
            case 2:
                return new f(2, continuation, 2);
            case 3:
                return new f(2, continuation, 3);
            case 4:
                return new f(2, continuation, 4);
            case 5:
                return new f(2, continuation, 5);
            default:
                return new f(2, continuation, 6);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f14450j) {
            case 0:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((f) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((f) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((f) create((A) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((f) create((InterfaceC3447i) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((f) create((Ci.c) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f14450j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                Debug.getMemoryInfo(memoryInfo);
                break;
            case 1:
                ResultKt.a(obj);
                break;
            case 2:
                ResultKt.a(obj);
                break;
            case 3:
                ResultKt.a(obj);
                break;
            case 4:
                ResultKt.a(obj);
                break;
            case 5:
                ResultKt.a(obj);
                break;
            default:
                ResultKt.a(obj);
                break;
        }
        return Unit.INSTANCE;
    }
}

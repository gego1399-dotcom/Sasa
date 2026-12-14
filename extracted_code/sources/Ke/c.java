package Ke;

import android.util.Log;
import b2.O;
import b2.k0;
import dl.G;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class c extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9139j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f9140k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i10, Continuation continuation, int i11) {
        super(i10, continuation);
        this.f9139j = i11;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f9139j) {
            case 0:
                c cVar = new c(2, continuation, 0);
                cVar.f9140k = obj;
                return cVar;
            case 1:
                c cVar2 = new c(2, continuation, 1);
                cVar2.f9140k = obj;
                return cVar2;
            default:
                c cVar3 = new c(2, continuation, 2);
                cVar3.f9140k = obj;
                return cVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9139j) {
            case 0:
                return ((c) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((c) create((k0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((c) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        switch (this.f9139j) {
            case 0:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.f9140k));
                return Unit.INSTANCE;
            case 1:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                return Boolean.valueOf(!(((k0) this.f9140k) instanceof O));
            default:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                int availableProcessors = Runtime.getRuntime().availableProcessors();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    File[] listFiles = new File("/sys/devices/system/cpu/").listFiles(new dh.e());
                    m66constructorimpl = Result.m66constructorimpl(new Integer(Math.max(availableProcessors, listFiles != null ? listFiles.length : 1)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
                }
                return Result.m72isFailureimpl(m66constructorimpl) ? new Integer(availableProcessors) : m66constructorimpl;
        }
    }
}

package V7;

import android.content.Context;
import android.content.SharedPreferences;
import b2.C1461y;
import com.checkout.components.card.CardComponent;
import d2.AbstractC2845a;
import d2.C2847c;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class N extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16820j;

    /* renamed from: k, reason: collision with root package name */
    public int f16821k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f16822l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N(Object obj, Continuation continuation, int i10) {
        super(1, continuation);
        this.f16820j = i10;
        this.f16822l = obj;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f16820j) {
            case 0:
                return new N((Lazy) this.f16822l, continuation, 0);
            case 1:
                return new N((C2847c) this.f16822l, continuation, 1);
            default:
                return new N((C1461y) this.f16822l, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f16820j) {
        }
        return ((N) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Context context;
        String str;
        switch (this.f16820j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16821k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                CardComponent cardComponent = (CardComponent) ((Lazy) this.f16822l).getValue();
                this.f16821k = 1;
                Object isValid = cardComponent.isValid(this);
                return isValid == coroutine_suspended ? coroutine_suspended : isValid;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f16821k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    C2847c c2847c = (C2847c) this.f16822l;
                    this.f16821k = 1;
                    SharedPreferences.Editor edit = ((SharedPreferences) c2847c.f41735e.getValue()).edit();
                    LinkedHashSet linkedHashSet = c2847c.f41736f;
                    if (linkedHashSet == null) {
                        edit.clear();
                    } else {
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            edit.remove((String) it.next());
                        }
                    }
                    if (!edit.commit()) {
                        throw new IOException("Unable to delete migrated keys from SharedPreferences.");
                    }
                    if (((SharedPreferences) c2847c.f41735e.getValue()).getAll().isEmpty() && (context = c2847c.f41733c) != null && (str = c2847c.f41734d) != null) {
                        AbstractC2845a.a(context, str);
                    }
                    if (linkedHashSet != null) {
                        linkedHashSet.clear();
                    }
                    if (Unit.INSTANCE == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f16821k;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                C1461y c1461y = (C1461y) this.f16822l;
                this.f16821k = 1;
                Object invoke = c1461y.invoke(this);
                return invoke == coroutine_suspended3 ? coroutine_suspended3 : invoke;
        }
    }
}

package U;

import T0.RunnableC0934w;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f15903b;

    public /* synthetic */ a(g gVar, int i10) {
        this.f15902a = i10;
        this.f15903b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f15902a) {
            case 0:
                Function0 function0 = (Function0) obj;
                View view = this.f15903b.f15918a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0934w(1, function0));
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ActionMode actionMode = this.f15903b.f15925h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return Unit.INSTANCE;
            case 2:
                ActionMode actionMode2 = this.f15903b.f15925h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return Unit.INSTANCE;
            default:
                g gVar = this.f15903b;
                gVar.f15922e.e();
                return new H9.k(6, gVar);
        }
    }
}

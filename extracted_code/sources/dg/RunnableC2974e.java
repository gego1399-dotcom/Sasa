package dg;

import com.incognia.internal.EP;
import com.incognia.internal.thS;
import kotlin.jvm.functions.Function1;

/* renamed from: dg.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2974e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42560a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f42561b;

    public /* synthetic */ RunnableC2974e(int i10, Function1 function1) {
        this.f42560a = i10;
        this.f42561b = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42560a) {
            case 0:
                EP.b(this.f42561b);
                break;
            default:
                thS.W(this.f42561b);
                break;
        }
    }
}

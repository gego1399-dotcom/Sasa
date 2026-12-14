package M0;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class C extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9936c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D f9937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(D d7, int i10) {
        super(1);
        this.f9936c = i10;
        this.f9937d = d7;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9936c) {
            case 0:
                MotionEvent motionEvent = (MotionEvent) obj;
                E e10 = this.f9937d.f9938a;
                if (e10 != null) {
                    e10.invoke(motionEvent);
                    return Unit.INSTANCE;
                }
                Intrinsics.k("onTouchEvent");
                throw null;
            default:
                MotionEvent motionEvent2 = (MotionEvent) obj;
                E e11 = this.f9937d.f9938a;
                if (e11 != null) {
                    e11.invoke(motionEvent2);
                    return Unit.INSTANCE;
                }
                Intrinsics.k("onTouchEvent");
                throw null;
        }
    }
}

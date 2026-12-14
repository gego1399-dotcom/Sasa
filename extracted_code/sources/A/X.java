package A;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import vc.ViewOnClickListenerC5050a;

/* loaded from: classes3.dex */
public final class X extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f84c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f85d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f86e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(boolean z5, Function0 function0, int i10) {
        super(1);
        this.f84c = i10;
        this.f85d = z5;
        this.f86e = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f84c) {
            case 0:
                ((A0.N) obj).c(!this.f85d && ((Boolean) this.f86e.invoke()).booleanValue());
                break;
            default:
                ViewOnClickListenerC5050a button = (ViewOnClickListenerC5050a) obj;
                Intrinsics.d(button, "button");
                boolean z5 = this.f85d;
                button.setAlpha(z5 ? 1.0f : 0.5f);
                button.setEnabled(z5);
                if (z5) {
                    button.setOnClickListener(new Dc.h(4, this.f86e));
                } else {
                    button.setOnClickListener(null);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

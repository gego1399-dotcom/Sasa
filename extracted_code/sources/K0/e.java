package K0;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class e extends AbstractC4836q implements d {

    /* renamed from: o, reason: collision with root package name */
    public Function1 f8788o;

    /* renamed from: p, reason: collision with root package name */
    public Function1 f8789p;

    @Override // K0.d
    public final boolean L(KeyEvent keyEvent) {
        Function1 function1 = this.f8789p;
        if (function1 != null) {
            return ((Boolean) function1.invoke(new b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // K0.d
    public final boolean V(KeyEvent keyEvent) {
        Function1 function1 = this.f8788o;
        if (function1 != null) {
            return ((Boolean) function1.invoke(new b(keyEvent))).booleanValue();
        }
        return false;
    }
}

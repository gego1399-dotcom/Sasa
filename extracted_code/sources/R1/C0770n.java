package R1;

import androidx.lifecycle.C1340n;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import com.deliveryhero.adtechsdk.presentation.DisplayAdViewKt;
import f.C3231g;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import r2.AbstractC4688b;
import r2.C4690d;

/* renamed from: R1.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0770n implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13184a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13185b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13186c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13187d;

    public /* synthetic */ C0770n(Object obj, Object obj2, Object obj3, int i10) {
        this.f13184a = i10;
        this.f13185b = obj;
        this.f13186c = obj2;
        this.f13187d = obj3;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        switch (this.f13184a) {
            case 0:
                C0773q c0773q = (C0773q) this.f13185b;
                Runnable runnable = c0773q.f13199a;
                CopyOnWriteArrayList copyOnWriteArrayList = c0773q.f13200b;
                EnumC1343q state = (EnumC1343q) this.f13186c;
                r rVar = (r) this.f13187d;
                EnumC1342p.Companion.getClass();
                Intrinsics.d(state, "state");
                int ordinal = state.ordinal();
                if (enumC1342p != (ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : EnumC1342p.ON_RESUME : EnumC1342p.ON_START : EnumC1342p.ON_CREATE)) {
                    if (enumC1342p != EnumC1342p.ON_DESTROY) {
                        if (enumC1342p == C1340n.a(state)) {
                            copyOnWriteArrayList.remove(rVar);
                            runnable.run();
                            break;
                        }
                    } else {
                        c0773q.d(rVar);
                        break;
                    }
                } else {
                    copyOnWriteArrayList.add(rVar);
                    runnable.run();
                    break;
                }
                break;
            case 1:
                DisplayAdViewKt.ComposeLifecycle$lambda$16$lambda$15$lambda$13((Function0) this.f13185b, (Function0) this.f13186c, (Function0) this.f13187d, interfaceC1349x, enumC1342p);
                break;
            default:
                C4690d c4690d = (C4690d) this.f13185b;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) this.f13186c;
                Function1 function1 = (Function1) this.f13187d;
                int i10 = AbstractC4688b.f54515a[enumC1342p.ordinal()];
                if (i10 == 1) {
                    objectRef.f50892a = function1.invoke(c4690d);
                    break;
                } else if (i10 == 2) {
                    C3231g c3231g = (C3231g) objectRef.f50892a;
                    if (c3231g != null) {
                        c3231g.a();
                    }
                    objectRef.f50892a = null;
                    break;
                }
                break;
        }
    }
}

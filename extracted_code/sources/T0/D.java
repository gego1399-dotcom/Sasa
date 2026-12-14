package T0;

import M0.C0585d;
import android.view.accessibility.AccessibilityEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class D extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15189c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f15190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(E e10, int i10) {
        super(1);
        this.f15189c = i10;
        this.f15190d = e10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f15189c) {
            case 0:
                E e10 = this.f15190d;
                return Boolean.valueOf(e10.f15226d.getParent().requestSendAccessibilityEvent(e10.f15226d, (AccessibilityEvent) obj));
            default:
                Q0 q02 = (Q0) obj;
                if (q02.f15306b.contains(q02)) {
                    E e11 = this.f15190d;
                    e11.f15226d.getSnapshotObserver().a(q02, e11.f15225P, new C0585d(7, q02, e11));
                }
                return Unit.INSTANCE;
        }
    }
}

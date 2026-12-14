package T0;

import android.view.View;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import dl.C3056n;
import dl.InterfaceC3054m;
import h0.C3505q0;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class l1 implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ il.d f15400a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f15401b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3505q0 f15402c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f15403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f15404e;

    public l1(il.d dVar, Z z5, C3505q0 c3505q0, Ref.ObjectRef objectRef, View view) {
        this.f15400a = dVar;
        this.f15401b = z5;
        this.f15402c = c3505q0;
        this.f15403d = objectRef;
        this.f15404e = view;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        boolean z5;
        InterfaceC3054m interfaceC3054m = null;
        switch (i1.f15385a[enumC1342p.ordinal()]) {
            case 1:
                dl.J.x(this.f15400a, null, dl.H.f42935d, new k1(this.f15403d, this.f15402c, interfaceC1349x, this, this.f15404e, null), 1);
                return;
            case 2:
                Z z6 = this.f15401b;
                if (z6 != null) {
                    A6.c cVar = (A6.c) z6.f15344c;
                    synchronized (cVar.f655b) {
                        try {
                            synchronized (cVar.f655b) {
                                z5 = cVar.f654a;
                            }
                            if (!z5) {
                                ArrayList arrayList = (ArrayList) cVar.f656c;
                                cVar.f656c = (ArrayList) cVar.f657d;
                                cVar.f657d = arrayList;
                                cVar.f654a = true;
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    Continuation continuation = (Continuation) arrayList.get(i10);
                                    Result.Companion companion = Result.INSTANCE;
                                    continuation.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                                }
                                arrayList.clear();
                                Unit unit = Unit.INSTANCE;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                C3505q0 c3505q0 = this.f15402c;
                synchronized (c3505q0.f45882b) {
                    if (c3505q0.f45897s) {
                        c3505q0.f45897s = false;
                        interfaceC3054m = c3505q0.w();
                    }
                }
                if (interfaceC3054m != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    ((C3056n) interfaceC3054m).resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                    return;
                }
                return;
            case 3:
                C3505q0 c3505q02 = this.f15402c;
                synchronized (c3505q02.f45882b) {
                    c3505q02.f45897s = true;
                    Unit unit2 = Unit.INSTANCE;
                }
                return;
            case 4:
                this.f15402c.v();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y0 implements Transition.TransitionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f21645a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f21646b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21647c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f21648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A0 f21649e;

    public y0(A0 a02, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f21649e = a02;
        this.f21645a = obj;
        this.f21646b = arrayList;
        this.f21647c = obj2;
        this.f21648d = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        A0 a02 = this.f21649e;
        Object obj = this.f21645a;
        if (obj != null) {
            a02.A(obj, this.f21646b, null);
        }
        Object obj2 = this.f21647c;
        if (obj2 != null) {
            a02.A(obj2, this.f21648d, null);
        }
    }
}

package androidx.fragment.app;

import android.view.ViewGroup;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* renamed from: androidx.fragment.app.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1314m extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1315n f21559c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f21560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21561e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f21562f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1314m(C1315n c1315n, ViewGroup viewGroup, Object obj, Ref.ObjectRef objectRef) {
        super(0);
        this.f21559c = c1315n;
        this.f21560d = viewGroup;
        this.f21561e = obj;
        this.f21562f = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C1315n c1315n = this.f21559c;
        C0 c0 = c1315n.f21566f;
        ViewGroup viewGroup = this.f21560d;
        Object obj = this.f21561e;
        Object i10 = c0.i(viewGroup, obj);
        c1315n.f21575q = i10;
        if (i10 != null) {
            this.f21562f.f50892a = new C1313l(c1315n, obj, viewGroup);
            if (k0.L(2)) {
                Objects.toString(c1315n.f21564d);
                Objects.toString(c1315n.f21565e);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException(("Unable to start transition " + obj + " for container " + viewGroup + '.').toString());
    }
}

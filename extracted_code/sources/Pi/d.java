package Pi;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final ArrayList f12462e = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public final D2.a f12463a;

    /* renamed from: b, reason: collision with root package name */
    public final im.c f12464b;

    /* renamed from: c, reason: collision with root package name */
    public List f12465c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12466d;

    public d(D2.a phase, im.c cVar) {
        Intrinsics.d(phase, "phase");
        ArrayList arrayList = f12462e;
        Intrinsics.b(arrayList, "null cannot be cast to non-null type kotlin.collections.MutableList<@[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<io.ktor.util.pipeline.PipelineContext<TSubject of io.ktor.util.pipeline.PhaseContent, Call of io.ktor.util.pipeline.PhaseContent>, TSubject of io.ktor.util.pipeline.PhaseContent, kotlin.Unit>>");
        List interceptors = A.b(arrayList);
        Intrinsics.d(interceptors, "interceptors");
        this.f12463a = phase;
        this.f12464b = cVar;
        this.f12465c = interceptors;
        this.f12466d = true;
        if (!arrayList.isEmpty()) {
            throw new IllegalStateException("The shared empty array list has been modified");
        }
    }

    public final String toString() {
        return "Phase `" + this.f12463a.f3158b + "`, " + this.f12465c.size() + " handlers";
    }
}

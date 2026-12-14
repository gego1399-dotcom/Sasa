package b2;

import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: b2.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1436I {

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f22662d = new LinkedHashSet();

    /* renamed from: e, reason: collision with root package name */
    public static final Object f22663e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final d0 f22664a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f22665b;

    /* renamed from: c, reason: collision with root package name */
    public final Function0 f22666c;

    public C1436I(d0 d0Var, Function1 coordinatorProducer, Function0 function0) {
        Intrinsics.d(coordinatorProducer, "coordinatorProducer");
        this.f22664a = d0Var;
        this.f22665b = coordinatorProducer;
        this.f22666c = function0;
    }
}

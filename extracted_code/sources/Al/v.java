package al;

import java.io.File;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class v implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20099a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f20100b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f20101c;

    public v(File file) {
        kotlin.io.j jVar = kotlin.io.j.f50878a;
        this.f20100b = file;
        this.f20101c = jVar;
    }

    @Override // al.k
    public final Iterator iterator() {
        switch (this.f20099a) {
            case 0:
                return new g(this);
            default:
                return new kotlin.io.h(this);
        }
    }

    public v(k sequence, Function1 predicate) {
        Intrinsics.d(sequence, "sequence");
        Intrinsics.d(predicate, "predicate");
        this.f20100b = sequence;
        this.f20101c = predicate;
    }
}

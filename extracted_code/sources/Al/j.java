package al;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class j implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Function0 f20080a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f20081b;

    public j(Function0 function0, Function1 getNextValue) {
        Intrinsics.d(getNextValue, "getNextValue");
        this.f20080a = function0;
        this.f20081b = getNextValue;
    }

    @Override // al.k
    public final Iterator iterator() {
        return new i(this);
    }
}

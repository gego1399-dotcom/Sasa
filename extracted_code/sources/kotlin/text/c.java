package kotlin.text;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements al.k {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f50930a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50931b;

    /* renamed from: c, reason: collision with root package name */
    public final Function2 f50932c;

    public c(CharSequence input, int i10, Function2 function2) {
        Intrinsics.d(input, "input");
        this.f50930a = input;
        this.f50931b = i10;
        this.f50932c = function2;
    }

    @Override // al.k
    public final Iterator iterator() {
        return new b(this);
    }
}

package Oj;

import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b extends a {

    /* renamed from: c, reason: collision with root package name */
    public final Bd.a f11470c = new Bd.a(4);

    @Override // Oj.a
    public final Random g() {
        Object obj = this.f11470c.get();
        Intrinsics.c(obj, "get(...)");
        return (Random) obj;
    }
}

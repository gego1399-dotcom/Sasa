package Ja;

import P4.y;
import java.util.Set;
import kotlin.collections.ArraysKt;
import ya.o;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f8432a = ArraysKt.o0(new String[]{"fb_mobile_purchase", "StartTrial", "Subscribe"});

    public static final boolean a() {
        if (!o.f(o.a()) && !y.j0()) {
            if (Vb.c.f16991c == null) {
                Vb.c.f16991c = Boolean.valueOf(Vb.c.G(o.a()) != null);
            }
            Boolean bool = Vb.c.f16991c;
            if (bool == null ? false : bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}

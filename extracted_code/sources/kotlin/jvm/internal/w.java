package kotlin.jvm.internal;

import Uj.w0;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final x f50902a;

    static {
        x xVar = null;
        try {
            xVar = (x) w0.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (xVar == null) {
            xVar = new x();
        }
        f50902a = xVar;
    }

    public static Rj.y a(Class cls) {
        x xVar = f50902a;
        return xVar.m(xVar.b(cls), Collections.EMPTY_LIST, false);
    }

    public static Rj.y b(Class cls, Rj.B b7) {
        x xVar = f50902a;
        return xVar.m(xVar.b(cls), Collections.singletonList(b7), false);
    }
}

package Ci;

import Fi.u;
import Fi.x;
import Fi.y;
import dl.G;
import io.ktor.utils.io.InterfaceC3796t;
import kotlin.jvm.internal.j;
import pi.C4595f;

/* loaded from: classes4.dex */
public abstract class c implements u, G {
    public abstract C4595f b();

    public abstract InterfaceC3796t c();

    public abstract Oi.d d();

    public abstract Oi.d e();

    public abstract y f();

    public abstract x g();

    public final String toString() {
        return "HttpResponse[" + j.M(this).getUrl() + ", " + f() + ']';
    }
}

package pi;

import Fi.InterfaceC0391p;
import Fi.t;
import Rj.InterfaceC0848d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lpi/g;", "Ljava/lang/UnsupportedOperationException;", "Lkotlin/UnsupportedOperationException;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: pi.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4596g extends UnsupportedOperationException {

    /* renamed from: a, reason: collision with root package name */
    public final String f54016a;

    public C4596g(Ci.c cVar, InterfaceC0848d from, InterfaceC0848d to) {
        Intrinsics.d(from, "from");
        Intrinsics.d(to, "to");
        StringBuilder sb2 = new StringBuilder("\n        Expected response body of the type '");
        sb2.append(to);
        sb2.append("' but was '");
        sb2.append(from);
        sb2.append("'\n        In response from `");
        sb2.append(kotlin.jvm.internal.j.M(cVar).getUrl());
        sb2.append("`\n        Response status `");
        sb2.append(cVar.f());
        sb2.append("`\n        Response header `ContentType: ");
        InterfaceC0391p a2 = cVar.a();
        List list = t.f5242a;
        sb2.append(a2.get("Content-Type"));
        sb2.append("` \n        Request header `Accept: ");
        sb2.append(kotlin.jvm.internal.j.M(cVar).a().get("Accept"));
        sb2.append("`\n        \n        You can read how to resolve NoTransformationFoundException at FAQ: \n        https://ktor.io/docs/faq.html#no-transformation-found-exception\n    ");
        this.f54016a = l.Y0(sb2.toString());
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f54016a;
    }
}

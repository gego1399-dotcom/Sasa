package wi;

import Fi.AbstractC0379d;
import Fi.C0382g;
import Fi.InterfaceC0383h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

/* loaded from: classes4.dex */
public final class k implements InterfaceC0383h {

    /* renamed from: a, reason: collision with root package name */
    public static final k f57083a = new k();

    @Override // Fi.InterfaceC0383h
    public final boolean b(C0382g contentType) {
        Intrinsics.d(contentType, "contentType");
        if (!contentType.u(AbstractC0379d.f5219a)) {
            if (!((List) contentType.f5236c).isEmpty()) {
                contentType = new C0382g(contentType.f5225d, contentType.f5226e);
            }
            String contentType2 = contentType.toString();
            Intrinsics.d(contentType2, "contentType");
            if (!StringsKt.T1(contentType2, "application/", true) || !p.d1(contentType2, "+json", true)) {
                return false;
            }
        }
        return true;
    }
}

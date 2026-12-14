package Id;

import com.google.firebase.DataCollectionDefaultChange;
import java.util.Set;
import we.C5106a;
import we.InterfaceC5108c;

/* loaded from: classes3.dex */
public final class u implements InterfaceC5108c {

    /* renamed from: a, reason: collision with root package name */
    public final Set f7916a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC5108c f7917b;

    public u(Set set, InterfaceC5108c interfaceC5108c) {
        this.f7916a = set;
        this.f7917b = interfaceC5108c;
    }

    @Override // we.InterfaceC5108c
    public final void a(C5106a c5106a) {
        if (this.f7916a.contains(DataCollectionDefaultChange.class)) {
            this.f7917b.a(c5106a);
            return;
        }
        throw new l("Attempting to publish an undeclared event " + c5106a + ".");
    }
}

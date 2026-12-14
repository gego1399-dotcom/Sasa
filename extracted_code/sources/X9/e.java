package x9;

import Qg.g;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import com.checkout.components.interfaces.model.rememberme.HintType;
import dl.E0;
import gi.C3399o;
import gl.C3434V;
import gl.C3460v;
import gl.a0;
import gl.l0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import v9.z;
import z9.C5405b;
import z9.InterfaceC5404a;
import z9.InterfaceC5406c;

/* loaded from: classes3.dex */
public final class e extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final InterfaceC5406c f57494A;

    /* renamed from: B, reason: collision with root package name */
    public final G9.b f57495B;

    /* renamed from: C, reason: collision with root package name */
    public final l0 f57496C;

    /* renamed from: D, reason: collision with root package name */
    public final C3434V f57497D;

    /* renamed from: E, reason: collision with root package name */
    public E0 f57498E;

    /* renamed from: y, reason: collision with root package name */
    public final InterfaceC5404a f57499y;

    /* renamed from: z, reason: collision with root package name */
    public final O9.b f57500z;

    public e(InterfaceC5404a interfaceC5404a, O9.b createHintChallengeUseCase, InterfaceC5406c challengeRepository, G9.b bVar) {
        Intrinsics.d(createHintChallengeUseCase, "createHintChallengeUseCase");
        Intrinsics.d(challengeRepository, "challengeRepository");
        this.f57499y = interfaceC5404a;
        this.f57500z = createHintChallengeUseCase;
        this.f57494A = challengeRepository;
        this.f57495B = bVar;
        C5405b c5405b = (C5405b) interfaceC5404a;
        C3434V c3434v = c5405b.f59066b;
        String str = (String) c3434v.f45566a.getValue();
        C3434V c3434v2 = c5405b.f59070f;
        l0 c2 = a0.c(a(str, (List) c3434v2.f45566a.getValue()));
        this.f57496C = c2;
        this.f57497D = new C3434V(c2);
        a0.r(new C3460v(new C3399o(c3434v, c3434v2, new z(3, 4, e.class, this, "mapToViewState", "mapToViewState(Ljava/lang/String;Ljava/util/List;)Lcom/checkout/components/rememberme/model/authentication/ChallengeViewState;"), 1), new g(this, null, 23), 2), g0.e(this));
    }

    public final G9.e a(String str, List list) {
        Object obj;
        Object obj2;
        Object obj3;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((HintItem) obj2).getType() == HintType.WHATSAPP) {
                break;
            }
        }
        HintItem hintItem = (HintItem) obj2;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it2.next();
            if (((HintItem) obj3).getType() == HintType.EMAIL) {
                break;
            }
        }
        HintItem hintItem2 = (HintItem) obj3;
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            if (((HintItem) next).getType() == HintType.PHONE) {
                obj = next;
                break;
            }
        }
        return new G9.e(str, hintItem, hintItem2, (HintItem) obj, false, this.f57495B);
    }
}

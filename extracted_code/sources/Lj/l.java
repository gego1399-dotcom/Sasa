package lj;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class l extends LinkedList {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f51511a;

    public l(o oVar, h hVar) {
        this.f51511a = oVar;
        k kVar = new k(this, 0);
        hVar.c("open", kVar);
        add(new i(hVar, "open", kVar));
        k kVar2 = new k(this, 1);
        hVar.c("packet", kVar2);
        add(new i(hVar, "packet", kVar2));
        k kVar3 = new k(this, 2);
        hVar.c(UiComponentContainer.RESULT_ERROR, kVar3);
        add(new i(hVar, UiComponentContainer.RESULT_ERROR, kVar3));
        k kVar4 = new k(this, 3);
        hVar.c("close", kVar4);
        add(new i(hVar, "close", kVar4));
    }
}

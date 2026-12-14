package com.checkout.address.ui.edit;

import A8.b;
import B9.d;
import B9.h;
import B9.p;
import B9.q;
import D4.AbstractC0258f;
import a4.C1123a;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.checkout.address.model.AddressEditState;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.localisation.ContextExtensionsKt;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import d1.y;
import dc.C2912h0;
import de.C2959j;
import e.C3079E;
import e.n;
import e.r;
import e.s;
import e.t;
import e.u;
import e.v;
import f.AbstractC3225a;
import ie.i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l7.C4144a;
import p0.C4557b;
import rh.C4722a;
import rh.C4724c;
import rh.InterfaceC4725d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/checkout/address/ui/edit/AddressEditActivity;", "Le/n;", "<init>", "()V", "com/checkout/components/address/b", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressEditActivity extends n {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f25637v = 0;
    public q u;

    @Override // e.n, E1.AbstractActivityC0268h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y yVar = new y(11);
        C3079E c3079e = new C3079E(0, 0, yVar);
        int i10 = e.q.f43091a;
        int i11 = e.q.f43092b;
        y yVar2 = new y(11);
        C3079E c3079e2 = new C3079E(i10, i11, yVar2);
        View decorView = getWindow().getDecorView();
        Intrinsics.c(decorView, "getDecorView(...)");
        Resources resources = decorView.getResources();
        Intrinsics.c(resources, "getResources(...)");
        boolean booleanValue = ((Boolean) yVar.invoke(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        Intrinsics.c(resources2, "getResources(...)");
        boolean booleanValue2 = ((Boolean) yVar2.invoke(resources2)).booleanValue();
        r rVar = e.q.f43093c;
        if (rVar == null) {
            int i12 = Build.VERSION.SDK_INT;
            rVar = i12 >= 35 ? new v() : i12 >= 30 ? new u() : i12 >= 29 ? new t() : i12 >= 28 ? new s() : new r();
            e.q.f43093c = rVar;
        }
        r rVar2 = rVar;
        Window window = getWindow();
        Intrinsics.c(window, "getWindow(...)");
        rVar2.b(c3079e, c3079e2, window, decorView, booleanValue, booleanValue2);
        Window window2 = getWindow();
        Intrinsics.c(window2, "getWindow(...)");
        rVar2.a(window2);
        Intent intent = getIntent();
        Intrinsics.c(intent, "getIntent(...)");
        AddressEditState c2 = AbstractC0258f.c(intent);
        Context configContext = ContextExtensionsKt.toConfigContext(this, c2.getLocale());
        configContext.getClass();
        Map<ComponentTranslationKey, String> translation = c2.getTranslation();
        DesignTokens appearance = c2.getAppearance();
        C1123a c1123a = new C1123a(6);
        new C1123a(7);
        C1123a c1123a2 = new C1123a(8);
        q qVar = new q();
        qVar.f1756e = c1123a;
        qVar.f1757f = configContext;
        qVar.f1758g = c1123a2;
        C4144a c4144a = new C4144a(c1123a, 0);
        InterfaceC4725d a2 = C4722a.a(new C2912h0(16, c1123a, new i(17), false));
        C4724c a10 = C4724c.a(configContext);
        C4724c b7 = C4724c.b(translation);
        InterfaceC4725d a11 = C4722a.a(new p(a10, b7));
        qVar.f1752a = a11;
        C4724c b8 = C4724c.b(appearance);
        qVar.f1753b = C4722a.a(new C2959j(c1123a, c4144a, a2, a11, b8, 7));
        InterfaceC4725d a12 = C4722a.a(new h(a10, b7));
        InterfaceC4725d a13 = C4722a.a(new b(b8));
        InterfaceC4725d a14 = C4722a.a(new d(c1123a, a12, b8, a13));
        qVar.f1754c = a14;
        qVar.f1755d = C4722a.a(new B9.r(c1123a, a11, b8, a14, a13, 2));
        this.u = qVar;
        AbstractC3225a.a(this, new C4557b(true, 1595569595, new Aj.b(16, this, c2)));
    }
}

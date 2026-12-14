package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import java.util.Map;

/* renamed from: androidx.fragment.app.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1297c0 implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f21485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f21486b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.r f21487c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f21488d;

    public C1297c0(k0 k0Var, String str, p0 p0Var, androidx.lifecycle.r rVar) {
        this.f21488d = k0Var;
        this.f21485a = str;
        this.f21486b = p0Var;
        this.f21487c = rVar;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        Bundle bundle;
        k0 k0Var = this.f21488d;
        Map map = k0Var.m;
        EnumC1342p enumC1342p2 = EnumC1342p.ON_START;
        String str = this.f21485a;
        if (enumC1342p == enumC1342p2 && (bundle = (Bundle) map.get(str)) != null) {
            this.f21486b.g(bundle, str);
            map.remove(str);
            k0.L(2);
        }
        if (enumC1342p == EnumC1342p.ON_DESTROY) {
            this.f21487c.c(this);
            k0Var.n.remove(str);
        }
    }
}

package com.shakebugs.shake.internal.helpers;

import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1348w;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.L;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.shakebugs.shake.internal.InterfaceC2787s;

/* loaded from: classes4.dex */
public class BackgroundObserver implements InterfaceC1348w {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1349x f40622a = ProcessLifecycleOwner.f21678i;

    /* renamed from: b, reason: collision with root package name */
    private InterfaceC2787s f40623b;

    public void a() {
        this.f40622a.getLifecycle().a(this);
    }

    @L(EnumC1342p.ON_START)
    public void onAppStart() {
        InterfaceC2787s interfaceC2787s = this.f40623b;
        if (interfaceC2787s != null) {
            interfaceC2787s.a();
        }
    }

    @L(EnumC1342p.ON_STOP)
    public void onAppStop() {
        InterfaceC2787s interfaceC2787s = this.f40623b;
        if (interfaceC2787s != null) {
            interfaceC2787s.b();
        }
    }

    public void a(InterfaceC2787s interfaceC2787s) {
        this.f40623b = interfaceC2787s;
    }
}

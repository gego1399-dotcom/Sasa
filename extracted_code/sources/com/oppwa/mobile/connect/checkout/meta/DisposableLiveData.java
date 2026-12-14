package com.oppwa.mobile.connect.checkout.meta;

import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.J;
import androidx.lifecycle.K;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class DisposableLiveData<T> extends J {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f39337a = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(K k10, Object obj) {
        if (this.f39337a.compareAndSet(true, false)) {
            k10.a(obj);
        }
    }

    @Override // androidx.lifecycle.G
    public void observe(InterfaceC1349x interfaceC1349x, final K k10) {
        if (hasActiveObservers()) {
            Logger.warning("Multiple observers assigned");
        }
        super.observe(interfaceC1349x, new K() { // from class: com.oppwa.mobile.connect.checkout.meta.d
            @Override // androidx.lifecycle.K
            public final void a(Object obj) {
                DisposableLiveData.this.a(k10, obj);
            }
        });
    }

    @Override // androidx.lifecycle.J, androidx.lifecycle.G
    public void setValue(T t9) {
        this.f39337a.set(true);
        super.setValue(t9);
    }
}

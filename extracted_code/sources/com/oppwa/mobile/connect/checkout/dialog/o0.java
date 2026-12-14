package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.checkout.uicomponent.meta.UiComponentType;
import com.oppwa.mobile.connect.checkout.uicomponent.meta.UiComponentsConfig;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class o0 implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39208a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39209b;

    public /* synthetic */ o0(int i10, Object obj) {
        this.f39208a = i10;
        this.f39209b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String a2;
        String a10;
        switch (this.f39208a) {
            case 0:
                a2 = c0.a((UiComponentType) this.f39209b, (UiComponentsConfig) obj);
                return a2;
            default:
                a10 = ((BaseActivity) this.f39209b).a((UiComponentType) obj);
                return a10;
        }
    }
}

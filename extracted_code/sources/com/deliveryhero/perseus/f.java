package com.deliveryhero.perseus;

import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26708a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26709b;

    public /* synthetic */ f(boolean z5, int i10) {
        this.f26708a = i10;
        this.f26709b = z5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit debounceSessionLocalStorage$lambda$0;
        Unit debuggable$lambda$0;
        Unit debuggable$lambda$02;
        Unit debounceSessionLocalStorage$lambda$02;
        switch (this.f26708a) {
            case 0:
                debounceSessionLocalStorage$lambda$0 = PerseusApp.setDebounceSessionLocalStorage$lambda$0(this.f26709b, (PerseusParamsConfig) obj);
                return debounceSessionLocalStorage$lambda$0;
            case 1:
                debuggable$lambda$0 = PerseusApp.setDebuggable$lambda$0(this.f26709b, (PerseusParamsConfig) obj);
                return debuggable$lambda$0;
            case 2:
                debuggable$lambda$02 = DefaultPerseusConfigProvider.setDebuggable$lambda$0(this.f26709b, (PerseusParamsConfig) obj);
                return debuggable$lambda$02;
            default:
                debounceSessionLocalStorage$lambda$02 = DefaultPerseusConfigProvider.setDebounceSessionLocalStorage$lambda$0(this.f26709b, (PerseusParamsConfig) obj);
                return debounceSessionLocalStorage$lambda$02;
        }
    }
}

package com.checkout.components.core.ui;

import gh.C3377a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n8.C4345a;
import n8.C4346b;
import p8.d;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/checkout/components/core/ui/FlowComponentFactory;", "", "<init>", "()V", "Lp8/d;", "config", "Ln8/a;", "create$core_standardRelease", "(Lp8/d;)Ln8/a;", "create", "Companion", "n8/b", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FlowComponentFactory {
    public static final int $stable = 0;
    public static final C4346b Companion = new C4346b();
    private static final Lazy<FlowComponentFactory> INSTANCE$delegate = LazyKt.lazy(new C3377a(27));

    private FlowComponentFactory() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlowComponentFactory INSTANCE_delegate$lambda$0() {
        return new FlowComponentFactory();
    }

    public final C4345a create$core_standardRelease(d config) {
        Intrinsics.d(config, "config");
        return new C4345a(config);
    }
}

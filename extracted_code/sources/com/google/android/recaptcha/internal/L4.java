package com.google.android.recaptcha.internal;

import java.security.KeyStore;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class L4 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ L4 f31827a = new L4();

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore;
    }
}

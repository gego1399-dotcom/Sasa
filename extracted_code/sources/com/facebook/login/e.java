package com.facebook.login;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.Arrays;

/* loaded from: classes3.dex */
public enum e {
    SUCCESS("success"),
    CANCEL("cancel"),
    ERROR(UiComponentContainer.RESULT_ERROR);


    /* renamed from: a, reason: collision with root package name */
    public final String f26864a;

    e(String str) {
        this.f26864a = str;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static e[] valuesCustom() {
        return (e[]) Arrays.copyOf(values(), 3);
    }
}

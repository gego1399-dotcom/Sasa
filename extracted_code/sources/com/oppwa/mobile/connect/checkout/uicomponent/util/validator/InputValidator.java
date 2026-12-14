package com.oppwa.mobile.connect.checkout.uicomponent.util.validator;

import android.content.Context;

/* loaded from: classes4.dex */
public abstract class InputValidator {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f39428a;

    /* renamed from: b, reason: collision with root package name */
    private final Watcher f39429b;

    /* renamed from: c, reason: collision with root package name */
    private String f39430c;

    public interface Watcher {
        void onValidationResult(String str);
    }

    public InputValidator(Context context, Watcher watcher) {
        this.f39428a = context;
        this.f39429b = watcher;
    }

    public abstract String checkForValidationError(String str);

    public String getError() {
        return this.f39430c;
    }

    public void validate(String str) {
        String checkForValidationError = checkForValidationError(str);
        this.f39430c = checkForValidationError;
        this.f39429b.onValidationResult(checkForValidationError);
    }
}

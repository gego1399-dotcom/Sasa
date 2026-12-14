package io.sentry.android.ndk;

import I2.a0;
import io.sentry.Attachment;
import io.sentry.Breadcrumb;
import io.sentry.C0;
import io.sentry.Scope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.D0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.n;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.User;
import io.sentry.z1;

/* loaded from: classes.dex */
public final class c extends C0 {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f48712a;

    /* renamed from: b, reason: collision with root package name */
    public final NativeScope f48713b;

    public c(SentryAndroidOptions sentryAndroidOptions) {
        NativeScope nativeScope = new NativeScope();
        io.sentry.util.a.p(sentryAndroidOptions, "The SentryOptions object is required.");
        this.f48712a = sentryAndroidOptions;
        this.f48713b = nativeScope;
    }

    @Override // io.sentry.IScopeObserver
    public final void addBreadcrumb(Breadcrumb breadcrumb) {
        SentryOptions sentryOptions = this.f48712a;
        try {
            sentryOptions.getExecutorService().submit(new n(2, this, breadcrumb));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopeObserver
    public final void c(z1 z1Var, Scope scope) {
        SentryOptions sentryOptions = this.f48712a;
        if (z1Var == null) {
            return;
        }
        try {
            sentryOptions.getExecutorService().submit(new n(1, this, z1Var));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Scope sync setTrace failed.", new Object[0]);
        }
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void f() {
        SentryOptions sentryOptions = this.f48712a;
        try {
            sentryOptions.getExecutorService().submit(new D0(1, this));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Scope sync clearAttachments has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void h(Attachment attachment) {
        attachment.getClass();
        byte[] bArr = attachment.f47744a;
        SentryOptions sentryOptions = this.f48712a;
        if (bArr == null) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Scope sync addAttachment skips attachment without path or bytes.", new Object[0]);
            return;
        }
        try {
            sentryOptions.getExecutorService().submit(new Ch.b(this, bArr, attachment.f47747d, 26));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Scope sync addAttachment has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void removeExtra(String str) {
        SentryOptions sentryOptions = this.f48712a;
        try {
            sentryOptions.getExecutorService().submit(new b(this, str, 1));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Scope sync removeExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void removeTag(String str) {
        SentryOptions sentryOptions = this.f48712a;
        try {
            sentryOptions.getExecutorService().submit(new b(this, str, 0));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Scope sync removeTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void setExtra(String str, String str2) {
        SentryOptions sentryOptions = this.f48712a;
        try {
            sentryOptions.getExecutorService().submit(new Ch.b(this, str, str2, 25));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Scope sync setExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void setTag(String str, String str2) {
        SentryOptions sentryOptions = this.f48712a;
        try {
            sentryOptions.getExecutorService().submit(new a0(this, str, str2, 10));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Scope sync setTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.IScopeObserver
    public final void setUser(User user) {
        SentryOptions sentryOptions = this.f48712a;
        try {
            sentryOptions.getExecutorService().submit(new n(3, this, user));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Scope sync setUser has an error.", new Object[0]);
        }
    }
}

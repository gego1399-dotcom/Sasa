package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes4.dex */
public final class v extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final C f47486a;

    /* renamed from: b, reason: collision with root package name */
    public C f47487b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f47488c;

    public v(Context context, C c2, Context context2) {
        super(context);
        this.f47486a = c2;
        this.f47488c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"window".equals(str)) {
            return super.getSystemService(str);
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i10 = 0; i10 < stackTrace.length && i10 < 11; i10++) {
            if (stackTrace[i10].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i10].getMethodName().equals("<init>")) {
                return this.f47488c.getSystemService(str);
            }
        }
        if (this.f47487b == null) {
            this.f47487b = this.f47486a;
        }
        return this.f47487b;
    }
}

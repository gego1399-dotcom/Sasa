package com.shakebugs.shake.internal;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.shakebugs.shake.R;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class k8 {

    /* renamed from: a, reason: collision with root package name */
    public static final k8 f40766a = new k8();

    private k8() {
    }

    public final void a(Context context, File file) {
        Intrinsics.d(context, "context");
        Intrinsics.d(file, "file");
        try {
            Uri a2 = w7.a(context, file);
            Intrinsics.c(a2, "getUriForFile(context, file)");
            Intent intent = new Intent("android.intent.action.SEND");
            intent.addFlags(1);
            intent.putExtra("android.intent.extra.STREAM", a2);
            intent.setDataAndType(a2, "text/plain");
            context.startActivity(Intent.createChooser(intent, context.getString(R.string.shake_sdk_activity_history_toolbar_share)));
        } catch (ActivityNotFoundException unused) {
        }
    }
}

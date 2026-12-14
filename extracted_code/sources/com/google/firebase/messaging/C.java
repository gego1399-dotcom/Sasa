package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: c, reason: collision with root package name */
    public static WeakReference f33044c;

    /* renamed from: a, reason: collision with root package name */
    public Gl.C f33045a;

    /* renamed from: b, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f33046b;

    public C(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f33046b = scheduledThreadPoolExecutor;
    }

    public final synchronized B a() {
        String str;
        B b7;
        Gl.C c2 = this.f33045a;
        synchronized (((ArrayDeque) c2.f5827e)) {
            str = (String) ((ArrayDeque) c2.f5827e).peek();
        }
        Pattern pattern = B.f33040d;
        b7 = null;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("!", -1);
            if (split.length == 2) {
                b7 = new B(split[0], split[1]);
            }
        }
        return b7;
    }
}

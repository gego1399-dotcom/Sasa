package com.shakebugs.shake.internal;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l8 {

    /* renamed from: a, reason: collision with root package name */
    public static final l8 f40817a = new l8();

    private l8() {
    }

    public static final void a(Context context, List list, String str) {
        Intrinsics.d(context, "context");
        try {
            context.getSharedPreferences("SHAKE_PREFS_NAME", 0).edit().putString(str, new com.google.gson.i().h(list)).apply();
        } catch (Exception unused) {
        }
    }

    public static final CopyOnWriteArrayList a(Context context, String str, Class cls) {
        ArrayList arrayList;
        Intrinsics.d(context, "context");
        try {
            arrayList = (ArrayList) new com.google.gson.i().d(context.getSharedPreferences("SHAKE_PREFS_NAME", 0).getString(str, ""), TypeToken.getParameterized(ArrayList.class, cls).getType());
        } catch (Exception unused) {
            arrayList = null;
        }
        if (arrayList == null) {
            return new CopyOnWriteArrayList();
        }
        return new CopyOnWriteArrayList(arrayList);
    }
}

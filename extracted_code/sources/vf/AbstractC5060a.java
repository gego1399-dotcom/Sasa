package vf;

import android.content.Context;
import java.util.HashMap;
import uf.d;
import wf.C5111c;

/* renamed from: vf.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5060a implements d {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f56840a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f56841b = new Object();

    public static AbstractC5060a c(Context context) {
        AbstractC5060a abstractC5060a;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        String packageName = context.getPackageName();
        synchronized (f56841b) {
            try {
                HashMap hashMap = f56840a;
                abstractC5060a = (AbstractC5060a) hashMap.get(packageName);
                if (abstractC5060a == null) {
                    abstractC5060a = new C5111c(context, packageName);
                    hashMap.put(packageName, abstractC5060a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC5060a;
    }
}

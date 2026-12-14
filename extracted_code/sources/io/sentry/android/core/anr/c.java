package io.sentry.android.core.anr;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f48318a;

    static {
        ArrayList arrayList = new ArrayList(11);
        f48318a = arrayList;
        arrayList.add("java.lang");
        arrayList.add("java.util");
        arrayList.add("android.app");
        arrayList.add("android.os.Handler");
        arrayList.add("android.os.Looper");
        arrayList.add("android.view");
        arrayList.add("android.widget");
        arrayList.add("com.android.internal");
        arrayList.add("com.google.android");
        arrayList.add("kotlin");
        arrayList.add("kotlinx.coroutines");
    }

    public static a a(List list) {
        if (list.isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            StackTraceElement[] stackTraceElementArr = fVar.f48322a;
            if (stackTraceElementArr.length >= 2) {
                int i10 = 0;
                for (int length = stackTraceElementArr.length - 1; length >= 0; length--) {
                    if (!b(stackTraceElementArr[length].getClassName())) {
                        i10++;
                    }
                    float length2 = i10 / (stackTraceElementArr.length - length);
                    b bVar = new b(stackTraceElementArr, length, stackTraceElementArr.length - 1);
                    a aVar = (a) hashMap.get(bVar);
                    if (aVar == null) {
                        hashMap.put(bVar, new a(fVar.f48322a, length, r6.length - 1, fVar.f48323b, length2));
                    } else {
                        long j10 = fVar.f48323b;
                        aVar.f48312g = Math.min(aVar.f48312g, j10);
                        aVar.f48313h = Math.max(aVar.f48313h, j10);
                        aVar.f48311f++;
                    }
                }
            }
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return (a) Collections.max(hashMap.values(), new I3.d(25));
    }

    public static boolean b(String str) {
        Iterator it = f48318a.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}

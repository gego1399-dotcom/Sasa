package com.incognia.internal;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Nk6 {

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f36035b;

    public Nk6(Context context, String str, bt1 bt1Var) {
        this.f36035b = context.getSharedPreferences(str, 0);
    }

    public final String W(String str) {
        Object m66constructorimpl;
        String string;
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            string = this.f36035b.getString(f9(str), null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (string == null) {
            return (String) obj;
        }
        String b7 = ICR.b(string);
        if (b7 != null) {
            string = b7;
        }
        m66constructorimpl = Result.m66constructorimpl(string);
        if (Result.m69exceptionOrNullimpl(m66constructorimpl) == null) {
            obj = m66constructorimpl;
        } else {
            b(str);
        }
        return (String) obj;
    }

    public final void b(String str, Object obj) {
        try {
            Result.Companion companion = Result.INSTANCE;
            String f92 = f9(str);
            String obj2 = obj != null ? obj.toString() : null;
            String W5 = obj2 != null ? ICR.W(obj2) : null;
            if (W5 != null) {
                obj2 = W5;
            }
            SharedPreferences.Editor edit = this.f36035b.edit();
            if (obj2 == null) {
                edit.remove(f92);
            } else {
                edit.putString(f92, obj2);
            }
            edit.apply();
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final String f9(String str) {
        String b7 = U9J.b(str);
        return b7 == null ? str : b7;
    }

    public final void b(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            SharedPreferences.Editor edit = this.f36035b.edit();
            edit.remove(f9(str));
            edit.apply();
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void b() {
        try {
            Result.Companion companion = Result.INSTANCE;
            SharedPreferences.Editor edit = this.f36035b.edit();
            edit.clear();
            edit.apply();
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void b(Set set) {
        try {
            Result.Companion companion = Result.INSTANCE;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(f9((String) it.next()));
            }
            Set<String> keySet = this.f36035b.getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : keySet) {
                if (!linkedHashSet.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                SharedPreferences.Editor edit = this.f36035b.edit();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    edit.remove((String) obj2);
                }
                edit.apply();
            }
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
